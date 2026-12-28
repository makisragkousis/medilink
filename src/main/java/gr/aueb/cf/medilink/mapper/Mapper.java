package gr.aueb.cf.medilink.mapper;

import gr.aueb.cf.medilink.dto.*;
import gr.aueb.cf.medilink.models.*;
import org.springframework.stereotype.Component;

@Component
public class Mapper {

    public CityReadOnlyDTO mapToCityReadOnlyDTO(City city) {
        if (city == null) return null;

        return new CityReadOnlyDTO(
                city.getId(),
                city.getName()
        );
    }

    public SpecialtyReadOnlyDTO mapToSpecialtyReadOnlyDTO(Specialty specialty) {
        if (specialty == null) return null;

        return new SpecialtyReadOnlyDTO(
                specialty.getId(),
                specialty.getName()
        );
    }

    public UserReadOnlyDTO mapToUserReadOnlyDTO(User user) {
        if (user == null) return null;

        return new UserReadOnlyDTO(
                user.getUuid(),
                user.getEmail(),
                user.getRole()
        );
    }

    private PatientSummaryDTO mapToPatientSummaryDTO(Patient patient) {
        if (patient == null) return null;

        return new PatientSummaryDTO(
                patient.getUuid(),
                patient.getFirstname(),
                patient.getLastname()
        );
    }

    public DocumentReadOnlyDTO mapToDocumentReadOnlyDTO(Document document) {
        if (document == null) return null;

        return new DocumentReadOnlyDTO(
                document.getUuid(),
                document.getFilename(),
                document.getContentType(),
                document.getExtension(),
                document.getFileSize(),
                document.getPatient() != null ? document.getPatient().getUuid() : null,
                mapToUserReadOnlyDTO(document.getUploadedBy())
        );
    }

    private Address mapToAddress(AddressDTO dto) {
        if (dto == null) return null;

        Address address = new Address();
        address.setStreet(dto.street());
        address.setNumber(dto.streetNumber());
        address.setZipCode(dto.zipCode());
        return address;
    }

    private AddressDTO mapToAddressDTO(Address address) {
        if (address == null) return null;

        return new AddressDTO(
                address.getStreet(),
                address.getNumber(),
                address.getZipCode()
        );
    }

    public Therapist mapToTherapistEntity(TherapistInsertDTO dto) {
        if (dto == null) return null;

        Therapist therapist = new Therapist();
        therapist.setVat(dto.vat());
        therapist.setFirstname(dto.firstname());
        therapist.setLastname(dto.lastname());
        therapist.setLandline(dto.landline());

        if (dto.mobile() != null && !dto.mobile().isBlank()) {
            therapist.setMobile(dto.mobile().trim());
        }

        if (dto.address() != null) therapist.setAddress(mapToAddress(dto.address()));

        return therapist;
    }

    public TherapistReadOnlyDTO mapToTherapistReadOnlyDTO(Therapist therapist) {
        if (therapist == null) return null;

        return new TherapistReadOnlyDTO(
                therapist.getUuid(),
                therapist.getFirstname(),
                therapist.getLastname(),
                mapToSpecialtyReadOnlyDTO(therapist.getSpecialty()),
                mapToCityReadOnlyDTO(therapist.getCity()),
                mapToAddressDTO(therapist.getAddress()),
                therapist.getProfileImageFilename(),
                therapist.getLandline(),
                therapist.getMobile() != null && !therapist.getMobile().isBlank()
                        ? therapist.getMobile()
                        : null,
                therapist.getAverageRating(),
                therapist.getReviewCount()
        );
    }

    public TherapistAdminReadOnlyDTO mapToTherapistAdminReadOnlyDTO(Therapist therapist) {
        if (therapist == null) return null;

        return new TherapistAdminReadOnlyDTO(
                therapist.getUuid(),
                therapist.getVat(),
                therapist.getFirstname(),
                therapist.getLastname(),
                mapToSpecialtyReadOnlyDTO(therapist.getSpecialty()),
                mapToCityReadOnlyDTO(therapist.getCity()),
                mapToAddressDTO(therapist.getAddress()),
                therapist.getProfileImageFilename(),
                therapist.getLandline(),
                therapist.getMobile() != null && !therapist.getMobile().isBlank()
                        ? therapist.getMobile()
                        : null,
                therapist.getAverageRating(),
                therapist.getReviewCount(),
                mapToUserReadOnlyDTO(therapist.getUser()),
                therapist.isDeleted(),
                therapist.getCreatedAt(),
                therapist.getUpdatedAt(),
                therapist.getDeletedAt()
        );
    }

    public void updateTherapistEntity(TherapistUpdateDTO dto, Therapist therapist) {
        if (dto == null || therapist == null) return;

        therapist.setVat(dto.vat());
        therapist.setFirstname(dto.firstname());
        therapist.setLastname(dto.lastname());
        therapist.setLandline(dto.landline());

        if (dto.mobile() != null && !dto.mobile().isBlank()) {
            therapist.setMobile(dto.mobile().trim());
        } else {
            therapist.setMobile(null);
        }

        if (dto.address() != null) therapist.setAddress(mapToAddress(dto.address()));
    }

