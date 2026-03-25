package Tree;

import Iterator.Iterator;

//This interface define the operations of a binary tree

public interface BinaryTreeADT<T> {
	public T getRoot ();
	public boolean isEmpty();
	public int size();
	public T find (T targetElement);
	public String toString();
	public Iterator<T> iteratorInOrder();
	public Iterator<T> iteratorPreOrder();
	public Iterator<T> iteratorPostOrder();
	public Iterator<T> iteratorLevelOrder();

}
