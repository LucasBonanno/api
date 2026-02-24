package med.voll.api.infra.exception;

import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import jakarta.validation.ValidationException;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

// anotação para indicar ao spring que esta classe serve para tratar erros na api
@RestControllerAdvice
public class ExceptionsApi {

    // anotação para indicar ao spring que quando cair nessa exception deve ser usado esse método
    @ExceptionHandler( EntityNotFoundException.class )
    public ResponseEntity error404() {
        return ResponseEntity.notFound().build();
    }

    // MethodArgumentNotValidException é a exceção que o bean validation utiliza para indicar um campo inválido
    @ExceptionHandler( MethodArgumentNotValidException.class )
    public ResponseEntity error400( MethodArgumentNotValidException ex ) {
        var errors = ex.getFieldErrors();
        return ResponseEntity.badRequest().body( errors.stream().map( DataErrorsValidation :: new ).toList() );
    }

    @ExceptionHandler( ValidationException.class )
    public ResponseEntity errorBusinessRules( ValidationException ex ) {
        return ResponseEntity.badRequest().body( ex.getMessage() );
    }

    private record DataErrorsValidation(String field, String message) {
        public DataErrorsValidation( FieldError error ) {
            this( error.getField(), error.getDefaultMessage() );
        }
    }

}
