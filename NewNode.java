package comparingListsPackage;

public class NewNode<T> {
	
	private NewNode<T> nextNode;
	private NewNode<T> prevNode;
	private T data;
	
	public NewNode() {
		data = null;
		nextNode = null;
	}
	
	public NewNode(T t) {
		data = t;
		nextNode = null;
		prevNode = null;
	}
	
	public NewNode(T t, NewNode<T> prevNode) {
		data = t;
		this.prevNode = prevNode;
	}
	
	public T getData() {
		return data;
	}
	
	public NewNode<T> getNextNode() {
		return nextNode;
	}
	
	public NewNode<T> getPrevNode() {
		return prevNode;
	}
	
	public void setData(T t) {
		data = t;
	}
	
	public void setNextNode(NewNode<T> nextNode) {
		this.nextNode = nextNode;
	}
	
	public void setPrevNode(NewNode<T> prevNode) {
		this.prevNode = prevNode;
	}
	
	public void addNewNode(T t) {
		nextNode = new NewNode<T>(t, this);
	}
	
	public void insertNode(T t) {
		NewNode<T> temp = new NewNode<T>(t);
		temp.setNextNode(this.nextNode);
		nextNode = temp;
	}
	
	public String toString() {
		return data + " " + nextNode;
	}
}

	

