package med.voll.api.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import med.voll.api.domain.schedule.ScheduleAppointmentDTO;
import med.voll.api.domain.schedule.ScheduleDTO;
import med.voll.api.domain.schedule.ScheduleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping( "/schedule" )
@SecurityRequirement(name = "bearer-key")
public class ScheduleController {
    @Autowired
    private ScheduleService service;

    @PostMapping
    @Transactional
    // selecionar alt + insert e escolher a opção Test...
    public ResponseEntity schedule( @RequestBody @Valid ScheduleDTO scheduleDTO ) {

        var scheduleAppointmentDTO = service.scheduleAppointments( scheduleDTO );

        return ResponseEntity.ok( scheduleAppointmentDTO );
    }
}
