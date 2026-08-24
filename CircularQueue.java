// Node class for Circular Linked List
class CNode {
    int data;
    CNode next;
    
    CNode(int data) {
        this.data = data;
        this.next = null;
    }
}

// Circular Queue class using Linked List
class CircularQueue {
    private CNode front;  // Front of queue (deletion end)
    private CNode rear;   // Rear of queue (insertion end)
    
    // Constructor
    public CircularQueue() {
        this.front = null;
        this.rear = null;
    }
    
    // 1. Enqueue (Add element at rear)
    public void enqueue(int x) {
        CNode newNode = new CNode(x);
        
        // If queue is empty
        if (front == null) {
            front = rear = newNode;
            rear.next = front;  // Point to itself (circular)
            return;
        }
        
        // Add new node at rear
        rear.next = newNode;
        rear = newNode;
        rear.next = front;  // Maintain circular link
    }
    
    // 2. Dequeue (Remove element from front)
    public int dequeue() {
        // If queue is empty
        if (front == null) {
            System.out.println("Queue Underflow!");
            return -1;
        }
        
        int data = front.data;
        
        // If only one element is present
        if (front == rear) {
            front = rear = null;
            return data;
        }
        
        // Remove front element
        front = front.next;
        rear.next = front;  // Maintain circular link
        
        return data;
    }
    
    // 3. Peek (View front element without removing)
    public int peek() {
        if (front == null) {
            System.out.println("Queue is Empty!");
            return -1;
        }
        return front.data;
    }
    
    // 4. isEmpty (Check if queue is empty)
    public boolean isEmpty() {
        return front == null;
    }
    
    // 5. Display (Print all elements)
    public void display() {
        if (front == null) {
            System.out.println("Queue is Empty!");
            return;
        }
        
        System.out.print("Queue (Circular): ");
        CNode temp = front;
        do {
            System.out.print(temp.data + " → ");
            temp = temp.next;
        } while (temp != front);  // Stop when we return to front
        System.out.println("(back to front)");
    }
}

// Main class to test
public class Main {
    public static void main(String[] args) {
        CircularQueue cq = new CircularQueue();
        
        cq.enqueue(10);
        cq.enqueue(20);
        cq.enqueue(30);
        cq.display();  // Output: 10 → 20 → 30 → (back to front)
        
        System.out.println("Dequeued: " + cq.dequeue());  // 10
        cq.display();  // Output: 20 → 30 → (back to front)
        
        System.out.println("Front: " + cq.peek());  // 20
        System.out.println("Is Empty? " + cq.isEmpty());  // false
    }
}