//The data items are referenced by their position in the list, called their index

package List;

public interface IndexedListADT<T> extends ListADT<T> {
	public void add(int index, T dataItem);
	
	public void set(int index, T dataItem);
	
	public T get(int index);
	
	public int indexOf(T dataItem);
	
	public T remove(int index);
}
