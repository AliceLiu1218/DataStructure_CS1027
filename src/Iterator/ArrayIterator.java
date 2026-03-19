package Iterator;

import java.util.Iterator;

public class ArrayIterator implements Iterator<E> {
	private int count;
	private int current;
	private T[] items;
	
	public ArrayIterator(T[] collection, int size) {
		items = collection;
		count = size;
		current = 0;
	}
	
	public boolean hasNext() {
		
	}
	
	public T next() {
		
	}
}
