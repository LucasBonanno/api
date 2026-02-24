package med.voll.api.domain.patient;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.voll.api.domain.address.Address;

import java.util.Optional;

@Table( name = "patients" )
@Entity( name = "Patient" )
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode( of = "id" )
public class Patient {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long id;
    private String name;
    private String email;
    private String phone;
    @Embedded
    private Address address;
    private Boolean active;

    public Patient( PatientDTO patient ) {
        this.name = patient.name();
        this.email = patient.email();
        this.phone = patient.phone();
        this.address = new Address( patient.address() );
        this.active = true;
    }

    public void updatePatient( UpdatePatientDTO updatePatient ) {
        Optional.ofNullable( updatePatient.name() )
                .ifPresent( name -> this.name = name );
        Optional.ofNullable( updatePatient.phone() )
                .ifPresent( phone -> this.phone = phone );
        Optional.ofNullable( updatePatient.address() )
                .ifPresent( address -> {
                    this.address.updateAddress( address );
                } );
    }

    public void inactive() {
        this.active = false;
    }
}
