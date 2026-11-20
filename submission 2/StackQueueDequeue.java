import java.util.Stack;
class myStackQueueDequeue {
    private Stack<Integer> EnqueueStack;
    private Stack<Integer> DequeueStack;

    public myStackQueueDequeue() {
        EnqueueStack = new Stack<>();
        DequeueStack = new Stack<>();
    }

    public void enqueue(int value) {
       
            while(!EnqueueStack.isEmpty()) {
                DequeueStack.push(EnqueueStack.pop());
            }
            EnqueueStack.push(value);
            while(!DequeueStack.isEmpty()) {
                EnqueueStack.push(DequeueStack.pop());
            }
        
    }

    public int dequeue() {
        if(EnqueueStack.isEmpty()) {
            throw new java.util.NoSuchElementException("Queue is empty");
        }
        
            
        
        return EnqueueStack.pop();
    }

    public boolean isEmpty() {
        return EnqueueStack.isEmpty();
    }

    
}
public class StackQueueDequeue {
    public static void main(String[] args) {
        myStackQueueDequeue queue = new myStackQueueDequeue();
        queue.enqueue(1);
        queue.enqueue(2);
        queue.dequeue();
        queue.enqueue(3);
        System.out.println(queue.dequeue()); 
        System.out.println(queue.isEmpty()); 
        System.out.println(queue.dequeue()); 
        System.out.println(queue.isEmpty()); 
    }
}