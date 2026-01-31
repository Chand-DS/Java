package collection;

public class LinkedList {
    int data;
    LinkedList next;
    LinkedList(int data){
        this.data = data;
    }

    public static void main(String[] args) {
        LinkedList n1 = new LinkedList(10);
        LinkedList n2 = new LinkedList(20);
        LinkedList n3  = new LinkedList(30);

        LinkedList head = n1;
        head.next = n2;
        n2.next = n3;
        n3.next = null;
        traverse(head);

    }
    public static LinkedList reverse(LinkedList head){
        LinkedList curr = head;
        LinkedList prev = null;
        while(curr != null){
            LinkedList temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }
        return prev;
    }
    public static void traverse(LinkedList head){
        LinkedList curr = head;
        while (curr != null){
            System.out.print(curr.data+" ");
            curr = curr.next;
        }
    }
}
