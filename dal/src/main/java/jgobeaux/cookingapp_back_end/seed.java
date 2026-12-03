package jgobeaux.cookingapp_back_end;


import jgobeaux.cookingapp_back_end.entities.User;
import jgobeaux.cookingapp_back_end.enums.UserRole;
import jgobeaux.cookingapp_back_end.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class seed implements CommandLineRunner {
    private final UserRepository userRepository;


    @Override
    public void run(String... args) throws Exception {

        if(userRepository.count()==0)
        {
            userRepository.save(new User(UserRole.user,"John Smith","test","test@mail.be" ));
        }

    }
}
