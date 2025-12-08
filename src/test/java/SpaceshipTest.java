import com.example.cosmic_delivery.fxControllers.GameUI;
import com.example.cosmic_delivery.models.SafePlanet;
import com.example.cosmic_delivery.models.Spaceship;
import org.junit.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SpaceshipTest {
    @Test
    public void testMoney() {
        Spaceship spaceship = new Spaceship();
        spaceship.addMoney(100);
        spaceship.removeMoney(50);

        assertEquals(50, spaceship.getMoney());
    }
    @Test
    public void testAddFuel(){
        Spaceship spaceship = new Spaceship();
        spaceship.setFuel(100);
        spaceship.addFuel(100);
        assertEquals(200, spaceship.getFuel());
    }
    @Test
    public void testRemoveFuel(){
        Spaceship spaceship = new Spaceship();
        spaceship.setFuel(100);
        spaceship.removeFuel(100);
        assertEquals(0, spaceship.getFuel());
    }
    @Test
    public void testSetFuelTank(){
        Spaceship spaceship = new Spaceship();
        spaceship.setFuelTank(100);
        assertEquals(100, spaceship.getFuelTank());
    }
    @Test
    public void testAddFuelTank(){
        Spaceship spaceship = new Spaceship();
        spaceship.addFuelTank(500);
        assertEquals(500, spaceship.getFuelTank());
    }
}
