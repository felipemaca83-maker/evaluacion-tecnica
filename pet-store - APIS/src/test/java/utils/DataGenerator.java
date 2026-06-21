package utils;

import com.github.javafaker.Faker;
import java.util.HashMap;
import java.util.Map;

public class DataGenerator {
    public static Map<String, Object> generarUsuario() {

        Faker faker                 = new Faker();
        Map<String, Object> usuario = new HashMap<>();

        usuario.put("username",  faker.name().username());
        usuario.put("firstName", faker.name().firstName());
        usuario.put("lastName",  faker.name().lastName());
        usuario.put("email",     faker.internet().emailAddress());
        usuario.put("password",  faker.internet().password());
        usuario.put("phone",     faker.phoneNumber().cellPhone());

        return usuario;
    }
}