package med.voll.api.domain.doctor;

public record DoctorListDTO(

        Long id,
        String name,
        String email,
        String crm,
        Specialization specialization) {

    public DoctorListDTO( Doctor doctor ) {
        this( doctor.getId(),
              doctor.getName(),
              doctor.getEmail(),
              doctor.getCrm(),
              doctor.getSpecialization() );
    }
}
