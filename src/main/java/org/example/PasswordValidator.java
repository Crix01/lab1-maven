import java.util.regex.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.fasterxml.jackson.databind.ObjectMapper;

public class PasswordValidator {
    private static final Logger logger = LogManager.getLogger(PasswordValidator.class);

    public static void main(String[] args) {
        String password = "Password123";
        Pattern pattern = Pattern.compile("^(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d]{8,16}$");
        Matcher matcher = pattern.matcher(password);

        if (matcher.matches()) {
            logger.info("True.");
        } else {
            logger.error("False.");
        }

        try {
            ObjectMapper mapper = new ObjectMapper();
            User user = new User("Ivan", 25, "ivan@mail.ru");
            String json = mapper.writeValueAsString(user);
            logger.info("JSON: " + json);

            String jsonInput = "{\"name\":\"Maria\",\"age\":30,\"email\":\"maria@mail.ru\"}";
            User user2 = mapper.readValue(jsonInput, User.class);
            logger.info("Deserialized: " + user2.getName());
        } catch (Exception e) {
            logger.error("JSON error: " + e.getMessage());
        }
    }
}