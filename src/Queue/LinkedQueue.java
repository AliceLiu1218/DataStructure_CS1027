package Queue;


import Linked_List.LinearNode;

public class LinkedQueue<T> implements QueueADT<T> {
	private LinearNode<T> front, rear;
	private int count;
	
	public LinkedQueue() {
		front = null;
		rear = null;
		count = 0;
	}
	
	public void enqueue(T dataItem) {
		
	}
	
	public T dequeue() {
		return null;
		
	}
	
	public T first() {
		return null;
	}
	
	public boolean isEmpty() {
		return true;
	}
	
	public int size() {
		return 0;
	}
	
	public String toString() {
		return null;
	}
}
