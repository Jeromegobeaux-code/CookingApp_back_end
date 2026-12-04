package jgobeaux.cookingapp_back_end.exceptions;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import org.springframework.http.HttpStatus;

@EqualsAndHashCode(callSuper = false) @ToString
public abstract class BaseException extends RuntimeException{

    @Getter
    private String section;

    @Getter
    private final HttpStatus status;

    @Getter
    private final Object body;

    public  BaseException(HttpStatus status, Object body, String section) {
        this.status = status;
        this.body = body;
        this.section = section;

    }

}
