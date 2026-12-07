
class MyCircularQueue {
    private ListNode left;
    private ListNode right;
    private int capacity;

    public MyCircularQueue(int k) {
       capacity = k;
       left = new ListNode(0, null, null);
       right = new ListNode(0, null, left);
       left.next = right;
    }
    
    public boolean enQueue(int value) {
        if (isFull()) {
            return false;
        }
        ListNode current = new ListNode(value, right, right.previous);
        right.previous.next = current;
        right.previous = current;
        capacity--;
        return true;
    }
    
    public boolean deQueue() {
        if (isEmpty()) {
            return false;
        }
        left.next = left.next.next;
        left.next.previous = left;
        capacity++;
        return true;
    }
    
    public int Front() {
        return isEmpty() ? -1 : left.next.value;
    }
    
    public int Rear() {
        return isEmpty() ? -1 : right.previous.value;
    }

    public boolean isEmpty() {
        return left.next == right;
    }

    public boolean isFull() {
        return capacity == 0;
    }
}

class ListNode {
    int value;
    ListNode next;
    ListNode previous;

    ListNode(int value, ListNode next, ListNode previous) {
        this.value = value;
        this.next = next;
        this.previous = previous;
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