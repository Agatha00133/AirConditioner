import static org.junit.jupiter.api.Assertions.assertTrue; 
import static org.junit.jupiter.api.Assertions.assertFalse; 
import static org.junit.jupiter.api.Assertions.assertEquals; 
import org.junit.jupiter.api.Test;

public class TestAirConditioner {

    @Test
    public void TestThatAcIsOffInitially() {
        AirConditioner Ac = new AirConditioner();
        assertFalse(Ac.isOn());
        Ac.turnOn();
        assertTrue(Ac.isOn());        
    }

    @Test
    public void TestThatAcIsAt24WhenOn(){
        AirConditioner Ac = new AirConditioner();
        Ac.turnOn();
        assertEquals(24, Ac.getTemperature());

    }

    @Test
    public void TestThatAcCanBeTurnedOnAndOff(){
        AirConditioner Ac = new AirConditioner();
        Ac.turnOn();
        Ac.turnOff();
        assertFalse(Ac.isOn());

    }
        @Test
       public void TestIncreaseTemperature(){
        AirConditioner Ac = new AirConditioner();
        Ac.turnOn();
        Ac.increaseTemperature();
        assertEquals(25,Ac.getTemperature());      

    }
        @Test
        public void TestDecreaseTemperature(){
        AirConditioner Ac = new AirConditioner();
        Ac.turnOn();
        int temp = Ac.getTemperature();
        Ac.decreaseTemperature();
        assertEquals(temp-1,Ac.getTemperature());

        }
       @Test
       public void TestMiximumTemperatureLimit(){
         AirConditioner Ac = new AirConditioner();
        Ac.turnOn();
        for(int index = 0;index < 20;index++){
        Ac.increaseTemperature();
        }
    assertEquals(30,Ac.getTemperature());    
        }
       @Test
       public void TestMinimunTemperatureLimit(){
        AirConditioner Ac = new AirConditioner();
        Ac.turnOn();
        
        for(int value =0;value < 20;value++){
        Ac.decreaseTemperature();

        }

        assertEquals(16,Ac.getTemperature());
        }
        @Test
       public void TestTemperatureDoesNotChangeWhenOff(){
        AirConditioner Ac = new AirConditioner();
        Ac.turnOn();
        int temp = Ac.getTemperature();
        Ac.increaseTemperature();
        Ac.decreaseTemperature();
        assertEquals(temp,Ac.getTemperature());


         }

    }
    
