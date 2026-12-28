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
@Table(name = "therapists")
@Getter
@Setter
@NoArgsConstructor
public class Therapist extends AbstractEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(unique = true, nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private UUID uuid = UUID.randomUUID();

    @Column(unique = true, nullable = false)
    private String vat;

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
    @OneToMany(mappedBy = "therapist")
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
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "specialty_id", nullable = false)
    private Specialty specialty;

    @Column(name = "profile_image_filename")
    private String profileImageFilename;

    @Column(nullable = false, length = 10)
    private String landline;

    @Column(length = 10)
    private String mobile;

    @Setter(AccessLevel.NONE)
    @Getter(AccessLevel.NONE)
    @OneToMany(mappedBy = "therapist")
    private Set<Review> reviews = new HashSet<>();

    public Set<Review> getReviews() {
        return Set.copyOf(reviews);
    }

    @Column(name = "review_count", nullable = false)
    private Integer reviewCount = 0;

    @Setter(AccessLevel.NONE)
    @Column(name = "average_rating", nullable = false)
    private Double averageRating = 0.0;

    public void updateAverageRating(Double averageRating) {
        this.averageRating = (averageRating != null) ? averageRating : 0.0;
    }

    public void addUser(User user) {
        this.user = user;
        if (user != null) {
            user.setTherapist(this);
        }
    }

    public void removeUser(User user) {
        this.user = null;
        if (user != null) {
            user.setTherapist(null);
        }
    }

    public void addAppointment(Appointment appointment) {
        if (appointment != null) {
            this.appointments.add(appointment);
            appointment.setTherapist(this);
        }
    }

    public void removeAppointment(Appointment appointment) {
        if (appointment != null) {
            this.appointments.remove(appointment);
            appointment.setTherapist(null);
        }
    }

    public void addSpecialty(Specialty specialty) {
        this.specialty = specialty;
    }

    public void removeSpecialty(Specialty specialty) {
        this.specialty = null;
    }

    public void addReview(Review review) {
        if (review != null) {
            this.reviews.add(review);
            review.setTherapist(this);
        }
    }

    public void removeReview(Review review) {
        if (review != null) {
            this.reviews.remove(review);
            review.setTherapist(null);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Therapist therapist)) return false;
        return Objects.equals(getVat(), therapist.getVat());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getVat());
    }
}
