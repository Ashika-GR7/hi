package info;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Liltest{

    @Test
    void tocheck() {
        Liltest obj = new Liltest();
        boolean res = obj.checkprime(18);
        assertEquals(false, res, "18 should not be prime");
    }

	private boolean checkprime(int i) {
		// TODO Auto-generated method stub
		return false;
	}
}
