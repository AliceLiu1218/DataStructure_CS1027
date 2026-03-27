//I need another class for operation of Linked List
//only one public class inside of one class file

// This class contain the basic operation of single linked list, like add node, delete node

//single linked list always have a head node

package Linked_List;

class LinkedList<T extends Comparable<T>>{
	//To perform any operation of Linked List, we need a head node,
	//But before starting,  we will make head Node point to null.
	//Define a head Node, make head to be an actual node:
	private LinearNode<T> head;
	//constructor of class Linked List, in this class, point head to start with null
	public LinkedList() {
		head = null;
	}
	
	//Add(Insert) from front, middle, last
	public void insert(LinearNode<T> newNode, LinearNode<T> pre ) {
		//when pre is null, add newnode to the first position
		if (pre == null) {
			newNode.setNext(head);
			head = newNode;
		}
		
		//when pre and next has referenced value, add the node in middle and the end
		else {
			//define a helper node successor
			LinearNode<T> next = pre.getNext();
			newNode.setNext(next);
			pre.setNext(newNode);
		}
	}
	
	//Delete, Delete from front middle last
	//Parameter is the to be deleted node
	public void delete(LinearNode<T> nodeToDelete) {
		
		LinearNode<T> curr, pre;
		curr = head;
		pre = null;
		
		//we never have track of the node before current node in single linked list
		//we need a while loop to place the pre and curr node
		//pre reference the node before the node to delete and curr reference to the node to be deleted
		while(curr != null && curr != nodeToDelete) {
			pre = curr;
			curr = curr.getNext();
		}
		
		//start to delete the node(curr)
		//this condition means there is no such node to delete
		if (curr == null) {
			return;
		//this condition delete node from front middle and last
		}else {
			//this condition remove the node from front
			if (pre == null) {
				head = head.getNext();
			//this condition remove node from middle and last
			}else {
				pre.setNext(curr.getNext());
			}
		}
	}
	
	//Search
	//Check
	//Traverse
}



