
/*************************************************************************
 *
 *  Pace University
 *  Spring 2024
 *  Data Structures and Algorithms
 *
 *  Course: CS 241
 *  Team authors: Sadia Oishika 
 *  External Collaborators: Justin
 *  References: none
 *
 *  Assignment: Assignment 1
 *  Problem: The main problem is to create your own set class without using any set constructors or methods
 *  Description: This assignement is to create your own set class using arraylists and test them with your test class
 *
 *  Input: an element you wanted to be added, removed, or check if its there except for toString
 *  Output: the element added, removed, or conformation except for toString
 *
 *  Visible data fields: none
 *  
 *
 *  Visible methods:
 *  add, remove, membership, toString
 *  
 *
 *   Remarks
 *   -------
 *
 *   PUT ALL NON-CODING ANSWERS HERE
 *    3)     ArrayList | LinkedList
 *             O(N)    | O(N)
 *  add ____________________________
 *              O(N)   |  O(N)
 *  remove __________________________
 *                O(N) | O(N) 
 *  membership _______________________
 *              O(N)   | O(N)
 *  toString _________________________
 * 
 *  4) For toString on ArrayList & LinkedList it's O(N) since it has to traverse through every part of the list
 * to turn it into a string and put them together to get the completedd string.
 * For membership it's O(N) for both since they both would use the contains method which
 *     is O(N). This explanation also applies for the add and remove method for both of them. This also
 *     applies for add and remove which uses the add and remove built in method which is O(N).
 * 
 *
 *************************************************************************/

import java.util.*;

//import javax.lang.model.element.Element;

public class MySet<T> {
    // data fields
    private ArrayList<T> myList;

    // constructors
    MySet() {
        // CODE HERE
        myList = new ArrayList<>(); // uses the private arraylist and it equals to new arraylist

    }

    // other methods
    public void add(T item) {
        // CODE HERE
        if (!myList.contains(item)) { // this checks if the item is already in the set or not
            myList.add(item); // adds in item if not in set, ignores if it's in
        }
    }

    public void remove(T item) {
        // CODE HERE
        if (myList.contains(item)) { // this checks if the item is already in the set or not
            myList.remove(item); // removes item if in set, ignores if not in set
        }
    }

    public Boolean membership(T item) {
        // CODE HERE
        if (myList.contains(item)) { // checks if item is in set
            return true; // returns true if in set
        } else {
            return false; // returns false if not in set
        }
    }
}