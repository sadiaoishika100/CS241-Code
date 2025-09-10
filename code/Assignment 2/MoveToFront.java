
/*************************************************************************
 *
 *  Pace University
 *  Spring 2024
 *  Data Structures and Algorithms
 *
 *  Course: CS 241
 *  Team authors: PUT THE NAMES OF ALL YOUR TEAM MEMBERS HERE
 *  External Collaborators: PUT THE NAME OF ANY COLLABORATORS OUTSIDE YOUR TEAM HERE, IF NONE, PUT NONE
 *  References: PUT THE LINKS TO YOUR SOURCES HERE
 *
 *  Assignment: PUT THE ASSIGNMENT NUMBER HERE
 *  Problem: PUT THE MAIN PROBLEM NAME HERE
 *  Description: PUT A BRIEF DESCRIPTION HERE
 *
 *  Input:
 *  Output:
 *
 *  Visible data fields:
 *  COPY DECLARATION OF VISIBLE DATA FIELDS HERE
 *
 *  Visible methods:
 *  COPY SIGNATURE OF VISIBLE METHODS HERE
 *
 *
 *   Remarks
 *   -------
 *
 *   PUT ALL NON-CODING ANSWERS HERE
 *  3)      LinkedList   |  ArrayList
 *       ________________|________________
 *  push     O(N)        | O(N)
 *       ________________|________________
 *  pop    O(1)          |  O(1)
 *       ________________|________________
 *             O(N)      |  O(N)
 *  contains ____________|________________
 *                       |
 *  isEmpty    O(1)      |  O(1)
 *          _____________|________________
 *  toString             |
 *              O(N)     |   O(N)
 * 
 * 4)For push the runtime is O(N) for both LinkedList & ArrayList because with LinkedList the push is 
 *   O(1) since its constant to put the item in the front but it has to traverse to remove repeats which
 *   is O(N), in total its O(N). With ArrayList you can make the push constant by doing the add method 
 *   with 0 as the index and the item but it still has to traverse through to remove repeats making it O(N).
 *   For LinkedList and ArrayList pop is O(1) because it only removes the front element which is constant. 
 *   For contains both LinkedList & ArrayList is O(N) because they have to traverse to see if the item is in the list. 
 *   For isEmpty both LinkedList & ArrayList is O(1) because they only need to see if the front is empty or not which
 *   is constant.  
 *************************************************************************/

import java.util.*;

public class MoveToFront<T> {
    // data fields
    private LinkedList<T> myList;
    
    // constructors
    MoveToFront() {
        // CODE HERE
        myList = new LinkedList<T>(); //the linkedlist storing the values in the class
    }
        
    // other methods
    public void push(T item) {
        // CODE HERE
        if (myList.contains(item)) { //uses the contains method to see if there is repeats
             myList.remove(item); //removes the repeats if there is any
         }

        myList.push(item);//this pushes the item in the linked list

    }

    public void pop(T item) {
        // CODE HERE
        if (myList.getFirst() == item) { //uses the getFirst method to get the most recent item
            myList.remove(item); //removess the recent item
        
        }
    }

    public Boolean contains(T item) {
        // CODE HERE
        //uses the contains method to check if item is in the linked list and returns true or false based on result
        if (myList.contains(item) == true) { 
            return true;
        } else {
            return false;
        }
    }

    public Boolean isEmpty() {
        // CODE HERE
        //uses the isEmpty method to check if the linked list is empty and returns true or false based on result
        if (myList.isEmpty() == true) {
            return true;
        } else {
            return false;
        }
    }

    public String toString() {
        // CODE HERE
        return myList.toString(); //uses toString method to create string of all elements
    }
}

