import java.util.LinkedList;

class mypopStack{
 private LinkedList<Integer> pushQueue;
    private LinkedList<Integer> popQueue;

    public mypopStack(){
        pushQueue = new LinkedList<>();
        popQueue = new LinkedList<>();
    }
    public void push(int x){
        popQueue.add(x);
        while(!pushQueue.isEmpty()) {
            popQueue.add(pushQueue.remove());
        }
        LinkedList<Integer> temp=pushQueue;
        pushQueue=popQueue; 
        popQueue=temp;
            
    }
    public int pop(){
        return pushQueue.remove();
    }
    public int top(){
        return pushQueue.peek();
    }
    public boolean empty(){
        return pushQueue.isEmpty();
    }
}
public class QueueStackpop{
    public static void main(String[] args){
        mypopStack p1=new mypopStack();
        p1.push(25);
        p1.push(75);
        System.out.println(p1.top());
        p1.pop();
    }
}

