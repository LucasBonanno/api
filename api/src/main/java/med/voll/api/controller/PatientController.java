package med.voll.api.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import med.voll.api.domain.patient.Patient;
import med.voll.api.domain.patient.PatientDTO;
import med.voll.api.domain.patient.PatientDetailsDTO;
import med.voll.api.domain.patient.PatientListDTO;
import med.voll.api.domain.patient.PatientRepository;
import med.voll.api.domain.patient.UpdatePatientDTO;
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
@RequestMapping( "/patients" )
@SecurityRequirement(name = "bearer-key")
public class PatientController {

    @Autowired
    private PatientRepository repository;

    @PostMapping
    @Transactional
    public ResponseEntity addPatients( @RequestBody @Valid PatientDTO patientDTO, UriComponentsBuilder uriBuilder ) {
        Patient newPatient = repository.save( new Patient( patientDTO ) );

        var uri = uriBuilder.path( "/patients/{id}" ).buildAndExpand( newPatient.getId() ).toUri();

        return ResponseEntity.created( uri ).body( new PatientDetailsDTO( newPatient ) );
    }

    @GetMapping
    public ResponseEntity< Page< PatientListDTO > > findAllPatients( @PageableDefault( size = 10, sort = { "name" } ) Pageable pageable ) {
        Page< PatientListDTO > patientList = repository.findAllByActiveTrue( pageable ).map( PatientListDTO :: new );
        return ResponseEntity.ok( patientList );
    }

    @PutMapping
    @Transactional
    public ResponseEntity updatePatient( @RequestBody @Valid UpdatePatientDTO updatePatientDTO ) {
        Patient patient = repository.getReferenceById( updatePatientDTO.id() );
        patient.updatePatient( updatePatientDTO );

        return ResponseEntity.ok( new PatientDetailsDTO( patient ) );
    }

    @DeleteMapping( "/{id}" )
    @Transactional
    public ResponseEntity deletePatient( @PathVariable Long id ) {
        Patient patient = repository.getReferenceById( id );
        patient.inactive();
        return ResponseEntity.noContent().build();

    }

    @GetMapping( "/{id}" )
    public ResponseEntity getPatient( @PathVariable Long id ) {
        Patient patient = repository.getReferenceById( id );
        return ResponseEntity.ok( new PatientDetailsDTO( patient ) );
    }
}
