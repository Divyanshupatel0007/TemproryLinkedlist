public class foodOrder {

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

        void Orderitem(String data) {
            Node temp = new Node(data);
            if (head == null) {
                head = tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }
        }

        void CancelOrder(int idx) {
            Node temp = head;
            if (head == null) {
                System.out.println("No item added !");

            }
            if (idx == 1) {
                head = head.next;
            } else {
                for (int i = 1; i <= idx - 1; i++) {
                    temp = temp.next;

                }
                temp.next = temp.next.next;

            }

        }

        void display() {
            Node temp = head;
            if (head == null) {
                System.out.println("No item added !");

            } else {
                while (temp != null) {
                    System.out.print(temp.data + "->");
                    temp = temp.next;
                }
                System.out.println("Add more item");

            }
        }

    }

    public static void main(String[] args) {
        linkedlist ll = new linkedlist();
        ll.Orderitem("pizza");
        ll.Orderitem("Burger");
        ll.Orderitem("Fry");
        ll.Orderitem("Roll");
        ll.Orderitem("Tacos");

        ll.display();
        ll.CancelOrder(3);

        ll.display();

    }
}
