import java.util.*;

public class SinglyLinkList{
    static class  Node{
        int data;
        Node next;

        public Node(int data,Node n){
            this.data=data;
            this.next=n;
        }
    }
    Node head;
    int size;
    public void createList() {

        Node third = new Node(30, null);
        Node second = new Node(20, third);
        Node first = new Node(10, second);

        head = first;
        size = 3;
    }
    public void display(){
       Node temp=head;
       while( temp!=null){
           System.out.print(temp.data + " ");

           temp = temp.next;
       }
    }

    //Insert Element in the beginning of the link list


    public void firstNode(int data){
//        if(Node==null){
//            return;
//        }


        head=new Node(data,head);
        size++;
    }

    public void lastNode(int data) {
        Node newNode = new Node(data, null);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }
        size++;
    }

    // insert element at any position
    public void elementAtPos(int data,int pos){

        if (pos < 0 || pos > size) {
            System.out.println("Invalid position");
            return;
        }
        if (pos == 0) {
            firstNode(data);
            return;
        }
       Node temp=head;
       for(int i=0;i<pos-1;i++){
           temp=temp.next;

       }
        Node newNode = new Node(data,  temp.next);
        temp.next=newNode;
        size++;
    }

    public void deleteAtPos(int pos) {
        if(pos>=size  || pos < 0 ){
            System.out.print("Invalid postion");
            return;
        }
        if (pos == 0) {
            head = head.next;
            size--;
            return;
        }

        Node temp=head;

        for(int i=0;i<pos-1;i++){
            temp=temp.next;
        }

        temp.next=temp.next.next;
        size--;

    }

    public void reverse(){
        Node prev=null;
        Node current=head;

       while(current!=null){
           Node next=current.next;
           current.next=prev;
           prev=current;
           current=next;

       }
        head=prev;
    }



    public static void main(String[] args) {

        SinglyLinkList list = new SinglyLinkList();
        list.createList();
        list.display();
        list.firstNode(50);
        list.lastNode(60);

        list.elementAtPos(90,2);
        list.display();
        list.reverse();
        list.deleteAtPos(2);
        System.out.println(" ");

        list.display();

    }



}