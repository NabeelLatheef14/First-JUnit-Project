import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.platform.runner.JUnitPlatform;
import org.junit.runner.RunWith;

@RunWith(JUnitPlatform.class)
public class GreetingImplTest {

    Greeting greeting;

    @BeforeEach
    public void startup(){
        System.out.println("Startup");
        greeting = new GreetingImpl();
    }

    @Test
    public void checkGreetReturnsExpectedOutputOrNot() {
        System.out.println("checkGreetReturnsExpectedOutputOrNot");
        String result = greeting.greet("Nabeel");
        Assertions.assertNotNull(result);
        Assertions.assertEquals("Hello Nabeel", result);
    }

    @Test
    public void checkGreetThrowsIllegalArgumentExceptionOrNot() {
        System.out.println("checkGreetThrowsIllegalArgumentExceptionOrNot");
        Greeting greeting = new GreetingImpl();
        Assertions.assertThrows(IllegalArgumentException.class, () ->  greeting.greet(""));
    }

    @AfterEach
    public void cleanup(){
        System.out.println("CleanUp");
        greeting = null;
    }

}
