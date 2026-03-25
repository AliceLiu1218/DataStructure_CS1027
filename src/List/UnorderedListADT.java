//The data items do not appear in a particular order

package List;

public interface UnorderedListADT<T> extends ListADT<T> {
	
	public void addToFront(T dataItem);
	
	public void addToRear(T dataItem);
	
	public void addAfter (T dataItem, T target);
}
