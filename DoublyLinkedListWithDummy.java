
/**
 * This class is designed to create a doubly linked list with a dummy head and tail node and implement methods for this list
 * 
 * Fields:
 * - int count: number of elements in the list excluding the dummy nodes
 * 
 * Constructors:
 * - DoublyLinkedListWithDummy(): initializes count as 0 and head and tail as null
 * 
 * Methods:
 * 
 * -clear(): return type is void; removes all nodes from the list so the only two remaining are head and tail
 * -getFirst(): returns the value of the first non dummy node
 * -getLast(): returns the value of the last non dummy node
 * -getNode(int idx): given the index of a node get indexes through the list to find the node with said value and returns that node
 * -get(int i): takes in a node at location i calls the getNode() method and returns the value of that node
 * -set(int i, E new_val): set value at location i to new_val and returns the old value
 * -insertAfter(E value, DoublyLinkedNode previous): creates a new node that contains value after the previous node
 * -add(int idx, E value): inserts the value E at a given location idx
 * -addFirst(E value): updates the node after head to hold value
 * -addLast(E value):updates the node before tail to hold value
 * -toString(): creates a string representation of the list with the elements in order and seperated by commas and enclosed in brackets, returns this String
 * -toStringReverse(): creates a string representation of the list with the elements in reverse order and seperated by commas and enclosed in brackets, returns this String
 * -delete(DoublyLinkedNode Node): takes in a node and removes it from the list and returns the value it held
 * -removeFirst(): removes the first non dummy node from the list and returns the value it held
 * removeLast(): removes the last non dummy node from the list and returns the value it held 
 * remove(E value): removes a value from list (if there are repeats of that value only one is removed), and returns the removed value
 * remove(int idx): removes a the value at a specific idx from the list and returns the value that it held
 * indexOf(E value): given a specific value this method finds the first location this value is at, if it is not in the list returns -1 
 * lastIndexOf(E value): given a specific value this method finds the last location this value is at, if it is not in the list returns -1 
 * contains(E Value): this method finds if a specific value is in the list and if so returns true, if not returns false
 * 
 * @author Sydney Reis
 */

public class DoublyLinkedListWithDummy<E> extends DoublyLinkedList<E>{
    
    /**
     * int count: number of nodes in list excluding head and tail
     */
    private int count;

    /**
     * this constructor initializes count at zero and creates an empty list where head and tail hold null and point to eachother
     */
    DoublyLinkedListWithDummy(){
        this.count = 0;
        head = new DoublyLinkedNode<E>(null);
        tail = new DoublyLinkedNode<E>(null);
        head.setNext(tail);
        tail.setPrevious(head);
    }

    /**
     * this method removes all non dummy nodes from the list so only head and tail remain
     */
    public void clear(){
        head.setNext(tail);
        tail.setPrevious(head);
        count = 0;
    }

    /**
     * this method gets the value of the first node excluding head
     * 
     * @return E, value of first non dummy node
     */
    public E getFirst(){
        return head.getNext().getValue();
    }

    /**
     * this method gets the value of the last node excluding tail
     * 
     * @return E, value of last non dummy node
     */
   public E getLast(){
        return tail.getPrevious().getValue();
    }

    /**
     * this method takes in an index and returns the node located there
     * 
     * @param idx, location of the node
     * 
     * @return DoublyLinkedNode<E>, node at location idx
     */
    private DoublyLinkedNode<E> getNode (int idx){
        DoublyLinkedNode <E> cur = head.getNext();

        // goes through the list (excluding dummy nodes) and calls the next node in the list until the node at idx is found
        for(int i = 0; i < idx - 1; i++){
            cur = cur.getNext();
        }
        return cur;
    } 

    /**
     * this method finds the node at location i and returns the value that it holds
     * 
     * @param i, index of node you are looking for
     * 
     * @return E, value node holds
     */
    public E get(int i){
        return getNode(i).getValue();
    }

    /**
     * this method sets the value at location i to new_val and returns the previously held value
     * 
     * @param i, index of node whose value will be changed
     * @param new_val, value the node will be set to
     * 
     * @return E, value previously held at location i
     */
    public E set(int i, E new_val){
        DoublyLinkedNode <E> cur = getNode(i);
        //E old_val = cur.getPrevious().getValue();
        E old_val = cur.getValue();
        cur.setValue(new_val);
        return old_val;

    }

    /**
     * this method creates a new node that contains value after the previous node
     * 
     * @param value, value to be held by new node
     * @param previous, node before new node
     */
    private void insertAfter(E value, DoublyLinkedNode<E> previous){
        DoublyLinkedNode <E> new_node = new DoublyLinkedNode<E>(value);
        DoublyLinkedNode <E> next = previous.getNext();

        // new_node set before next and after previous node and count is increased by 1
        previous.setNext(new_node);
        next.setPrevious(new_node);
        new_node.setNext(next);
        new_node.setPrevious(previous);
        count ++;

    }

    /**
     * this method inserts value E at the location idx
     * 
     * @param idx, location where value is to be inserted
     * @param value, value to be inserted at location idx
     */
    public void add(int idx, E value){
        DoublyLinkedNode <E> current = getNode(idx+1);
        DoublyLinkedNode <E> previous = current.getPrevious();
        insertAfter(value, previous);
    }

