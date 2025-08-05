import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class HorseTest {

    @Test
    public void constructor_NullNameParamPassed_ThrowsIllegalException(){
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Horse(null, 1, 2));
        assertEquals("Name cannot be null.",exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings ={ " ","  ", "\n", "\n\n","\t","\t\t","\t \t"})
    public void constructor_EmptyNameParamPassed_ThrowsIllegalException(String name){
        String expectedMessage = "Name cannot be blank.";
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, 1, 2));
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
    public void constructor_NegativeSpeedParamPassed_ThrowsIllegalException(){
        String expectedMessage = "Speed cannot be negative.";
        String name ="testName";
        double speed = -5;
        double distance = 2;

        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, speed, distance));
        assertEquals(expectedMessage,exception.getMessage());
    }

    @Test
    public void constructor_NegativeDistanceParamPassed_ThrowsIllegalException(){
        String expectedMessage = "Distance cannot be negative.";
        String name ="testName";
        double speed = 5;
        double distance = -5;

        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, speed, distance));
        assertEquals(expectedMessage,exception.getMessage());
    }

    @Test
    void getName_ReturnsCorrectName() {
        String name ="testName";
        double speed = 5;
        double distance = 5;
        Horse horse = new Horse(name, speed, distance);

        String actualName = horse.getName();

        assertEquals(name, actualName);
    }

    @Test
    void getSpeed_ReturnsCorrectSpeed() {
        String name ="testName";
        double speed = 5;
        double distance = 5;
        Horse horse = new Horse(name, speed, distance);

        double actualSpeed = horse.getSpeed();

        assertEquals(speed, actualSpeed);
    }

    @Test
    void getDistance_ReturnsCorrectDistance() {
        String name ="testName";
        double speed = 5;
        double distance = 5;
        Horse horse = new Horse(name, speed, distance);

        double actualDistance = horse.getDistance();

        assertEquals(distance, actualDistance);
    }


    @Test
    void move() {
    }

    @Test
    void getRandomDouble() {
    }
}