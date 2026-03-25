//讲到抽象数据结构时， 介绍了 接口 interface

//define the required methods for stack
//pop()
//peek()
//push()
//isEmpty()
//size()
//toString()

//Interface must be public
//In interface, constant must be declared as static final
//embrace generic data type for the interface

//用interface的好处， 实现是可以有多态

//usage of stack: keep track of the most recent 

//a list of abstract method
package Stack;

public interface StackADT<T> {
	//pop()
	public void push(T dataItem);
	
	//pop()
	public T pop() throws Exception;
	//There is one question need to pay attention,
	//How will you pop from an empty stack?????
	
	//peek()
	public T peek() throws Exception;
	//How will you see and check element from empty stack?????
	
	//isEmpty()
	public boolean isEmpty();
	
	//size()
	public int size();
	
	//toString()
	public String toString();
}
