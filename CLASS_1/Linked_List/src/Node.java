
public class Node {

    public static class NodeData {
        int data;
        NodeData next;

        public NodeData(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public static NodeData head;
    public static NodeData tail;
    public static int size = 0;

    // Add at beginning
    public void addFirst(int data) {
        NodeData newNode = new NodeData(data);

        if (head == null) {
            head = tail = newNode;
            size++;
            return;
        }

        newNode.next = head;
        head = newNode;
        size++;
    }

    // Add at end
    public void addLast(int data) {
        NodeData newNode = new NodeData(data);

        if (head == null) {
            head = tail = newNode;
            size++;
            return;
        }

        tail.next = newNode;
        tail = newNode;
        size++;
    }

    // Add at specific index
    public void addmid(int data, int idx) {
        if (idx < 0 || idx > size) {
            System.out.println("Invalid Index");
            return;
        }

        if (idx == 0) {
            addFirst(data);
            return;
        }

        if (idx == size) {
            addLast(data);
            return;
        }

        NodeData newNode = new NodeData(data);
        NodeData temp = head;

        for (int i = 0; i < idx - 1; i++) {
            temp = temp.next;
        }

        newNode.next = temp.next;
        temp.next = newNode;
        size++;
    }

    // Print Linked List
    public void print() {
        if (head == null) {
            System.out.println("Empty");
            return;
        }

        NodeData temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    // Remove first node
    public int removef() {
        if (size == 0) {
            System.out.println("Empty");
            return Integer.MIN_VALUE;
        }

        int value = head.data;

        if (size == 1) {
            head = tail = null;
        } else {
            head = head.next;
        }

        size--;
        return value;
    }

    // Remove last node
    public int removel() {
        if (size == 0) {
            System.out.println("Empty");
            return Integer.MIN_VALUE;
        }

        if (size == 1) {
            int val = head.data;
            head = tail = null;
            size = 0;
            return val;
        }

        NodeData prev = head;

        for (int i = 0; i < size - 2; i++) {
            prev = prev.next;
        }

        int val = tail.data;
        prev.next = null;
        tail = prev;
        size--;

        return val;
    }

    // Remove node at specific index
    public int remove(int idx) {
        if (idx < 0 || idx >= size) {
            System.out.println("Invalid Index");
            return Integer.MIN_VALUE;
        }

        if (idx == 0) {
            return removef();
        }

        if (idx == size - 1) {
            return removel();
        }

        NodeData prev = head;

        for (int i = 0; i < idx - 1; i++) {
            prev = prev.next;
        }

        int value = prev.next.data;
        prev.next = prev.next.next;
        size--;

        return value;
    }

    // Search an element (Iterative)
    public int search(int key) {
        NodeData temp = head;
        int index = 0;

        while (temp != null) {
            if (temp.data == key) {
                return index;
            }

            temp = temp.next;
            index++;
        }

        return -1;
    }

    // Iterative search
    public int itrsearch(int key) {
        NodeData temp = head;
        int i = 0;

        while (temp != null) {
            if (temp.data == key) {
                return i;
            }

            temp = temp.next;
            i++;
        }

        return -1;
    }
    public int helper(NodeData head , int key ){
        if(head==null){
            return -1;
        }
        if(head.data==key){
            return 0;
        }
        int idx = helper(head.next,key);
            if(idx==-1){
                return -1 ;
            }
            return idx+1;
    }
    public void reverse(){
        NodeData prev= null;
        NodeData curr= tail = head;
        NodeData next ;
        while(curr!=null){
            next = curr.next;
            curr.next= prev;
            prev=curr;
            curr=next;
        }
        head= prev;
    }
    // Main method
    public static void main(String[] args) {
        Node ll = new Node();

        ll.addFirst(2);
        ll.addLast(1);
        ll.addLast(3);
        ll.addLast(4);

        ll.addmid(25, 2);

//        System.out.println("Linked List:");
//        ll.print();
//
//        System.out.println("Size: " + size);
//
//        System.out.println("Remove First: " + ll.removef());
//        ll.print();
//
////        System.out.println("Remove Last: " + ll.removel());
////        ll.print();
////
////        System.out.println("Remove at index 1: " + ll.remove(1));
////        ll.print();
//
//        System.out.println("Search 3: Index " + ll.search(3));

        System.out.println("Final Size: " + size);
        ll.reverse();
        ll.print();
    }
}
