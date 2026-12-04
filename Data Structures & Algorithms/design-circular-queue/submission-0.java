class MyCircularQueue {

    LinkedList head;
    LinkedList tail;
    int capacity;
    int counter;

    class LinkedList{
        
        int value;
        LinkedList next;
        public LinkedList(){
            this.value = -1;
        }

    }

    public MyCircularQueue(int k) {

        head = new LinkedList();
        LinkedList current = head;

        capacity = k;
        counter = 0;

        // Create k nodes in a circular linked list
        for (int i = 1; i < k; i++) {
            current.next = new LinkedList();
            current = current.next;
        }

        current.next = head;

        // No elements have been inserted yet
        tail = null;
    
    }
    
    public boolean enQueue(int value) {
         if (isFull()) {
            return false;
        }

        if (isEmpty()) {
            // First element goes into head
            head.value = value;
            tail = head;
        } else {
            // Insert into the next circular node
            tail = tail.next;
            tail.value = value;
        }

        counter++;
        return true;
    }
    
    public boolean deQueue() {
        
         if (isEmpty()) {
            return false;
        }

        head.value = -1;
        head = head.next;
        counter--;

        if (counter == 0) {
            tail = null;
        }

        return true;
    

    }
    
    public int Front() {
          if (isEmpty()) {
            return -1;
        }

        return head.value;
    }
    
    public int Rear() {
        if (isEmpty()) {
            return -1;
        }

        return tail.value;

        
    }
    
    public boolean isEmpty() {

        return counter == 0;
           
        
    }
    
    public boolean isFull() {

        return counter == capacity;
        
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */