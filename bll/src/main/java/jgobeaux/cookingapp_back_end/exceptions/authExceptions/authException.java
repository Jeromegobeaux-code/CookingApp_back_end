package jgobeaux.cookingapp_back_end.exceptions.authExceptions;

import jgobeaux.cookingapp_back_end.exceptions.BaseException;
import org.springframework.http.HttpStatus;

public class authException extends BaseException {
    public authException(HttpStatus httpStatus, Object body) {
        super(httpStatus,body,"user");
    }
}
