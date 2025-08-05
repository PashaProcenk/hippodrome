import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mockStatic;

class HorseTest {

    @Test
     void constructor_NullNameParamPassed_ThrowsIllegalException(){
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Horse(null, 1, 2));
        assertEquals("Name cannot be null.",exception.getMessage());
    }

    @ParameterizedTest
    @ValueSource(strings ={ " ","  ", "\n", "\n\n","\t","\t\t","\t \t"})
     void constructor_EmptyNameParamPassed_ThrowsIllegalException(String name){
        String expectedMessage = "Name cannot be blank.";
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, 1, 2));
        assertEquals(expectedMessage, exception.getMessage());
    }

    @Test
     void constructor_NegativeSpeedParamPassed_ThrowsIllegalException(){
        String expectedMessage = "Speed cannot be negative.";
        String name ="testName";
        double speed = -5;
        double distance = 2;

        Throwable exception = assertThrows(IllegalArgumentException.class, () -> new Horse(name, speed, distance));
        assertEquals(expectedMessage,exception.getMessage());
    }

    @Test
     void constructor_NegativeDistanceParamPassed_ThrowsIllegalException(){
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
    void move_CallsRandomDoubleMethodWithCorrectParams() {
       try(MockedStatic<Horse> horseMockedStatic = mockStatic(Horse.class)) {
           Horse horse = new Horse("testName",1,2);

           horse.move();

           horseMockedStatic.verify(()->Horse.getRandomDouble(0.2, 0.9));
       }
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.2, 0.3, 0,4, 0.8, 0.9, 40, 155, 5})
    public void move_Calculates(double fakeRandomValue){
        String name = "testName";
        double min = 0.2;
        double max = 0.9;
        double speed = 2.5;
        double distance = 250;
        Horse horse = new Horse(name,speed,distance);

        double expectedDistance = distance + speed * fakeRandomValue;

        try(MockedStatic<Horse> horseMockedStatic = mockStatic(Horse.class)) {
            horseMockedStatic.when(()->Horse.getRandomDouble(min,max)).thenReturn(fakeRandomValue);

            horse.move();

            assertEquals(expectedDistance, horse.getDistance());

        }
    }

    @Test
    void getRandomDouble() {
    }
}