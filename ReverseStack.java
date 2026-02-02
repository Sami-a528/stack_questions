import java.util.Stack;

public class ReverseStack {
    public static void PushAtBottom(Stack<Integer> s, int data) {
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top = s.pop();// Store data
        PushAtBottom(s, data);// Call for Next level
        s.push(top); // Push the store data means Top
    }
    public static void reverseOfStack(Stack<Integer>s) {
        if(s.empty()){
            return;
        }
        int top = s.pop();
        reverseOfStack(s);
        PushAtBottom(s, top);
    }
    public static void PrintStack(Stack<Integer> s) {
        while (!s.empty()) {
            System.out.println(s.pop());
        }
    }
    public static void main(String[] args) {
        Stack<Integer> s = new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        //inpute 3, 2, 1
        reverseOfStack(s);
        PrintStack(s);// output 1, 2, 3
    }
}
