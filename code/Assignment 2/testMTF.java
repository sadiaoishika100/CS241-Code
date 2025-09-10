import java.util.*;

public class testMTF {
    public static void main(String[] args) {

    Scanner scan= new Scanner(System.in); //scan created to allow user inputs
    MoveToFront<Integer> a= new MoveToFront<>(); //new MoveToFront
    
    //tests if it's empty before putting items
    if(a.isEmpty()==true){
        System.out.println("It is empty.");   
    }
    else{
        System.out.println("Something is in it.");    
    }

    //this asks for the user to enter integers and stops when a non-integer is added
    System.out.println("Enter an integer you want to push, put a non-integer to stop: ");
    while(scan.hasNextInt()){
    int n= scan.nextInt(); //user integer gets saved
    a.push(n); //the integer the user typed will be pushed in the MoveToFront
    }
    
    System.out.println(a.toString()); //checks if the integers are pushed correctly

    scan.next(); //stops the push method and allows the remove method to run

    System.out.println("Enter an integer you want to pop, put a non-integer to stop: ");
    while(scan.hasNextInt()){
    int r= scan.nextInt(); //user integer gets saved
    a.pop(r); //the integer the user typed gets removed in MoveToFront
    }
    System.out.println(a.toString()); //checks if the user typed is removed in the MoveToFront

    scan.next(); //stops the remove method and allows the contains method to run

    System.out.println("Enter an integer you want to check in your MoveToFront, put a non-integer to stop: ");
    while(scan.hasNextInt()){
    int s= scan.nextInt(); //user integer gets saved
    if(a.contains(s)==true){
    System.out.println(s+" is in MoveToFront!"); //if user integer is in the MoveToFront then this confirms that it is in the MoveToFront
    }
    else{
    System.out.println(s+" is not in MoveToFront!");  //this gets printed if user integer is not in MoveToFront
        }
    }
    
    //checks if it's not empty after the methods are completed 
    if(a.isEmpty()==true){
        System.out.println("It is empty.");   
    }
    else{
        System.out.println("Something is in it.");    
    }

    scan.close(); //closes program
    }
}
