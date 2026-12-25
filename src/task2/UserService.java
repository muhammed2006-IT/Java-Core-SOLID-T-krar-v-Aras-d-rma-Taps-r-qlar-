package task2;

import java.util.logging.Logger;

public class UserService {

    //Real Java layihələrində System.out.println() əvəzinə SLF4J + Logback daha çox istifadə olunur, çünki logları idarə etmək, filtrləmək və problemləri araşdırmaq daha rahatdır.
    //- SLF4J — Java kodunda log metodlarını çağırmaq üçün interfeysdir.
    //- Logback — logların hara və hansı formatda yazılmasını həyata keçirən kitabxanadır.


    private static final Logger logger =
            Logger.getLogger(UserService.class.getName());

    public void register(boolean weakPassword, boolean userExists) {

        logger.fine("Register is starting......");

        if (userExists) {
            logger.severe("User already exist");
            return;
        }

        if (weakPassword) {
            logger.warning("Password is weak");
            return;
        }
        logger.info("User registered successfully");

    }
}

