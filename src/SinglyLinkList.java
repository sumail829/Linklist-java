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


    public static void main(String[] args) {

        SinglyLinkList list = new SinglyLinkList();
        list.createList();
        list.display();
    }



}