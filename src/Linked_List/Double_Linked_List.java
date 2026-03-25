package Linked_List;
//this class define a double linked list
//double linked list always have head and tail node

//this class contain basic operations of double linked list
//add a node to double linked list 
//delete a node from a double linked list

//when the double linked list have no node and only one node are always the edge case


public class Double_Linked_List<T> {
	private LinearNodeDLL<T> head;
	private LinearNodeDLL<T> tail;
	
	//constructor
	public Double_Linked_List() {
		head = null;
		tail = null;
	}
	
	//add a node in double linked list
	//pre to indicate the node we want to insert the node to
	public void insert(LinearNodeDLL<T> newNode, LinearNodeDLL<T> pre) {
		
		if (pre == null) {
			//insert node at front
			newNode.setNext(head);
			head.setPrev(newNode);
			newNode.setPrev(null);
			head = newNode;
			
		}else if(pre == tail) {
			//insert node at tail
			tail.setNext(newNode);
			newNode.setPrev(tail);
			newNode.setNext(null);
			tail = newNode;
			
		}else {
			//insert node in the middle
			newNode.setNext(pre.getNext());
			newNode.getNext().setPrev(newNode);
			pre.setNext(newNode);
			newNode.setPrev(pre);
			
		}
	}
	
	//delete a node from double linked list
	public void delete(LinearNodeDLL<T> nodeToDelete) {
		if(nodeToDelete == head) {
			//delete from front
			head = head.getNext();
			head.setPrev(null);
			
		}else if (nodeToDelete == tail) {
			//delete from tail
			tail = tail.getPrev();
			tail.setNext(null);
			
		}else {
			//delete from middle
			nodeToDelete.getNext().setPrev(nodeToDelete.getPrev());
			nodeToDelete.getPrev().setNext(nodeToDelete.getNext());
			
		}
	}
	
	public void removeNegatives() {
		
		LinearNodeDLL<T> current;
		if ((( head.getDataItem()).compareTo(0) < 0) {
			head = head.getNext();
			if (head != null) {
				head.setPrev(null);
			}else {
				tail = null;
			}
		}
		current = head;
		while(current.getNext() != null) {
			if (current.getDataItem() <0) {
				delete(current);
				
			}else {
				current = current.getNext();
			}
		}
	}
}
