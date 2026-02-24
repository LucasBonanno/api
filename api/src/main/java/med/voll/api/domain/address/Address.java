package med.voll.api.domain.address;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Optional;

@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    private String street;
    private String neighborhood;
    private String zipcode;
    private String city;
    private String uf;
    private String number;
    private String complement;

    public Address( AddressDTO address ) {
        this.street = address.street();
        this.neighborhood = address.neighborhood();
        this.zipcode = address.zipcode();
        this.city = address.city();
        this.uf = address.uf();
        this.number = address.number();
        this.complement = address.complement();
    }

    public void updateAddress( AddressDTO address ) {
        Optional.ofNullable( address.street() )
                .ifPresent( street -> this.street = street );
        Optional.ofNullable( address.neighborhood() )
                .ifPresent( neighborhood -> this.neighborhood = neighborhood );
        Optional.ofNullable( address.zipcode() )
                .ifPresent( zipcode -> this.zipcode = zipcode );
        Optional.ofNullable( address.city() )
                .ifPresent( city -> this.city = city );
        Optional.ofNullable( address.uf() )
                .ifPresent( uf -> this.uf = uf );
        Optional.ofNullable( address.number() )
                .ifPresent( number -> this.number = number );
        Optional.ofNullable( address.complement() )
                .ifPresent( complement -> this.complement = complement );
    }

}
