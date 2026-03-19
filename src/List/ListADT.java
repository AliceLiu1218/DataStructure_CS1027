package List;

//List has linear ordering, like stack and queue, but more flexible
//add and remove data does not have to be at the front and end of the list

//java中， 自带的和List相关的interface：
//ArrayList, LinkedList
public interface ListADT<T> {
	public void removeFirst();
	
	public void removeLast();
	
	public void remove(T dataItem);
	
	public T first();
	
	public T last();
	
	public boolean contains(T target);
	
	public boolean isEmpty();
	
	public int size();
	
	public String toString();
}
