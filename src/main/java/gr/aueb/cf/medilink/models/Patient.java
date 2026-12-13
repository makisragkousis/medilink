package gr.aueb.cf.medilink.models;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "patients")
@Getter
@Setter
@NoArgsConstructor
public class Patient extends AbstractEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(unique = true, nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private UUID uuid = UUID.randomUUID();

    @Column(unique = true, nullable = false)
    private String amka;

    @Column(nullable = false)
    private String firstname;

    @Column(nullable = false)
    private String lastname;

    @Setter(AccessLevel.NONE)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true, nullable = false)
    private User user;

    @Setter(AccessLevel.NONE)
    @Getter(AccessLevel.NONE)
    @OneToMany(mappedBy = "patient")
    private Set<Appointment> appointments = new HashSet<>();

    public Set<Appointment> getAppointments() {
        return Set.copyOf(appointments);
    }

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "city_id", nullable = false)
    private City city;

    @Embedded
    private Address address;

    @Setter(AccessLevel.NONE)
    @Getter(AccessLevel.NONE)
    @OneToMany(mappedBy = "patient")
    private Set<Document> documents = new HashSet<>();

    public Set<Document> getDocuments() {
        return Set.copyOf(documents);
    }

    @Setter(AccessLevel.NONE)
    @Getter(AccessLevel.NONE)
    @OneToMany(mappedBy = "patient")
    private Set<Review> reviews = new HashSet<>();

    public Set<Review> getReviews() {
        return Set.copyOf(reviews);
    }

    public void addUser(User user) {
        this.user = user;
        if (user != null) {
            user.setPatient(this);
        }
    }

    public void removeUser(User user) {
        this.user = null;
        if (user != null) {
            user.setPatient(null);
        }
    }

    public void addAppointment(Appointment appointment) {
        if (appointment != null) {
            appointments.add(appointment);
            appointment.setPatient(this);
        }
    }

    public void removeAppointment(Appointment appointment) {
        if (appointment != null) {
            appointments.remove(appointment);
            appointment.setPatient(null);
        }
    }

    public void addDocument(Document document) {
        if (document != null) {
            documents.add(document);
            document.setPatient(this);
        }
    }

    public void removeDocument(Document document) {
        if (document != null) {
            documents.remove(document);
            document.setPatient(null);
        }
    }

    public void addReview(Review review) {
        if (review != null) {
            reviews.add(review);
            review.setPatient(this);
        }
    }

    public void removeReview(Review review) {
        if (review != null) {
            reviews.remove(review);
            review.setPatient(null);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Patient patient)) return false;
        return Objects.equals(getAmka(), patient.getAmka());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getAmka());
    }
}
