package Iterator;

//java.util中 有 API 叫 Iterator
//重写一边Java中的iterator， 方便学习

//java API implementing collection:
//ArrayList  HashSet  LinkedList  TreeSet  Vector

//Using an iterator, we do not need to know how a collection is implemented

//Traverse through the elements of a collection is very common in programming
//Iterator provide a uniform way of doing traverse

public interface Iterator<T> {
	
	public boolean hasNext();
	
	public T next() throws Exception;
	
	//optional method
	public void remove() throws Exception;
	
}
