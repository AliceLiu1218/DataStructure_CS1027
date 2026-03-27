//用数组实现stack， 注意top的使用
//Array implemented stack
package Stack;

public class ArrayStack<T> implements StackADT<T> {
	private T[] stack;
	private int top;
	private final int DEFAULT_CAPACITY = 100;
	
	//constructor
	public ArrayStack() {
		top = 0;
		stack = (T[])(new Object[DEFAULT_CAPACITY]);
		//一定要注意这个地方的写法， 编译是编译器还不知道T 这个数据类型
		//stack = new T[DEFAULT_CAPACITY] 这是错误的
		
		//stack = (T[ ]) (new Object[initialCapacity]);
		//give a try of if I don't cast the array to T type array
	}
	
	//constructor
	public ArrayStack(int initialCapacity) {
		top = 0;
		stack = (T[])(new Object[initialCapacity]);
	}
	
	//methods
	public void push(T dataItem) {
		if (top == stack.length) {
			expandCapacity();
		}
		
		stack[top] = dataItem;
		top++;
	}
	
	public void expandCapacity() {
		T[] larger = (T[])(new Object[stack.length*2]);
		for (int i = 0; i<stack.length; i++) {
			larger[i] = stack[i];
		}
		
		stack = larger;
	}
	
	public T pop() throws Exception{
		if (top == 0) {
			throw new Exception();
		}else {
			top--;
			T returnItem = stack[top];
			stack[top] = null;
			return returnItem;
		}
	}
	
	public T peek() throws Exception{
		if (top == 0) {
			throw new Exception();
		}else {
			return stack[top-1];
		}
	}
	
	public int size() {
		return top;
	}
	
	public boolean isEmpty() {
		return (top == 0);
	}
	
	public String toString() {
		String result = "Stack:\n";
		
		for (int i=0; i<top; i++) {
			result = result + stack[i].toString() + "\n";
		}
		return result;
	}
}
