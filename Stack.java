public class Stack {
    private Node top; 
    
    public Stack() {
        this.top = null;
    }
    
    
    public void push(Object data) {
        Node newNode = new Node(data);
        newNode.setNext(top); 
        top = newNode;        
    }
    
    
    public Object pop() {
        if (isEmpty()) {
            return null;
        }
        Object data = top.getData();
        top = top.getNext();
        return data;
    }
    

    public Object peek() {
        if (isEmpty()) {
            return null;
        }
        return top.getData();
    }
    
    public boolean isEmpty() {
        return top == null;
    }
}
