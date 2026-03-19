package List;

public interface Comparable<T> {
	public int compareTo(T otherObject) throws NullPointerException, ClassCastException;
}
