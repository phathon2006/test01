import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class bmiTest {

    @Test
    public void testTC01() {
        bmi b = new bmi();
        double resultBmi = b.calculateBmi(60.0, 170.0);
        assertEquals(20.8, resultBmi, 0.01);
        assertEquals(bmi.BmiCategory.NORMAL, b.classify(resultBmi));
    }
}