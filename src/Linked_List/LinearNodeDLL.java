//这是课件上的双向链表的代码
package Linked_List;

//This is double linked list class definition

public class LinearNodeDLL<T> {
	private LinearNodeDLL<T> next;
	private LinearNodeDLL<T> prev;
	private T dataItem;
	
	public LinearNodeDLL() {
		next = null;
		prev = null;
		dataItem = null;
	}
	
	public LinearNodeDLL(T value) {
		next = null;
		prev = null;
		dataItem = value;
		
	}
	
	public LinearNodeDLL<T> getNext(){
		return next;
	}
	
	public LinearNodeDLL<T> getPrev(){
		return prev;
	}
	
	public T getDataItem(){
		return dataItem;
	}
	
	public void setPrev(LinearNodeDLL<T> node) {
		prev = node;
	}
	
	public void setNext(LinearNodeDLL<T> node) {
		next = node;
	}
	
	public void setDataItem(T value) {
		dataItem = value;
	}
	
}
