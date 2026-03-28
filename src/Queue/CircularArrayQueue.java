package Queue;
//环形数组可以不用担心每次dequeue操作都要移动数字的位置
//避免弹出后前部数组空间的浪费
//以及每次弹出后， 都要把后面内容向前移动一次

public class CircularArrayQueue<T> implements QueueADT<T>{
	private final int DEFAULT_CAPACITY = 100;
	private int count, front, rear;
	private T[] queue;
	
	//constructor
	public CircularArrayQueue() {
		count = 0;
		front = 0;
		rear = -1;
		queue = (T[])(new Object[DEFAULT_CAPACITY]);
	}
	
	//constructor
	public CircularArrayQueue(int intialCapacity) {
		count = 0;
		front = 0;
		rear = -1;
		queue = (T[])(new Object[intialCapacity]);
	}
	
	public void enqueue(T dataItem) {
		count++;
	}
	
	public T dequeue() throws Exception{
		return null;
	}
	
	public T first() throws Exception{
		return null;
	}
	
	public void expandCapacity() {
		
	}
	
	public boolean isEmpty() {
		return true;
	}
	
	public int size() {
		return 0;
	}
	
	public String toString() {
		return "";
	}

	
}
