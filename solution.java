package assign_2.file_2;
import org.junit.*;
public class solution {
    @Test
    public void check(){
        add a=new add();
        Assert.assertEquals(40,a.add(20,20));
        Assert.assertEquals(30,a.add(10,20));
    }
}
