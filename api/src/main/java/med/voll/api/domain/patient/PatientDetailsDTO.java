package med.voll.api.domain.patient;

import med.voll.api.domain.address.Address;

public record PatientDetailsDTO(
        Long id,
        String name,
        String email,
        String phone,
        Address address) {

    public PatientDetailsDTO( Patient patient ) {
        this(
                patient.getId(),
                patient.getName(),
                patient.getEmail(),
                patient.getPhone(),
                patient.getAddress() );
    }
}
