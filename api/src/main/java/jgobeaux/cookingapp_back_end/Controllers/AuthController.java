package jgobeaux.cookingapp_back_end.Controllers;

import jgobeaux.cookingapp_back_end.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private  final AuthService authService;

    @PostMapping
    public ResponseEntity<Void> login()
    {
        return  ResponseEntity.ok().build();
    }

    @PostMapping
    public  ResponseEntity<Void> logout()
    {
        return ResponseEntity.ok().build();

    }

    @PostMapping
    public  ResponseEntity<Void> register()
    {
        return ResponseEntity.ok().build();
    }


}
