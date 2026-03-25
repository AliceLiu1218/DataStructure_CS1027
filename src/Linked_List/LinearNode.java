//Define a Linked List

//Add, Delete, Change, Search, Traverse

// General Algorithm for adding from first node, last node, middle node


//This is the Linear Node class, keep it simple
package Linked_List;

public class LinearNode<T extends Comparable<T>> {

	//Define a linked list
	// Data portion + pointer portion
	// First node in linked list is accessed via head/front pointer
	//a linked list able to store any type of data, use generic type
	//generic type, <T>
	//using generic type from the first line of class, T represent the type of data
	
	
	
	private T dataItem;
	private LinearNode<T> next;
	//constructor1 without parameter
	// called by LinearNode node = new LinearNode();
	public LinearNode( ) {
		next = null;
		dataItem = null;
		}
	
	
	//constructor2, when constructing the node, next = null
	//constructor with parameter
	// called by LinearNode<Integer> node = new Linked_List<>(7);
	//In constructor , I am passing in the value in the ndoe, 
	// for example "hello" 5 etc
	public LinearNode(T value) {
		dataItem = value;
		next = null;
	}
	
	
	//Typical method, method belong to the Node class
	
	//a simple get next method belong to Linear Node class
	//return type LinearNode<T>
	public LinearNode<T> getNext(){
		return next;
	}
	
	//set method does not need a return type, so function type is void
	//Here I am passing  another node in this method
	public void setNext(LinearNode<T> node){
		next = node;
	}
	
	
	//get and set method for instance variable dataItem
	public T getDataItem(){
		return dataItem;
	}
	
	public void setDataItem(T data) {
		dataItem = data;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}






