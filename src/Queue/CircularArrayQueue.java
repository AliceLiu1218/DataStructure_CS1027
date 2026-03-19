package Queue;
//环形数组可以不用担心每次dequeue操作都要移动数字的位置

public class CircularArrayQueue<T> implements QueueADT<T>{
	private final int DEFAULT_CAPACITY = 100;
	private int count, front, rear;
	private T[] queue;
	
	public CircularArrayQueue() {
		count = 0;
		front = 0;
		rear = -1;
		queue = (T[])(new Object[DEFAULT_CAPACITY]);
	}
	
	public CircularArrayQueue(int intialCapacity) {
		count = 0;
		front = 0;
		rear = -1;
		queue = (T[])(new Object[intialCapacity]);
	}
	
	public void enqueue() {
		
	}
	
	public T dequeue() throws Exception{
		return null;
	}
	
	public T first() throws Exception{
		return null;
	}
	
	public void expandQueue() {
		
	}
}
