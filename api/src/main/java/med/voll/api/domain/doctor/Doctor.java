package med.voll.api.domain.doctor;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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

@Table( name = "doctors" )
@Entity( name = "Doctor" )
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode( of = "id" )
public class Doctor {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long id;
    private String name;
    private String email;
    private String phone;
    private String crm;
    @Enumerated( EnumType.STRING )
    private Specialization specialization;
    @Embedded
    private Address address;

    private Boolean active;

    public Doctor( DoctorDTO doctor ) {
        this.name = doctor.name();
        this.email = doctor.email();
        this.phone = doctor.phone();
        this.crm = doctor.crm();
        this.specialization = doctor.specialization();
        this.address = new Address( doctor.address() );
        this.active = true;
    }

    public void updateDoctor( UpdateDoctorDTO updateDoctorDTO ) {
        Optional.ofNullable( updateDoctorDTO.name() )
                .ifPresent( name -> this.name = name );
        Optional.ofNullable( updateDoctorDTO.phone() )
                .ifPresent( phone -> this.phone = phone );
        Optional.ofNullable( updateDoctorDTO.address() )
                .ifPresent( address -> {
                    this.address.updateAddress( address );
                } );
    }


    public void inactive() {
        this.active = false;
    }
}
