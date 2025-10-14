package datastructuresassignment;
/**
 *
 * @author Wed Badhadha
 */
public class DLL <E> {
    private Node<E> header;
    private Node<E> trailer;
    private int size = 0;
    
    public DLL(){
        header = new Node<E>(null,null,null);
        trailer = new Node<E>(header,null,null);
        header.setNext(trailer);
    }
    
    public int size(){
        return size;
    }
    
    public boolean isEmpty(){
        return size == 0;
    }
    
    public E first(){
        if(this.isEmpty())
            return null;
        else
            return header.getNext().getElement();
    }
    
    public E last(){
        if(this.isEmpty())
            return null;
        else
            return trailer.getPrev().getElement();
    }
    private void addBetween (Node<E> predecessor, E element, Node<E> successor){
        Node<E> newNode = new Node<E>(predecessor, element, successor);
        predecessor.setNext(newNode);
        successor.setPrev(newNode);
        size++;
    }
    
    private E remove(Node<E> node){
        Node<E> predecessor = node.getPrev();
        Node<E> successor = node.getNext();
        predecessor.setNext(successor); // = node.getPrev().setNext(node.getNext());
        successor.setPrev(predecessor); // = node.getNext().setPrev(node.getPrev());
        size--;
        return node.getElement();
    }
    
    public void addFirst(E element){
        addBetween(this.header, element, this.header.getNext());
    }
    
    public void addLast(E element){
        addBetween(this.trailer.getPrev(), element, this.trailer);
    }
    
    public void deleteNode(E element) {
        if (this.isEmpty()) {
            System.out.println("There are no Elements in the list!");
       }
        else{
            boolean flag = false;
            Node<E> c = header.getNext();
            while (c != trailer) {
                if (element.equals(c.getElement())){
                    this.remove(c);
                    System.out.println("Element "+element+" has been delete from the linked list successfully");
                    flag = true;
                    break;
               }    
                else
                    c = c.getNext();
           }
            if(flag == false)
                System.out.println("Element not found!");
       }
    }
    
    public void ForwardTraversal(){
        System.out.print("The liked list elements: ");
        if (this.isEmpty())
            System.out.println("There are no Elements in the list!");
        else{
            Node<E> c = header.getNext();
            while (c != trailer){
                System.out.print(c.getElement()+"  ");
                c = c.getNext();
            }
        System.out.println();
        }
    }
}