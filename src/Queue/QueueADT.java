//always track of front and rear
//单侧 双侧
//可以用不同数据结构来实现Queue 的原理
//操作方法：
//enqueue() 
//dequeue()
//first()
//isEmpty()
//size()
//toString()
package Queue;

public interface QueueADT<T> {
	//add data to the rear of the queue
	public void enqueue (T dataItem);
	
	//remove and return the data at the front of the queue
	public T dequeue() throws Exception;
	
	//return without removing the data item at the front of the queue
	public T first() throws Exception;
	

	public boolean isEmpty();
	
	public int size();
	
	public String toString();
}
