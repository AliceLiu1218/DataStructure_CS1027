package Iterator;

import java.util.Iterator;
import Linked_List.LinearNode;

public class LinkedIterator<T> implements Iterator<T> {

		private int count;
		private LinearNode<T> current;
		
		public LinkedIterator(LinearNode<T> collection, int size) {
			current =  collection;
			count = size;
		}

		@Override
		public boolean hasNext() {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public T next() {
			// TODO Auto-generated method stub
			return null;
		}
}
