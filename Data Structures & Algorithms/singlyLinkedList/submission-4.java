class LinkedList {

    private int size;
    private Node head;
    private Node tail;

    public LinkedList() {
        this.size = 0;
        this.head = null;
        this.tail = null;
    }

    public int get(int i) {
        if (size <= 0) return -1; // unneeded
        if (i >= size) return -1;
        if (i == size - 1) return tail.val;

        Node curr = head;
        for ( int n = 0; n < i; n++ ) {
            curr = curr.next;
        }
        return curr.val;
    }

    public void insertHead(int val) {
        Node newNode = new Node(val, head);
        head = newNode;
        if (size == 0) {
            tail = head;
        }
        size++;
    }

    public void insertTail(int val) {
        Node newNode = new Node(val);
        if (size == 0) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }

        size++;
    }

    public boolean remove(int i) {
        if (size <= 0) return false; // unneeded
        if (i >= size) return false;

        if (i == 0) {
            head = head.next;
            size--;
            if (size == 0) {
                tail = null;
            }
            return true;
        }

        Node curr = head;
        for ( int n = 0; n < i - 1; n++ ) {
            curr = curr.next;
        }

        curr.next = curr.next.next;
        if (i == size - 1) {
            tail = curr;
        }
        size--;
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> list = new ArrayList<>();
        Node currNode = head;
        while (currNode != null) {
            list.add(currNode.val);
            currNode = currNode.next;
        }
        return list;
    }

    private class Node {

        public int val;
        public Node next;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }
}
