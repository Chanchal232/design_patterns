import org.example.MyStack;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;

public class MyTest{

    @Test
    public void test(){

    }

    @Test
    public void emptyTest(){
        MyStack stack = new MyStack();
        Assertions.assertTrue(stack.isEmpty());
    }

    @Test
    public void push(){
        MyStack stack = new MyStack();
        stack.push(new Object());
        Assertions.assertFalse(stack.isEmpty());
    }

    @Test
    public void pop(){
        MyStack stack = new MyStack();
        Object a1 = new Object();
        Object a2 = new Object();
        stack.push(a1);
        stack.push(a2);
        Object poppedElement = stack.pop();
        Object poppedElementSecond = stack.pop();
        Assertions.assertEquals(a2,poppedElement);
        Assertions.assertEquals(a1,poppedElementSecond);
    }

    @Test
    public void size(){
        MyStack stack = new MyStack();
        stack.push(new Object());
        Assertions.assertEquals(1,stack.size());
        stack.push(new Object());
        Assertions.assertEquals(2,stack.size());
    }

    @Test
    public void peek() {
        MyStack stack = new MyStack();
        Object a1 = new Object();
        Object a2 = new Object();
        stack.push(a1);
        stack.push(a2);
        Object poppedElement = stack.peek();
        Object poppedElementSecond = stack.peek();
        Assertions.assertEquals(a2,poppedElement);
        Assertions.assertEquals(a2,poppedElementSecond);
    }
}