    public Patient mapToPatientEntity(PatientInsertDTO dto) {
        if (dto == null) return null;

        Patient patient = new Patient();
        patient.setAmka(dto.amka());
        patient.setFirstname(dto.firstname());
        patient.setLastname(dto.lastname());

        if (dto.address() != null) patient.setAddress(mapToAddress(dto.address()));

        return patient;
    }

    public PatientReadOnlyDTO mapToPatientReadOnlyDTO(Patient patient) {
        if (patient == null) return null;

        return new PatientReadOnlyDTO(
                patient.getUuid(),
                patient.getAmka(),
                patient.getFirstname(),
                patient.getLastname(),
                mapToCityReadOnlyDTO(patient.getCity()),
                mapToAddressDTO(patient.getAddress()),
                mapToUserReadOnlyDTO(patient.getUser())
        );
    }

    public PatientAdminReadOnlyDTO mapToPatientAdminReadOnlyDTO(Patient patient) {
        if (patient == null) return null;

        return new PatientAdminReadOnlyDTO(
                patient.getUuid(),
                patient.getAmka(),
                patient.getFirstname(),
                patient.getLastname(),
                mapToCityReadOnlyDTO(patient.getCity()),
                mapToAddressDTO(patient.getAddress()),
                mapToUserReadOnlyDTO(patient.getUser()),
                patient.isDeleted(),
                patient.getCreatedAt(),
                patient.getUpdatedAt(),
                patient.getDeletedAt()
        );
    }

    public void updatePatientEntity(PatientUpdateDTO dto, Patient patient) {
        if (dto == null || patient == null) return;

        patient.setAmka(dto.amka());
        patient.setFirstname(dto.firstname());
        patient.setLastname(dto.lastname());

        if (dto.address() != null) patient.setAddress(mapToAddress(dto.address()));
    }

    public Appointment mapToAppointmentEntity(AppointmentInsertDTO dto) {
        if (dto == null) return null;

        Appointment appointment = new Appointment();
        appointment.setAppointmentDate(dto.appointmentDate());
        appointment.setStartTime(dto.startTime());
        appointment.setEndTime(dto.endTime());

        return appointment;
    }

    public AppointmentReadOnlyDTO mapToAppointmentReadOnlyDTO(Appointment appointment) {
        if (appointment == null) return null;

        return new AppointmentReadOnlyDTO(
                appointment.getUuid(),
                appointment.getAppointmentDate(),
                appointment.getStartTime(),
                appointment.getEndTime(),
                appointment.getStatus(),
                mapToTherapistReadOnlyDTO(appointment.getTherapist()),
                mapToPatientReadOnlyDTO(appointment.getPatient())
        );
    }

    public AppointmentAdminReadOnlyDTO mapToAppointmentAdminReadOnlyDTO(Appointment appointment) {
        if (appointment == null) return null;

        return new AppointmentAdminReadOnlyDTO(
                appointment.getUuid(),
                appointment.getAppointmentDate(),
                appointment.getStartTime(),
                appointment.getEndTime(),
                appointment.getStatus(),
                mapToTherapistReadOnlyDTO(appointment.getTherapist()),
                mapToPatientReadOnlyDTO(appointment.getPatient()),
                appointment.isDeleted(),
                appointment.getCreatedAt(),
                appointment.getUpdatedAt(),
                appointment.getDeletedAt()
        );
    }

    public void updateAppointmentEntity(AppointmentUpdateDTO dto, Appointment appointment) {
        if (dto == null || appointment == null) return;

        appointment.setAppointmentDate(dto.appointmentDate());
        appointment.setStartTime(dto.startTime());
        appointment.setEndTime(dto.endTime());
    }

    public Review mapToReviewEntity(ReviewInsertDTO dto) {
        if (dto == null) return null;

        Review review = new Review();
        review.setRating(dto.rating());

        if (dto.comment() != null && !dto.comment().isBlank()) review.setComment(dto.comment().trim());

        return review;
    }

    public ReviewReadOnlyDTO mapToReviewReadOnlyDTO(Review review) {
        if (review == null) return null;

        return new ReviewReadOnlyDTO(
                review.getUuid(),
                review.getRating(),
                review.getComment(),
                review.getTherapist() != null ? review.getTherapist().getUuid() : null,
                mapToPatientSummaryDTO(review.getPatient())
        );
    }

    public void updateReviewEntity(ReviewUpdateDTO dto, Review review) {
        if (dto == null || review == null) return;

        review.setRating(dto.rating());

        if (dto.comment() != null && !dto.comment().isBlank()) {
            review.setComment(dto.comment().trim());
        } else {
            review.setComment(null);
        }
    }

    public Message mapToMessageEntity(MessageInsertDTO dto) {
        if (dto == null) return null;

        Message message = new Message();
        message.setContent(dto.content());

        return message;
    }

    public MessageReadOnlyDTO mapToMessageReadOnlyDTO(Message message) {
        if (message == null) return null;

        return new MessageReadOnlyDTO(
                message.getUuid(),
                message.getContent(),
                message.isRead(),
                mapToUserReadOnlyDTO(message.getSender()),
                mapToUserReadOnlyDTO(message.getReceiver())
        );
    }
}
