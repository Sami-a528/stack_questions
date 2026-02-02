import java.util.Stack;

public class NxtGreterLeft {
    public static void main(String[] args) {
        int arr[] = {5, 2, 6, 3, 1};
        Stack<Integer> s = new Stack<>();
        int nextGreater[] = new int[arr.length];

        for(int i=0;i<arr.length;i++){
            while (!s.isEmpty() && arr[s.peek()]<=arr[i]) {
                s.pop();
            }
            if(s.isEmpty()){
                nextGreater[i] = -1;
            }else{
                nextGreater[i] = arr[s.peek()];
            }
        }
        for(int i=0;i<nextGreater.length;i++){
            System.out.print(nextGreater[i] + " ");
        }
        System.out.println();
    }
}
