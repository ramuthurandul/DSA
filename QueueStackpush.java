import java.util.LinkedList;

class mypushStack{
    private LinkedList<Integer> pushQueue;
    private LinkedList<Integer> popQueue;

    public mypushStack(){
        pushQueue = new LinkedList<>();
        popQueue = new LinkedList<>();
    }
    public void push(int x){
         pushQueue.add(x);
    }
    public int pop(){
        while(pushQueue.size()>1){
            popQueue.add(pushQueue.remove());
        }
        int poppedElement = pushQueue.remove();
        LinkedList<Integer> temp=pushQueue;
        pushQueue=popQueue;
        popQueue=temp;
        return poppedElement;
    }
    public int top(){
        return pushQueue.peek();
    }
    public boolean empty(){
        return pushQueue.isEmpty();
    }
}
public class QueueStackpush{
    public static void main(String[] args){
        mypushStack p1=new mypushStack();
        p1.push(25);
        p1.push(75);
        System.out.println(p1.top());
        p1.pop();
}}