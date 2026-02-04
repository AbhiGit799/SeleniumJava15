import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PS1 extends PS{



    @Test
    public void testRun()
    {
        int a=3;
        doThis();

        PS2 ps2 = new PS2(3);

        System.out.println("Value after increment: " + ps2.increment());

        System.out.println("Value after decrement: " + ps2.decrement());

        System.out.println("Value after multiply by two: " + ps2.multiplyByTwo());

        System.out.println("Value after multiply by three: " + ps2.multiplyByThree());


    }


}
