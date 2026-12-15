package gr.aueb.cf.medilink.service;

import gr.aueb.cf.medilink.core.enums.Role;
import gr.aueb.cf.medilink.core.exceptions.EntityAlreadyExistsException;
import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.keycloak.admin.client.CreatedResponseUtil;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RealmResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class KeycloakAdminService {

    private final Keycloak keycloak;

    @Value("${keycloak.realm}")
    private String realm;

    public String createUser(String email, String password, Role role) throws EntityAlreadyExistsException {
        RealmResource realmResource = keycloak.realm(realm);
        UsersResource usersResource = realmResource.users();

        UserRepresentation userRepresentation = new UserRepresentation();
        userRepresentation.setUsername(email);
        userRepresentation.setEmail(email);
        userRepresentation.setEnabled(true);
        userRepresentation.setEmailVerified(true);

        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(password);
        credential.setTemporary(false);
        userRepresentation.setCredentials(Collections.singletonList(credential));

        String keycloakId;
        try (Response response = usersResource.create(userRepresentation)) {
            if (response.getStatus() == 409) {
                throw new EntityAlreadyExistsException("User", "User with email " + email + " already exists in Keycloak.");
            }
            if (response.getStatus() != 201) {
                log.error("Failed to create user in Keycloak. Status: {}", response.getStatus());
                throw new RuntimeException("Keycloak user creation failed with HTTP status: " + response.getStatus());
            }
            keycloakId = CreatedResponseUtil.getCreatedId(response);
        }

        try {
            RoleRepresentation roleRepresentation = realmResource.roles()
                    .get(role.name())
                    .toRepresentation();

            usersResource.get(keycloakId)
                    .roles()
                    .realmLevel()
                    .add(List.of(roleRepresentation));

            log.info("Created Keycloak user with id={} and role={}", keycloakId, role.name());
            return keycloakId;
        } catch (Exception e) {
            log.error("Failed to assign role {} to Keycloak user {}. Rolling back user creation.", role.name(), keycloakId, e);
            deleteUser(keycloakId);
            throw e;
        }
    }

    public void deleteUser(String keycloakId) {
        if (keycloakId == null || keycloakId.isBlank()) {
            return;
        }
        try {
            keycloak.realm(realm).users().delete(keycloakId);
            log.info("Rolled back (deleted) Keycloak user with id={}", keycloakId);
        } catch (Exception e) {
            log.error("Failed to delete Keycloak user with id={} during rollback", keycloakId, e);
        }
    }
}
