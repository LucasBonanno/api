package med.voll.api.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import med.voll.api.domain.doctor.Doctor;
import med.voll.api.domain.doctor.DoctorDTO;
import med.voll.api.domain.doctor.DoctorDetailsDTO;
import med.voll.api.domain.doctor.DoctorListDTO;
import med.voll.api.domain.doctor.DoctorRepository;
import med.voll.api.domain.doctor.UpdateDoctorDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping( "/doctors" )
@SecurityRequirement(name = "bearer-key")
public class DoctorController {

    //Quando você adiciona a anotação "@Transactional" a um método ou classe,
    // o Spring gerencia automaticamente a transação para esse método.
    // Isso significa que se o método for concluído com sucesso, as alterações no banco de dados
    // serão confirmadas (commit), mas se ocorrer uma exceção, as alterações serão revertidas (rollback)
    // para manter a consistência do banco de dados.
    @Autowired
    private DoctorRepository repository;

    @PostMapping
    @Transactional
    // UriComponentsBuilder é uma classe do Spring que cria a URI
    public ResponseEntity addDoctors( @RequestBody @Valid DoctorDTO doctorDTO, UriComponentsBuilder uriBuilder ) {
        Doctor newDoctor = repository.save( new Doctor( doctorDTO ) );

        var uri = uriBuilder.path( "/doctors/{id}" ).buildAndExpand( newDoctor.getId() ).toUri();

        return ResponseEntity.created( uri ).body( new DoctorDetailsDTO( newDoctor ) );
    }

    @GetMapping
    public ResponseEntity< Page< DoctorListDTO > > findAllDoctors( @PageableDefault( size = 10, sort = { "name" } ) Pageable pageable ) {
        Page< DoctorListDTO > doctorList = repository.findAllByActiveTrue( pageable ).map( DoctorListDTO :: new );
        return ResponseEntity.ok( doctorList );
    }

    //http://localhost:8080/doctors?sort=name,desc&size=2&page=1
    // por padrão o spring já trás opções de ordenção, não precisa de ação, ou seja, basta utilizar o param na url
    // na requisição http://localhost:8080/doctors?size=1&page=2
    // os param não são obrigatórios
    // size é o controle do número de registros que vamos devolver
    // page é o controle do número da página

    // @PageableDefault( size = 10, sort = { "name" } é o default,
    // quando na URL é passado algum parametro, vai sobrescrever o que está em default


    @PutMapping
    @Transactional
    public ResponseEntity updateDoctor( @RequestBody @Valid UpdateDoctorDTO updateDoctorDTO ) {
        Doctor doctor = repository.getReferenceById( updateDoctorDTO.id() );
        doctor.updateDoctor( updateDoctorDTO );

        return ResponseEntity.ok( new DoctorDetailsDTO( doctor ) );
    }

    // essa é uma exclusão física, ela realmente apaga o registro
//    @DeleteMapping("/{id}")
//    @Transactional
//    public void deleteDoctor( @PathVariable Long id ){
//        repository.deleteById( id );
//    }

    // essa é uma exclusão lógica, ela não realmente apaga o registro. Ela inativa.
    @DeleteMapping( "/{id}" )
    @Transactional
    public ResponseEntity deleteDoctor( @PathVariable Long id ) {
        Doctor doctor = repository.getReferenceById( id );
        doctor.inactive();
        return ResponseEntity.noContent().build();

    }

    @GetMapping( "/{id}" )
    public ResponseEntity getDoctor( @PathVariable Long id ) {
        Doctor doctor = repository.getReferenceById( id );
        return ResponseEntity.ok( new DoctorDetailsDTO( doctor ) );
    }

    // na ideia de evitar tratar com try catch levando em conta que uma exception equivalente pode ocorrer em outras classes
    // temos a forma de utilizar indicada na classe ExceptionsApi
}
