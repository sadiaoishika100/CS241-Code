import java.util.*;  
import java.util.Collections;
public class MyPriorityQueue<T> {

    
    private LinkedList<T> a;
    //constructor 
    MyPriorityQueue(){
        a = new LinkedList<>();
        }

    public void insert(T pir){
        a.add(pir);
        
}

    public String extractMin(){
    T head= a.getFirst();
    a.removeFirst();
    return ""+head;
    } 
}