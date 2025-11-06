
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")              // ← 瀏覽器打 http://localhost:8080/
    public String index() {
        return "✅ Easy Shop is running!";
    }

    @GetMapping("/hello")         // ← http://localhost:8080/hello
    public String hello() {
        return "Hello from Spring Boot + MariaDB!";
    }
}