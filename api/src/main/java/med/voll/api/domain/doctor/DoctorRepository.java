package med.voll.api.domain.doctor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;

public interface DoctorRepository extends JpaRepository< Doctor, Long > {
    Page< Doctor > findAllByActiveTrue( Pageable pageable );

    // @Query indica que é para usar a query que montamos e não manipulado direto pelas configs do JPA
    // implementar a consulta dessa maneira é mais performático do que trazer em memoria para então filtrar
    @Query( """
            SELECT m FROM Doctor m
            WHERE
            m.active = true
            AND
            m.specialization = :specialization
            and
            m.id not in(
                SELECT c.doctor.id from Schedule c
                WHERE
                c.data = :data
            )
            ORDER BY rand()
            LIMIT 1
            """) // aqui é usada a sintaxe do JPQL - Java Persistence Query Language
    Doctor chooseRandomFreeDoctorOnDate( Specialization specialization, LocalDateTime data );

    @Query( """
            SELECT m.active
            FROM Doctor m 
            WHERE
            m.id = :id
            """)
    Boolean findActiveById( Long id );
}
