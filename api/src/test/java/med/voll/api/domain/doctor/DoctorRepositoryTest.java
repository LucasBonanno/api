package med.voll.api.domain.doctor;

import med.voll.api.domain.address.AddressDTO;
import med.voll.api.domain.patient.Patient;
import med.voll.api.domain.patient.PatientDTO;
import med.voll.api.domain.schedule.Schedule;
import org.assertj.core.api.Assertions;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.TemporalAdjusters;

import static org.assertj.core.api.Assertions.assertThat;

// DataJpaTest -> para testar algo da camada de persistencia da JPA
// ela é utilizada para testar uma interface Repository
@DataJpaTest
// o spring tenta sempre por default usar um banco de dados in-memory
// AutoConfigureTestDatabase.Replace.NONE -> indica ao spring não subistituir as configs do banco do projeto
// ou seja, usa as configs do projeto mesmo
@AutoConfigureTestDatabase( replace = AutoConfigureTestDatabase.Replace.NONE )
@ActiveProfiles( "test" ) //o spring vai procurar o application que contém "test"
class DoctorRepositoryTest {

    // ***************
    // por padrão o spring executa o teste e depois apaga (rollback) todos os dados do banco de testes
    // ***************

    // não é necessário criar um teste para esse metodo pois o próprio spring já faz
    //    Page< Doctor > findAllByActiveTrue( Pageable pageable );

    @Autowired
    private DoctorRepository repository;

    @Autowired
    private TestEntityManager em;


    @Test
    @DisplayName( "Should return null when there are no available doctors." )
    void shouldReturnNull() {
        var nextMondayAtTime10 = LocalDate.now().with( TemporalAdjusters.next( DayOfWeek.MONDAY ) )
                .atTime( 10, 0 );

        var doctor = addDoctor( "DoctorName", "email@email.com", "123456", Specialization.CARDIOLOGY );
        var patient = addPatient( "PatientName", "email@email.com" );

        addSchedule( doctor, patient, nextMondayAtTime10 );

        Doctor freeDoctor = repository.chooseRandomFreeDoctorOnDate( Specialization.CARDIOLOGY, nextMondayAtTime10 );
//        assertThat( freeDoctor ).isNull();

//        org.junit.jupiter.api.Assertions.assertAll(
//                () -> org.junit.jupiter.api.Assertions.assertNotNull( freeDoctor ),
//                () ->org.junit.jupiter.api.Assertions.assertNull( freeDoctor ),
//                () -> org.junit.jupiter.api.Assertions.assertEquals( freeDoctor, "string")
//        );

        SoftAssertions asserts = new SoftAssertions();
        asserts.assertThat( freeDoctor ).isNotNull();
        System.out.println("Tio Alan");
        asserts.assertThat( freeDoctor ).isNull();
        System.out.println("Tio Alan 2");
        asserts.assertThat( freeDoctor ).isEqualTo( "string" );
        asserts.assertAll();
}

    @Test
    @DisplayName( "Should return doctor when he is available on the date." )
    void shouldReturnDoctorAvailable() {
        var nextMondayAtTime10 = LocalDate.now().with( TemporalAdjusters.next( DayOfWeek.MONDAY ) )
                .atTime( 10, 0 );

        var doctor = addDoctor( "DoctorName", "email@email.com", "123456", Specialization.CARDIOLOGY );

        Doctor freeDoctor = repository.chooseRandomFreeDoctorOnDate( Specialization.CARDIOLOGY, nextMondayAtTime10 );
        assertThat( freeDoctor ).isEqualTo(doctor);
    }

    private void addSchedule( Doctor doctor, Patient patient, LocalDateTime data ) {
        em.persist( new Schedule( null, doctor, patient, data ) );
    }

    private Doctor addDoctor( String name, String email, String crm, Specialization specialization ) {
        var medico = new Doctor( DoctorData( name, email, crm, specialization ) );
        em.persist( medico );
        return medico;
    }

    private Patient addPatient( String nome, String email ) {
        var paciente = new Patient( PatientData( nome, email ) );
        em.persist( paciente );
        return paciente;
    }

    private DoctorDTO DoctorData( String nome, String email, String crm, Specialization specialization ) {
        return new DoctorDTO(
                nome,
                email,
                "61999999999",
                crm,
                specialization,
                AddressData()
        );
    }

    private PatientDTO PatientData( String nome, String email ) {
        return new PatientDTO(
                nome,
                email,
                "61999999999",
                AddressData()
        );
    }


    private AddressDTO AddressData() {
        return new AddressDTO(
                "rua xpto",
                "bairro",
                "00000000",
                "Brasilia",
                "DF",
                null,
                null
        );
    }
}