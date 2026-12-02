package comparingListsPackage;

public class NewLinkedList<T> implements NewList<T>{
	
	private NewNode<T> nodeHead;
	private NewNode<T> nodeTail;
	private int size;
	
	public NewLinkedList() {
		nodeHead = new NewNode<T>();
		nodeTail = nodeHead;
		size = 0;
	}

	/**
	 * Gets the value at the index. Traversal starts at either the head or tail depending on which is closer.
	 */
	public T get(int index) {
		NewNode<T> test = null;
		if (index <= size / 2) {
			test = nodeHead;
			for (int i = 0; i < index; i++) {
				test = test.getNextNode();
			}
		} else {
			test = nodeTail;
			for (int i = size - 1; i > index; i--) {
				test = test.getPrevNode();
			}
		}
		return test.getData();
	}
	
	public void add(T t) {
		add(size, t);
	}
	
	/**
	 * Adds the value to the given index. Traversal starts at the head.
	 */
	public void add(int index, T t) {
		NewNode<T> temp = nodeHead;
		if (size == 0) {
			nodeHead.setData(t);
		} else if (index == 0) {
			NewNode<T> temp2 = new NewNode<>(t);
			temp.setPrevNode(temp2);
			temp2.setNextNode(temp);
			nodeHead = temp2;
			if (size == 1) {
				traverse();
			}
		} else if (index == size) {
			temp = nodeTail;
			temp.addNewNode(t);
			nodeTail = temp.getNextNode();	
		} else {
			temp = nodeHead;
			for (int i = 0; i < index - 1; i++) {
			temp = temp.getNextNode();
			}
			if (index == size) {
				temp.addNewNode(t);
				
			}
			else {
				temp.insertNode(t);
			}
		}
		size++;
		
	}
	
	/**
	 * Removes the given index and bridges the gaps between nodes. Traversal starts at the head or tail based on which is closer.
	 */
	public void remove(int index) {
		NewNode<T> temp = nodeHead;
		if (size == 1) {
			nodeHead = new NewNode<T>();
			nodeTail = nodeHead;
			size = 0;
			return;
		}
		if (index <= size / 2) {
			if (index == 0) {
				nodeHead = nodeHead.getNextNode();
			} else {
				for(int i = 1; i < index; i++) {
					temp = temp.getNextNode();
				}
				temp.getNextNode().getNextNode().setPrevNode(temp);
				temp.setNextNode(temp.getNextNode().getNextNode());
			}
		} else {
			temp = nodeTail;
			if (index == size) {
				temp.getPrevNode().setNextNode(null);
				nodeTail = temp.getPrevNode();
			} else {
				for(int i = size - 2; i > index; i--) {
					temp = temp.getPrevNode();
				}
				temp.getPrevNode().getPrevNode().setNextNode(temp);
				temp.setPrevNode(temp.getPrevNode().getPrevNode());
			}
		}
		size--;
	}
	
	public void traverse() {
		NewNode<T> temp = nodeHead;
		while(temp.getNextNode() != null) {
			temp = temp.getNextNode();
		}
		nodeTail = temp;
	}
	
	public int size() {
		return size;
	}
	
	public NewNode<T> getNodeHead() {
		return nodeHead;
	}
	
	public NewNode<T> getNodeTail() {
		return nodeTail;
	}
	
	public String toString() {
		if (nodeHead == null) {
			return "[]";
		}
		return "[" + nodeHead.toString().substring(0, nodeHead.toString().length() - 5).replace(" ", ", ") + "]";
	}
	
	//Testing LinkedList add and remove by tail.
	public static void main(String[] args) {
		NewLinkedList<Integer> a = new NewLinkedList<>();
		for (int i = 0; i < 10; i++) {
			a.add(0, i);
			System.out.println(a + " " + a.getNodeTail());
		}
		
		System.out.println(a.get(8));
		
		for (int i = 0; i < 15; i++) {
			a.add(i);
			System.out.println(a + " " + a.getNodeTail());
		}
		
		for (int i = 0; i < 25; i++) {
			a.remove(a.size());
			System.out.println(a + " " + a.getNodeTail());
		}
		
		for (int i = 0; i < 10; i++) {
			a.add(i);
			System.out.println(a + " " + a.getNodeTail());
		}
		
		for (int i = 0; i < 10; i++) {
			a.add(5, i);
			System.out.println(a + " " + a.getNodeTail());
		}
	}
}

