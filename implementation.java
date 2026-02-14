public class implementation {
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static class linkedlist {

        Node head;
        Node tail;
        int size = 0;

        void insertAend(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;
                // System.out.println(head.data);
                // System.out.println(head);
                // System.out.println(head.next);
                tail = temp;

                // System.out.println(tail.data);
                // System.out.println(tail);
                // System.out.println(tail.next);
            } else {
                tail.next = temp;
                System.out.println(tail.next);
                System.out.println(tail);

                tail = temp;
                // System.out.println(head.data);
                System.out.println(tail);
                System.out.println(tail.next);

            }
            size++;
        }

        void insertAtHead(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;
                tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
            size++;
        }

        void insertAtidx(int idx, int val) {
            Node temp = new Node(val);
            Node x = head;

            if (head == null) {
                head = temp;
                tail = temp;
            } else if (idx == 1) {

                temp.next = head;

                head = temp;

            } else if (idx < 0 || idx > size + 1) {
                System.out.println("Invalid positon");
            } else {
                for (int i = 1; i <= idx - 1; i++) {
                    x = x.next;

                }
                temp.next = x.next;

                x.next = temp;

            }
            size++;

        }

        void deleteAtIdx(int idx) {
            Node temp = head;
            if (head == null) {
                System.out.println("List is empty!");
            } else if (idx > size || idx < 0) {
                System.out.println("Node not available!");
            } else if (idx == 1) {
                head = head.next;
                System.out.println(temp.data);
            } else {
                for (int i = 1; i < idx - 1; i++) {
                    temp = temp.next;
                    // System.out.println(temp.data);
                }
                temp.next = temp.next.next;

            }
            size--;
            // System.out.println(size);
        }

        void display() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + "->");
                temp = temp.next;
            }
            System.out.print("Null");
        }

    }

    public static void main(String[] args) {
        linkedlist ll = new linkedlist();
        ll.insertAend(40);
        ll.insertAend(10);
        ll.insertAtHead(50);
        ll.insertAend(20);
        ll.insertAtHead(30);
        ll.insertAtHead(70);
        ll.insertAtHead(90);
        ll.insertAtHead(80);
        ll.display();
        System.out.println();

        ll.insertAtidx(20, 60);
        ll.display();
        System.out.println();

        ll.deleteAtIdx(32);

        ll.display();

    }
}
