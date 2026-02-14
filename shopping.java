public class shopping {
    public static class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
        }
    }

    public static class linkedlist {
        Node head;
        Node tail;

        void addTocart(String data) {
            Node temp = new Node(data);
            if (head == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head = temp;

            }

        }

        void purchase(int idx) {
            Node temp = head;
            if (head == null) {
                System.out.println("No item added!");
            } else {
                System.out.println("Item purchased ");
                for (int i = 0; i <= idx - 1; i++) {
                    System.out.println( "->"+temp.data);
                    temp = temp.next;
                    head = head.next;
                }
                
            }
        }

        void display() {
            Node temp = head;
            if (head == null) {
                System.out.println("no item added!");
            } else {
                while (temp != null) {
                    System.out.println(temp.data + " ");
                    temp = temp.next;
                }
            }
        }

    }

    public static void main(String[] args) {
        linkedlist ll = new linkedlist();
        ll.addTocart("kurta");
        ll.addTocart("shirt");
        ll.display();
        ll.purchase(2);
        

    }
}