    /**
     * this method updates the node that is after head to hold value
     * 
     * @param value, new value of the node ater head
     */
    public void addFirst(E value){
        insertAfter(value, head);
    }

    /**
     * this method updates the node that is before tail to hold value
     * 
     * @param value, new value of the node before tail
     */
    public void addLast (E value){
        insertAfter(value, tail.getPrevious());
    }

    /**
     * this method creates a string representation of the list with the elements in order and seperated by commas and enclosed in brackets
     * 
     * @return String, string representation of the list
     */
    public String toString(){
        DoublyLinkedNode <E> curr = head.getNext();
        String list = "[";

        // each item in the list is converted to a String and added to list until the index equals count
        for (int i = 0; i < count; i++){
            if(i == count - 1){
                list += curr.toString();
            }
            else{
                list += curr.toString();
                list += ", ";
                curr = curr.getNext();
        }}
        list += "]";
        return list;
    } 
    
    /**
     * this method creates a string representation of the list with the elements in reverse order and seperated by commas and enclosed in brackets
     * 
     * @return String, string representation of list in reverse order
     */
    public String toStringReverse(){
        DoublyLinkedNode <E> curr = tail.getPrevious();
        String list = "[";

        // starting at the end of the list and moving backwards each node is converted to a string and added to list until i equals count
        for (int i = 0; i < count; i++){
            if(i == count -1){
                list += curr.toString();
            }
            else{
                list += curr.toString();
                list += ", ";
                curr = curr.getPrevious();
            }
        }
        list += "]";
        return list;
    }

    /**
     * this method takes in a node and removes it from the list
     * 
     * @param Node, node to be removed
     * 
     * @return E, value held by node before deletion 
     */
    private E delete (DoublyLinkedNode <E> Node){
        E old_val = Node.getValue();
        DoublyLinkedNode <E> previous = Node.getPrevious();
        DoublyLinkedNode <E> next = Node.getNext();

        previous.setNext(next);
        next.setPrevious(previous);

        count --;
        return old_val;
    }

    /**
     * this method removes the node after head
     * 
     * @return E, the value held by node before deletion
     */
    public E removeFirst(){
        DoublyLinkedNode <E> first_node  = head.getNext();
        return delete(first_node);

    }

    /**
     * this method removes the node before tail
     * 
     * @return E, the value held by node before deletion
     */
    public E removeLast(){
        DoublyLinkedNode <E> last_node  = tail.getPrevious();
        return delete(last_node);
    }

    /**
     * this method removes a value from list (if there are repeats of that value only one is removed)
     * 
     * @param value, value to be removed
     * 
     * @return E, value held by node before deletion
     */
    public E remove(E value){
        DoublyLinkedNode <E> curr  = head.getNext();

        //checks each node to see if their value equals value and if so delete is called on that node if not curr is set to the next node in the list and cycle continues until the value is found or the whole list has been checked
        for(int i=0; i  < count; i++){
            if(curr.getValue().equals(value)){
                delete(curr);
                break;
            }else{
                curr = curr.getNext();
            }
        }
        return value;
    }

    /**
     * this method removes a the value at a specific idx from the list
     * 
     * @param idx, index of node to be removes
     * 
     * @return E, value held by node at location idx before deletion
     */
    public E remove (int idx){
        E val = get(idx);
        return remove(val);
    }

    /**
     * finds the first index that value is located at
     * 
     * @param value, value to be found in the list
     * 
     * @return int, index of value but if value is not in the list returns -1
     */
    public int indexOf(E value){
        DoublyLinkedNode <E> cur = head.getNext();

        //checks each node in the list in order to see if their value equals value and if so the index of that node is returned, if not cur is set to the next node and the cycle continues until the index is found or the whole list has been checked
        for (int i = 0; i < count; i++){
            if (cur.getValue().equals(value)){
                return i;
            }else{
                cur = cur.getNext();
        }
        }
        return -1;
    }

    /**
     * finds the last index that value is located at
     * 
     * @param value, value to be found in list
     * 
     * @return int, index of value but if value is not in the list returns -1
     */
    public int lastIndexOf(E value){
        DoublyLinkedNode <E> cur = tail.getPrevious();

        //checks each node in the list starting at the last index and working backwards to see if their value equals value and if so the index of that node is returned, if not cur is set to the previous node and the cycle continues until the index is found or the whole list has been checked
        for (int i = 0; i < count; i++){
            if (cur.getValue().equals(value)){
                return i;
            }else{
                cur = cur.getPrevious();
        }
        }
        return -1;
    }

    /**
     * this methods checks if the list contains a certain value
     * 
     * @param value, to be searched for
     * 
     * @return boolean, true if it is in list, false if not
     */
    public boolean contains(E value){
        DoublyLinkedNode <E> cur = head.getNext();

        // checks each element in the list to see if its value equals the desired value, continues until value is found or the whole list has been checked
        for(int i = 0; i < count; i++){
            if (cur.getValue().equals(value)){
                return true;
            }else{
                cur = cur.getNext();
            }
        }
        return false;
    }

}

