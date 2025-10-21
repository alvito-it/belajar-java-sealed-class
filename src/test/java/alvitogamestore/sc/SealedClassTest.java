package alvitogamestore.sc;

import alvitogamestore.sc.data.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class SealedClassTest {
    @Test
    void example() {
        Employee employee = new Employee();
        Manager manager = new Manager();
    }

    @Test
    void reflection() {
        Assertions.assertTrue(SayHello.class.isSealed());

        Class<?>[] classes = SayHello.class.getPermittedSubclasses();
        Assertions.assertEquals(3, classes.length);
        Assertions.assertEquals(Human.class, classes[0]);
        Assertions.assertEquals(Dog.class, classes[1]);
        Assertions.assertEquals(Cat.class, classes[2]);
    }
}
