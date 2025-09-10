/*************************************************************************
 *
 *  Pace University
 *  Spring 2024
 *  Data Structures and Algorithms
 *
 *  Course: CS 241
 *  Team members: Sadia Oishoka
 *  Other collaborators: geeksforgeeks
 *  References: Rajat Mishra
 *
 *  Assignment: 5
 *  Problem: the problem is to create a functioning priority queue from sratch using linkedlist
 *  Description: create your own priority queue using linkedlist and compare running time with java API priority queue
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
 *  3)                  10^2 | 10^3   | 10^4    | 10^5   | 10^6
 *  MyPriority Queue   389755|2455356 |13948235 |53775843|977508523 
 *  Priority Queue     498296|2877507 |18677161 |84656698|754740861    
 * 
 * 4) What I expect for the total running time for the MyPriorityQueue is O(N^2+N) cause inserting with sort is 
 * O(N) and since were're doing this n times its n^2. With delete min its O(1) with sort but since we're doing it
 * n times its N thus its N^2 +N with the Big o being N^2 since it is the greater one. With the Java priorityQueue
 * the total running time is O(nlogn+nlogn) because both inserting and deleting the minimum for that is log n
 * and since we're doing it n times its nlogn. nlogn is the greatest in the total for the java priorityQueue
 * thus it's the big O. 
 * 
 * 5) My measurements aren't consistent with my answers on the previous question. I expected the API priorityQueue
 * to be faster than the MyPriorityQueue however the API is slower than the MyPriorityQueue until the 10^6. 
 * This maybe due to the API spending time sorting with the elements in the correct order while MyPriorityQueue
 * got its elements from an array that had already been sorted in order. I think during the 10^6 mark the API 
 * sorted faster because that is the minimum number where it is faster than the MyPriorityQueue. 
 *
 *************************************************************************/

import java.util.* ;
public class queueTest {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        PriorityQueue priorityQue= new PriorityQueue<Integer>();
        MyPriorityQueue myPriorityQue= new  MyPriorityQueue<Integer>();
        Random rand = new Random();
        System.out.println("Enter integer: ");
        int temp= scan.nextInt();
        int[] randomHolder= new int[temp];
        //inserting in temp array to be used for MyPriorityQueue
        for(int i=0; i<temp; i++){
            randomHolder[i]= rand.nextInt(temp);
        }
        ArrayList<Integer> unsorted= new ArrayList<>(); //used for priorityQueue API
        for(int i=0; i<temp; i++){
            unsorted.add(randomHolder[i]);
        }
        //System.out.println(unsorted.toString());
        QuickSort orggan = new QuickSort();
        orggan.sort(randomHolder, 0, temp-1);
        //orggan.printArray(randomHolder);
        String minTemp="";
        long startTime= System.nanoTime();
        for(int i=0; i<randomHolder.length; i++){
            myPriorityQue.insert(randomHolder[i]);
        }
        for(int i=0; i<temp; i++){
            minTemp= myPriorityQue.extractMin();
        }
        System.out.println("t= "+ (System.nanoTime()-startTime)+ " nanoseconds for MyPriorityQueue");
        System.out.println(minTemp+" is the last removed for myPriorityQueue");

         Object temp3= null;
        long startTime2= System.nanoTime();
        for(int i=0; i<randomHolder.length; i++){
            priorityQue.add(unsorted.get(i));
          }
          for(int i=0; i<temp; i++){
            temp3= priorityQue.poll();
        }
          System.out.println("t= "+ (System.nanoTime()-startTime2)+ " nanoseconds for Priority Queue");
          System.out.println(temp3+" is the last removed for Priority Queue");
    }
}
