//Linked List implemented stack

package Stack;
import Linked_List.LinearNode;

public class LinkedStack<T> implements StackADT<T> {
	private LinearNode<T> top;
	private int count;
	
	
	public LinkedStack() {
		top = null;
		count = 0;
	}
	public T pop() throws Exception{
		if(isEmpty()) {
			throw new Exception();
		}else {
			T result = top.getDataItem();
			top = top.getNext();
			count--;
			return result;
		}
	}
	
	public T peek() throws Exception{
		if(isEmpty()) {
			throw new Exception();
		}else {
			T result = top.getDataItem();
			return result;
		}
	}
	
	public void push(T dataItem) {
		LinearNode<T> temp = new LinearNode<T>(dataItem);
		temp.setNext(top);
		top = temp;
		count++;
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
		return "";
	}
}
