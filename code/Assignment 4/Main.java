/*************************************************************************
 *
 *  Pace University
 *  Spring 2024
 *  Data Structures and Algorithms
 *
 *  Course: CS 241
 *  Team members: Sadia Oishika
 *
 *  Assignment: 4
 *  Problem: Does hashtable or AVL tree have better running time with big integers
 *  Description: We create a hashtable and AVL tree and see which one has a better running time
 *
 *  Input: 
 *  Output: 
 *
 *  Visible data fields:
 *  COPY DECLARATION OF VISIBLE DATA FIELDS (VARIABLES) HERE
 *
 *  Visible methods:
 *  COPY SIGNATURE OF VISIBLE METHODS HERE
 *
 *
 *   Remarks
 *   -------
 * 1) My estimate for the hashtable would be O(N) for the running time. It's because 
 * you're insterting N times so it would be best if the running time of the worst case 
 * would be O(n) to account the N amount of times of insertion. For searching for a key in the hashtable
 * the big o is O(1+ load factor) for the average case when hashing and finding the key in the linked
 *  
 * 2) My hypothesis is the AVL tree running time is O(n*log N) because for the
 * insertion it's usually O(log N) but to account for the N times of insertion 
 * it should be N*log N.
 * 
 * 3) Construction Time |  n=10^2 | n=10^3| n=10^4| n=10^5 | n=10^6
 *    Hashtable         |414461   |1969841|5649065|28717149|187190155
 *    AVL Tree          |990650   |1738595|9235500|13552246|20450700
 * 
 * 
 * Search Time          |  n=10^2 | n=10^3| n=10^4| n=10^5| n=10^6
 *    Hashtable         |10130    |7455   |20623  |26021  |16671
 *    AVL Tree          |9060     |6998   |12830  |72961  |45447
 * 
 * 4)  With the results of the chart, generally the faster construction is
 * the AVL tree and the faster search is also the AVL tree but slower when
 * the expontent is 5 or greater. These greatly differ from my conjecture
 * from questions 1 and 2. The reason for this is because in the code the 
 * running time for the insert method is O(N log n) due to the balance method in insert being O(log n)
 * and the if else statements in instert are O(n). For the hashtable, due to the integers being very 
 * big the running time would be the worst case and thus for both insert and search its O(N).
 *
 *
 *************************************************************************/
import java.util.Hashtable;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
       Hashtable<Integer, Float> yss= new Hashtable<>(1000, 0.75f);
       AvlTree n= new AvlTree<Integer>();
       System.out.println("Enter the integer: ");
       int mainInt= scan.nextInt();
       long startTime2= System.nanoTime();
       for(int i= 1; i<=mainInt; i++){
        yss.put(i,0.75f);
       }
       System.out.println("t= "+ (System.nanoTime()-startTime2)+ " nanoseconds for the construction of the hashtable");
       
       long startTime= System.nanoTime();
       for(int i= 1; i<=mainInt; i++){
        n.insert(mainInt);
       }
       System.out.println("\nt= "+ (System.nanoTime()-startTime)+ " nanoseconds for the construction of the AVL Tree");

       long startTime4= System.nanoTime();
       yss.containsKey(mainInt+1);
       System.out.println("\nt= "+ (System.nanoTime()-startTime4)+ " nanoseconds for the search of the hashtable");

       long startTime3= System.nanoTime();
       n.contains(mainInt+1);
       System.out.println("\nt= "+ (System.nanoTime()-startTime3)+ " nanoseconds for the search of the AVL tree");
    }
}
