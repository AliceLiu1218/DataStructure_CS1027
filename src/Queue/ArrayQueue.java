package Queue;

public class ArrayQueue<T> implements QueueADT<T> {
	private final int DEFAULT_CAPACITY = 100;
	private int count;
	private T[] queue;
	
	public ArrayQueue() {
		count = 0;
		queue = (T[])(new Object[DEFAULT_CAPACITY]);
	}
	
	public ArrayQueue(int initialCapacity) {
		count = 0;
		queue = (T[])(new Object[initialCapacity]);
	}
	
	public void enqueue(T dataItem) {
		if (count == queue.length) {
			expandCapacity();
		}else {
			queue[count] = dataItem;
			count++;
		}
	}
	
	public T dequeue() throws Exception {
		if (count == 0) {
			throw new Exception();
		}else {
			T result = queue[0];
			count--;
			//shift the rest
			for(int i=0; i<count; i++) {
				queue[i] = queue[i+1];
			}
			return result;
		}
		
	}
	
	public T first() throws Exception {
		if (count == 0) {
			throw new Exception();
		}else {
			return queue[0];
		}

	}
	
	public boolean isEmpty() {
		if (count == 0) {
			return true;
		}else {
			return false;
		}
	}
	
	public int size() {
		return count;
	}
	
	public String toString() {
		return null;
	}
	
	public void expandCapacity() {
		
	}
	
}
