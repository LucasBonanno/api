package med.voll.api.domain.doctor;

import med.voll.api.domain.address.Address;

public record DoctorDetailsDTO(
        Long id,
        String name,
        String email,
        String phone,
        String crm,
        Specialization specialization,
        Address address) {

    public DoctorDetailsDTO( Doctor doctor ) {
        this( doctor.getId(),
              doctor.getName(),
              doctor.getEmail(),
              doctor.getPhone(),
              doctor.getCrm(),
              doctor.getSpecialization(),
              doctor.getAddress() );
    }
}
