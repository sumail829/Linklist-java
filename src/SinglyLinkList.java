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

    public void findMiddle() {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        if (slow != null) {
            System.out.println("Middle: " + slow.data);
        }
    }

    public boolean hasCycle() {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public Node mergeLists(Node list1, Node list2) {

        Node dummy = new Node(0, null);
        Node current = dummy;

        while (list1 != null && list2 != null) {

            if (list1.data <= list2.data) {
                current.next = list1;
                list1 = list1.next;
            } else {
                current.next = list2;
                list2 = list2.next;
            }

            current = current.next;
        }

        if (list1 != null) {
            current.next = list1;
        }

        if (list2 != null) {
            current.next = list2;
        }

        return dummy.next;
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
        list.findMiddle();
        list.hasCycle();

        list.display();

    }



}