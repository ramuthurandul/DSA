import java.util.NoSuchElementException;
class unboundedArrayStack{
    private  int[] array;
    private int top;
    private static final int CAPACITY =4;

    public unboundedArrayStack(){
        array = new int[CAPACITY];
        
        top = -1;
    }

    public void push(int x){
        if(top==array.length-1){
           resize(2*array.length);
        }
        
            array[++top]=x;
        

    }
    public int pop(){
        if(top==-1){
            throw new NoSuchElementException("No elements to pop!");
        }
        else{
           return array[top--];
        }
    }
    public int top(){
        return array[top];
    }
    private void resize(int y){
        int[] newArray = new int[y];
        for(int i=0;i<array.length;i++){
            newArray[i]=array[i];
        }
        array=newArray;
    }

}
public class ArrayStack{
    public static void main(String[] args){
        unboundedArrayStack p1=new unboundedArrayStack();
        p1.push(25);
        p1.push(75);
        System.out.println(p1.top());
        p1.pop();
        System.out.println(p1.top());
    }
}