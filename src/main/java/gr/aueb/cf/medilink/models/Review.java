package gr.aueb.cf.medilink.models;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;
import java.util.UUID;

@Entity
@Table(
        name = "reviews",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_review_therapist_patient_deleted",
                        columnNames = {"therapist_id", "patient_id", "is_deleted"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
public class Review extends AbstractEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(unique = true, nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private UUID uuid = UUID.randomUUID();

    @Column(nullable = false)
    private Integer rating;

    @Column(columnDefinition = "TEXT")
    private String comment;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "therapist_id", nullable = false)
    @Setter(AccessLevel.PACKAGE)
    private Therapist therapist;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    @Setter(AccessLevel.PACKAGE)
    private Patient patient;

    public void addTherapist(Therapist therapist) {
        this.therapist = therapist;
        if (therapist != null) {
            therapist.addReview(this);
        }
    }

    public void removeTherapist(Therapist therapist) {
        this.therapist = null;
        if (therapist != null) {
            therapist.removeReview(this);
        }
    }

    public void addPatient(Patient patient) {
        this.patient = patient;
        if (patient != null) {
            patient.addReview(this);
        }
    }

    public void removePatient(Patient patient) {
        this.patient = null;
        if (patient != null) {
            patient.removeReview(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Review review)) return false;
        return Objects.equals(getUuid(), review.getUuid());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getUuid());
    }
}
