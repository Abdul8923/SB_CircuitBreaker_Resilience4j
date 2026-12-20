package in.ashokit.rest;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetRestController {

    //name- same as yml file name

    @GetMapping("/greet")
    @CircuitBreaker(name="greetService",
            fallbackMethod = "myFallback")
    public String greet(){
        // true fallback
        // false same method
        if(false){
            throw new RuntimeException("Greet Method Excecuted Succesfully");
        }
        return "Good Morning !!";
    }

    // my fallback Method
    public String myFallback(Exception ex){
        return "FallBack : Service Unavailable";
    }
}
