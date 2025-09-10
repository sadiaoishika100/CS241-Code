import java.util.*;
/**
 * 
 * Pace University
 *  Spring 2024
 *  Data Structures and Algorithms
 *
 *  Course: CS 241
 *  Team members: Sadia Oishika
 *  Other collaborators: none
 *  References: none
 *
 *  Assignment: 3
 *  Problem: find how to make a skewed and balanced binary search tree and how to find the runtime
 *  Description: goal is to create a skewed and balanced binary tree and find their runtime in nanoseconds to see which one is more efficient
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
 *
 *   PUT ALL NON-CODING ANSWERS HERE (NOTHING ELSE WILL BE GRADED)
 *
 *
 * 
 1)        Skewed BST | Balanced BST
 *  Search   O(N)     |  O(log N)
 * 
 *  2) Skewed BST is O(N) because of the chain like structure of it which resembles a linkedlist.
 * Since a skewed BST has a pattern of parent then child its deepth is is a N-1 which makes it 
 * O(N) due to it being linear and the entire tree resembling a chain. The balanced BST is O(log N) 
 * because the height being O(log N) on the upper bound and combined with the balance condition the 
 * balanced and thus the AVL follows results in a O(log N). The operations the balance condition uses
 * have the run time of O(log N) thus the search of it being O(log N) due to it following similar conditions to
 * the balance condition. 
 * 
 *  4) Search | n=10^2 | n=10^3 | n=10^4 | n=10100  | n=10310
 *  Skewed BST|55165   |227065  |906365  |912488    |941461  
 * 
 *  5) The skewed BST follows its run time of O(N) because the run time grows sinificantly faster
 * than the balanced BST. If you take the log of the log of the skewed BST's nanoseconds it roughly
 * matches the nanoseconds of the balance BST. For the skewed BST the equation is N+1= O(N) running time
 * due to its list structure thus the run time is like O(N). 
 * 
 *  7)  Search | n=10^2 | n=10^3 | n=10^4 | n=10^5 | n=10^6
 * Balanced BST|8125    |8487    |12773   |15634   | 21349
 * 
 *  8) With the running time of the balanced BST it's much shorter than of the Skewed BST. 
 * For the balanced BST the equation is like log_2(N+1)= O(log N) running time since in code the log base is always
 * 2 and in the balanced BST it goes to the direction of n is greater or less than the root then it divides by 2 
 * and compares n to the next root. The divided by 2 is where the log gets its base 2 and thus the searching runtime
 * is roughly the log of the running time of the skewed BST. 
 */

 //this is the test file for assignment 3
public class main {
    public static void seq(int low, int high, BinarySearchTree t){
        if (low<=high){
            int mid= (low+high)/2;
            t.insert(mid);
            seq(low,mid-1,t);
            seq(mid+1,high,t);
        }
        }
    public static void main(String[] args) {
    
    Scanner scan= new Scanner(System.in);
    System.out.println("Insert an integer: ");
    int n= scan.nextInt();
    //3
    BinarySearchTree s= new BinarySearchTree<Integer>();
    for(int i=1; i<=n; i++){
        s.insert(i);
    }

    long startTime= System.nanoTime();
        s.contains(n+1);
    System.out.println("t= "+ (System.nanoTime()-startTime)+" nanoseconds in a skewed BST.");
    
    //6
    System.out.println("Insert an integer: ");
    int o= scan.nextInt();
    BinarySearchTree b= new BinarySearchTree<Integer>();
    seq(1, o, b);
    long startTime2= System.nanoTime();
        b.contains(o+1);
    
    System.out.println("t= "+ (System.nanoTime()-startTime2)+" nanoseconds in a balanced BST.");
    
    
   
}
}
