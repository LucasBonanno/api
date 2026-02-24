package med.voll.api.controller;

import med.voll.api.domain.doctor.Specialization;
import med.voll.api.domain.schedule.ScheduleAppointmentDTO;
import med.voll.api.domain.schedule.ScheduleDTO;
import med.voll.api.domain.schedule.ScheduleService;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.json.AutoConfigureJsonTesters;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.json.JacksonTester;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

@SpringBootTest
@AutoConfigureMockMvc // para injetar o MockMvc e fazer o mvc funcionar nos testes
@AutoConfigureJsonTesters // para injetar o JacksonTester
class ScheduleControllerTest {

    @Autowired
    private MockMvc mvc; // para simular as requests do padrãom MVC

    @MockBean
    // como na controller Schedule temos o servico que de fato acessa a reposity
    // é necessario MockBean para dizer ao spring mockar o servico e não fazer um consulta no repository de verdade
    private ScheduleService service;

    @Autowired
    // JacksonTester é uma classe utilitária para construir um obj json e utilizar na controller
    // tira a necessidade de fazer string json manualmente
    private JacksonTester< ScheduleDTO > jsonRequest;

    @Autowired
    private JacksonTester< ScheduleAppointmentDTO > jsonResponse;

    @Test
    @DisplayName( "Should return 400" )
    @WithMockUser
        // o spring considera um usuário mockado e logado
    void shouldReturn400() throws Exception {
        var response = mvc.perform( post( "/schedule" ) )
                .andReturn().getResponse();

        assertThat( response.getStatus() ).isEqualTo( HttpStatus.BAD_REQUEST.value() );

    }

    @Test
    @DisplayName( "Should return 200" )
    @WithMockUser
    void shouldReturn200() throws Exception {

        var date = LocalDateTime.now().plusHours( 1 );
        var scheduleDTO = new ScheduleDTO( 2l, 5l, date, Specialization.CARDIOLOGY );
        var scheduleAppointmentDTO = new ScheduleAppointmentDTO( null, 2l, 5l, date );

        when(service.scheduleAppointments( any() )).thenReturn( scheduleAppointmentDTO );

        var response = mvc.perform( post( "/schedule" )
                        .contentType( MediaType.APPLICATION_JSON )
                        .content( jsonRequest.write( scheduleDTO ).getJson() ) )
                .andReturn().getResponse();

        assertThat( response.getStatus() ).isEqualTo( HttpStatus.OK.value() );

        String jsonExpected = jsonResponse.write( scheduleAppointmentDTO ).getJson();

        assertThat( response.getContentAsString() ).isEqualTo( jsonExpected );

    }

}