class Linear_Queue {

    int arr[];
    int capacity;
    int front, rear;

    public Linear_Queue(int capacity) {
        this.capacity = capacity;
        front = 0;
        rear = 0;
        arr = new int[capacity];
    }

    void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue Overflow");
            return;
        }

        arr[rear] = data;
        rear++;

        System.out.println("Added Successfully");
    }

    int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow");
            return -1;
        }

        int data = arr[front];
        front++;

        return data;
    }

    int peek() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return -1;
        }

        return arr[front];
    }

    void display() {
        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }

        for (int i = front; i < rear; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    boolean isEmpty() {
        return front == rear;
    }

    boolean isFull() {
        return rear == capacity;
    }
}
