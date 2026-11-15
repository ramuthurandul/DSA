import java.util.Stack;

class questackEnqueueFriendly{
    private Stack<Integer> enqueueStack;
    private Stack<Integer> dequeueStack;

    public questackEnqueueFriendly(){
        enqueueStack = new Stack<>();
        dequeueStack = new Stack<>();
    }

    public void enqueue(int x){
        enqueueStack.push(x);
    }
    public int dequeue(){
        if(dequeueStack.isEmpty()){
        if(!enqueueStack.isEmpty()){
        while(!enqueueStack.empty()){
            dequeueStack.push(enqueueStack.pop());
        }
        }
        else{
            throw new java.util.NoSuchElementException("Queue is empty");
        }
        
        }
       
        return dequeueStack.pop();
    }
    public int peek(){
         if(dequeueStack.isEmpty()){
        if(!enqueueStack.isEmpty()){
        while(!enqueueStack.empty()){
            dequeueStack.push(enqueueStack.pop());
        }
        }
        else{
            throw new java.util.NoSuchElementException("Queue is empty");
        }
        
        }
       
        return dequeueStack.peek();

    }
    public boolean isEmpty(){
        boolean result = false;
        if(enqueueStack.isEmpty() && dequeueStack.isEmpty()){
            result =true;
        }
        return result;
    }




}
public class StackQueueEnqueue{
    public static void main(String[] args){
        questackEnqueueFriendly p1=new questackEnqueueFriendly();
        p1.enqueue(25);
        p1.enqueue(75);
        System.out.println(p1.peek());
        p1.dequeue();
        System.out.println(p1.peek());
    }
}
