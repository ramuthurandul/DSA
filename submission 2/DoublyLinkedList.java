import java.util.NoSuchElementException;
class myDoublyLinkedList{
    private Node head;
    

    public class Node{
        int data;
        Node next;
        Node prev;

        Node(int data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
  
    public myDoublyLinkedList(){
        this.head=null;
        
    }
    public void add(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
        }
        else{
            Node current=head;
            while(current.next!=null){
                current=current.next;
            }
            current.next=newNode;
            newNode.prev=current;
        }
    }
    public void removeLast() {
    if (head == null) {
        throw new NoSuchElementException("List is empty");
    }

    // Only one node
    if (head.next == null) {
        head = null;
        return;
    }

    Node current = head;
    while (current.next.next != null) {
        current = current.next;
    }
    current.next = null;
    }
    public void insertFirst(int data){
        Node newNode=new Node(data);
        newNode.next=head;
        if(head!=null){
            head.prev=newNode;
        }
        head=newNode;
    }
    public void removeFirst(){
        if(head==null){
            throw new NoSuchElementException("List is empty");
        }
        head=head.next;
        if(head!=null){
            head.prev=null;
        }
    }
    public void insertAtIndex(int index, int data) {
        if (index < 0) {
            throw new IndexOutOfBoundsException("Index cannot be negative");
        }
        if (index == 0) {
            insertFirst(data);
            return;
        }
        if (head == null) {
            throw new IndexOutOfBoundsException("Index out of bounds");
        }

        Node current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
            if (current == null) {
                throw new IndexOutOfBoundsException("Index out of bounds");
            }
        }

        Node newNode = new Node(data);
        newNode.next = current.next;
        if (current.next != null) {
            current.next.prev = newNode;
        }
        current.next = newNode;
        newNode.prev = current;
    }
    public void removeAtIndex(int index){
        if(index<0){
            throw new IndexOutOfBoundsException("Index cannot be negative");
        }
        if(head==null){
            throw new NoSuchElementException("List is empty");
        }
        if(index==0){
            removeFirst();
            return;
        }
        Node current=head;
        for(int i=0;i<index-1;i++){
            if(current==null){
                throw new IndexOutOfBoundsException("Index out of bounds");
            }
            current=current.next;
        }
        if(current.next==null){
            throw new IndexOutOfBoundsException("Index out of bounds");
        }
        current.next=current.next.next;
        if(current.next!=null){
            current.next.prev=current;
        }
    }
    public int peek(){
        if(head==null){
            throw new NoSuchElementException("List is empty");
        }
        return head.data;
    }

}
public class DoublyLinkedList {
    public static void main(String[] args) {
        myDoublyLinkedList list = new myDoublyLinkedList();
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println("Peek: " + list.peek()); 
        list.removeFirst();
        System.out.println("Peek after removing first: " + list.peek()); 
        list.insertAtIndex(1, 4);
        list.removeAtIndex(0);
        System.out.println("Peek after removing at index 0: " + list.peek()); 
    }
}