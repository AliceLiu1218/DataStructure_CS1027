//I need another class for operation of Linked List
//only one public class inside of one class file

// This class cantain the basic operation of linked list, like add node, delete node

package Linked_List;

class LinkedList<T>{
	//To perform any operation of Linked List, we need a head node,
	//But before starting,  we will make head Node point to null.
	//Define a head Node, make head to be an actual node:
	private LinearNode<T> head;
	//constructor of class Linked List, so that head will point to null
	public LinkedList() {
		head = null;
	}
	
	//Add(Insert) from front, middle, last
	public void insert(LinearNode<T> newNode, LinearNode<T> Predecessor ) {
		//insert new Node to the first position of linked list
		if (Predecessor == null) {
			newNode.setNext(head);
			head = newNode;
		}
		else {
			//define a helper node successor
			LinearNode<T> succ = Predecessor.getNext();
			newNode.setNext(succ);
			Predecessor.setNext(newNode);
		}
	}
	
	//Delete, Delete from front middle last
	//Parameter is the to be deleted node
	public void delete(LinearNode<T> node) {
		//Declare two helper node
		LinearNode<T> curr, pre;
		//Initialize the two helper nodes
		curr = head;
		pre = null;
		//put help node curr and pre to the place where the deleting node is at
		while(curr != null && curr != node) {
			// move pre first, then move curr
			pre = curr;
			curr = curr.getNext();
		}
		if (curr == null) {
			return;
		}else {
			//Linked list only have one node
			//linked list become null
			if (pre == null) {
				//move head to null
				head = head.getNext();
			}else {
				pre.setNext(curr.getNext());
			}
		}
	}
	
	//Search
	//Check
	//Traverse
}



