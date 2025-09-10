import java.util.*;

public class testSet {
    public static void main(String[] args) {

    Scanner scan= new Scanner(System.in); //scan created to allow user inputs
    MySet<Integer> a= new MySet<>(); //MySet class created to be tested, element is integer

    //this asks for the user to enter integers and stops when a non-integer is added
    System.out.println("Enter an integer you want to add, put a non-integer to stop: ");
    while(scan.hasNextInt()){
    int n= scan.nextInt(); //user integer gets saved
    a.add(n); //the integer the user typed will be added in the set
    }
    System.out.println(a.toString()); //checks if the integers are added

    scan.next(); //stops the add method and allows the remove method to run

    //this asks for the user to enter integers and stops when a non-integer is added
    System.out.println("Enter an integer you want to remove, put a non-integer to stop: ");
    while(scan.hasNextInt()){
    int r= scan.nextInt(); //user integer gets saved
    a.remove(r); //the integer the user typed gets removed in set
    }
    System.out.println(a.toString()); //checks if the user typed is removed in the set

    scan.next(); //stops the remove method and allows the membership method to run

    //this asks for the user to enter integers and stops when a non-integer is added
    System.out.println("Enter an integer you want to check in your set, put a non-integer to stop: ");
    while(scan.hasNextInt()){
    int s= scan.nextInt(); //user integer gets saved
    if(a.membership(s)==true){
    System.out.println(s+" is in the set!"); //if user integer is in the set then this confirms that it is in the set
    }
    else{
    System.out.println(s+" is not in the set!");  //this gets printed if user integer is not in set
        }
    }
    
    scan.close(); //closes program
    }
    
}
