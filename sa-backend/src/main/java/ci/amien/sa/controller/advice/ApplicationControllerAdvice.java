package ci.amien.sa.controller.advice;

import ci.amien.sa.dto.ErrorEntity;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import static org.springframework.http.HttpStatus.BAD_REQUEST;

@ControllerAdvice
public class ApplicationControllerAdvice {
    @ResponseStatus(BAD_REQUEST)
    @ExceptionHandler({EntityNotFoundException.class, RuntimeException.class})
    public @ResponseBody ErrorEntity handelException(EntityNotFoundException exception){
        return new ErrorEntity(null, exception.getMessage());
    }
}
