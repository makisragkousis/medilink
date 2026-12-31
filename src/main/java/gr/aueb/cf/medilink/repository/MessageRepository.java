package gr.aueb.cf.medilink.repository;

import gr.aueb.cf.medilink.models.Message;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface MessageRepository extends JpaRepository<Message, Long> {

    @EntityGraph(attributePaths = {"sender", "receiver"})
    Optional<Message> findByUuidAndDeletedFalse(UUID uuid);

    @EntityGraph(attributePaths = {"sender", "receiver"})
    @Query("""
            SELECT m
            FROM Message m
            WHERE m.deleted = false
              AND (
                  (m.sender.keycloakId = :userKeycloakId AND m.receiver.uuid = :otherUserUuid)
                  OR
                  (m.sender.uuid = :otherUserUuid AND m.receiver.keycloakId = :userKeycloakId)
              )
            """)
    Page<Message> findConversation(
            @Param("userKeycloakId") String userKeycloakId,
            @Param("otherUserUuid") UUID otherUserUuid,
            Pageable pageable
    );

    @EntityGraph(attributePaths = {"sender", "receiver"})
    Page<Message> findAllByReceiverKeycloakIdAndDeletedFalse(String keycloakId, Pageable pageable);

    @EntityGraph(attributePaths = {"sender", "receiver"})
    Page<Message> findAllBySenderKeycloakIdAndDeletedFalse(String keycloakId, Pageable pageable);

    Long countByReceiverKeycloakIdAndReadFalseAndDeletedFalse(String keycloakId);

    Long countByReceiverKeycloakIdAndSenderUuidAndReadFalseAndDeletedFalse(
            String receiverKeycloakId,
            UUID senderUuid
    );

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            UPDATE Message m
            SET m.read = true
            WHERE m.receiver.keycloakId = :receiverKeycloakId
              AND m.sender.uuid = :senderUuid
              AND m.read = false
              AND m.deleted = false
            """)
    int markConversationAsRead(
            @Param("receiverKeycloakId") String receiverKeycloakId,
            @Param("senderUuid") UUID senderUuid
    );
}
