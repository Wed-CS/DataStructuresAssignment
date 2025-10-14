package datastructuresassignment;
/**
 *
 * @author Wed Badahdah
 */
public class Node<E> {
    private Node<E> prev;
    private E element;
    private Node<E> next;
    
    public Node (Node<E> prev, E element, Node<E> next){
        this.prev = prev;
        this.element = element;
        this.next = next;
    }
    
    public Node<E> getPrev(){
        return prev;
    }
    
    public E getElement(){
        return element;
    }
    
    public Node<E> getNext(){
        return next;
    }
    
    public void setPrev(Node<E> prev){
        this.prev = prev;
    }
    
    public void setElement(E element){
        this.element = element;
    }
    
    public void setNext(Node<E> next){
        this.next = next;
    }
}