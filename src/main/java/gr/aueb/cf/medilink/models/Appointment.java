package gr.aueb.cf.medilink.models;

import gr.aueb.cf.medilink.core.enums.AppointmentStatus;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;
import java.util.UUID;

@Entity
@Table(name = "appointments")
@Getter
@Setter
@NoArgsConstructor
public class Appointment extends AbstractEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(unique = true, nullable = false, updatable = false)
    @Setter(AccessLevel.NONE)
    private UUID uuid = UUID.randomUUID();

    @Column(name = "appointment_date", nullable = false)
    private LocalDate appointmentDate;

    @Column(name = "start_time", nullable = false)
    private LocalTime startTime;

    @Column(name = "end_time", nullable = false)
    private LocalTime endTime;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentStatus status = AppointmentStatus.SCHEDULED;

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
            therapist.addAppointment(this);
        }
    }

    public void removeTherapist(Therapist therapist) {
        this.therapist = null;
        if (therapist != null) {
            therapist.removeAppointment(this);
        }
    }

    public void addPatient(Patient patient) {
        this.patient = patient;
        if (patient != null) {
            patient.addAppointment(this);
        }
    }

    public void removePatient(Patient patient) {
        this.patient = null;
        if (patient != null) {
            patient.removeAppointment(this);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Appointment that)) return false;
        return Objects.equals(getUuid(), that.getUuid());
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getUuid());
    }
}
