package med.voll.api.domain.doctor;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import med.voll.api.domain.address.AddressDTO;

/**
 * Lançado oficialmente no Java 16, mas disponível desde o Java 14 de maneira experimental, o Record é um recurso que permite representar uma classe imutável, contendo apenas atributos, construtor e métodos de leitura, de uma maneira muito simples e enxuta.
 * <p>
 * Esse tipo de classe se encaixa perfeitamente para representar classes DTO, já que seu objetivo é apenas representar dados que serão recebidos ou devolvidos pela API, sem nenhum tipo de comportamento.
 * não há necessidade de add private nos atributos, ele já é considerado
 *
 * @param name
 * @param email
 * @param crm
 * @param specialization
 * @param address
 */

public record DoctorDTO(
        @NotBlank(message = "[Esta é uma mensagem personalizada] Nome é um campo obrigatório")//também já valida null e notblank é somente para campos string
        String name,
        @NotBlank
        @Email
        String email,
        @NotBlank
        String phone,
        @NotBlank
        @Pattern( regexp = "\\d{4,6}")
        String crm,
        @NotNull
        Specialization specialization,
        @NotNull
        @Valid // para indicar que o que estiver dentro desse outro dto tbm seja validado
        AddressDTO address) {

}
