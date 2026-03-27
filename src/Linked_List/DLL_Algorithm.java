package Linked_List;
// this class perform algorithms that can be done by linked list
//for both singly linked list and double linked list


public class DLL_Algorithm<T> {
	//add node to double linked list
	
	//delete all negative nodes on a double linked list
	//midterm question
	public void removeNegatives(LinearNodeDLL<T> front,LinearNodeDLL<T> rear ) {
		
		LinearNodeDLL<T> current;
		if ((( front.getDataItem()).compareTo(0) < 0) {
			front = front.getNext();
			if (front != null) {
				front.setPrev(null);
			}else {
				rear = null;
			}
		}
		current = front;
		while(current.getNext() != null) {
			if (current.getDataItem() <0) {
				
			}else {
				current = current.getNext();
			}
		}
	}
}
