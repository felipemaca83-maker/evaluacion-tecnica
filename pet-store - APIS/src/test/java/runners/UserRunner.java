package runners;

import com.intuit.karate.junit5.Karate;

public class UserRunner {
    @Karate.Test
    Karate userRunner() {

        return Karate.run("classpath:co.com.petstore.certificacion/feature/user/user.feature");

    }
}

