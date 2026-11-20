import java.util.NoSuchElementException;
class mySinglyLinkedList{
    private static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    private Node head;

    public mySinglyLinkedList(){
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
        }
    }
    public void remove(int data){
        if(head==null){
            throw new NoSuchElementException("List is empty");
            
        }
        if(head.data==data){
            head=head.next;
            return;
        }
        Node current=head;
        while(current.next!=null){
            if(current.next.data==data){
                current.next=current.next.next;
                return;
            }
            current=current.next;
        }
    }
    public void insertFirst(int data){
        Node newNode=new Node(data);
        newNode.next=head;
        head=newNode;
    }
    public void removeFirst(){
        if(head==null){
            throw new NoSuchElementException("List is empty");
        }
        head=head.next;
    }
    public void insertAtIndex(int index,int data){
        if(index<0){
            throw new IndexOutOfBoundsException("Index cannot be negative");
        }
        if(index==0){
            insertFirst(data);
            return;
        }
        Node newNode=new Node(data);
        Node current=head;
        for(int i=0;i<index-1;i++){
            if(current==null){
                throw new IndexOutOfBoundsException("Index out of bounds");
            }
            current=current.next;
        }
        newNode.next=current.next;
        current.next=newNode;

    }
    public void removeAtIndex(int index){
        if(index<0){
            throw new IndexOutOfBoundsException("Index cannot be negative");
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
    }
    public void inserAtValue(int value,int data){
        Node newNode=new Node(data);
        Node current=head;
        while(current!=null){
            if(current.data==value){
                newNode.next=current.next;
                current.next=newNode;
                return;
            }
            current=current.next;
        }
        throw new NoSuchElementException("Value not found in the list");
    }
    public void removeAtValue(int value){
        if(head==null){
            throw new NoSuchElementException("List is empty");
        }
        if(head.data==value){
            head=head.next;
            return;
        }
        Node current=head;
        while(current.next!=null){
            if(current.next.data==value){
                current.next=current.next.next;
                return;
            }
            current=current.next;
        }
        throw new NoSuchElementException("Value not found in the list");
    }
    public int peek(){
        if(head==null){
            throw new NoSuchElementException("List is empty");
        }
        return head.data;
    }
}

    public class SinglyLinkedList{
        public static void main(String[] args){
            mySinglyLinkedList list=new mySinglyLinkedList();
            list.add(1);
            list.add(2);
            list.add(3);
            list.insertFirst(0);
            list.insertAtIndex(2,5);
            list.inserAtValue(2,4);
            list.remove(3);
            list.removeFirst();
            list.removeAtIndex(1);
            list.removeAtValue(5);
            list.peek();
        }
    }
