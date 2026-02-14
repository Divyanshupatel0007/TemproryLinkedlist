class basicLL {
    private static class Node {
        int data;

        Node next;

        Node(int data) {
            this.data = data;
            System.out.println(data);
            System.out.println(this.data);

        }
    }

    public static void main(String[] args) {
        Node a = new Node(10);
        Node d = new Node(0);
        Node b = new Node(20);
        Node c = new Node(30);
        a.next = b;
        System.out.println(c.next);
        System.out.println(b.next);
        b.next = c;
        d.next = a;
        System.out.println("d = " + d);
        System.out.println("d ad " + d.next);
        System.out.println(a.data);
        System.out.println("A=" + a);
        System.out.println("b =" + b);
        System.out.println("C =" + c);
        System.out.println("A ad =" + a.next);
        System.out.println("B ad =" + b.next);
        System.out.println(c.next);

    }

}
