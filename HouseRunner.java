/*  Name: ISA
    Assignment: House Project Midterm
    Date:
 */

public class HouseRunner
{
    public static void main(String[] args)
    {
        
        //create 3 house objects (one with default values)
        House firstListing = new House();
        House secondListing = new House("1324 East Peony St, Knoxville TN, 37298", true, 2, 875);
        House thirdListing = new House("8456 North Salt Sea Rd, Dallas TX, 75312", true, 5, 1230);
        House fourthListing = firstListing;
        
        //compare two houses to each other and print the result
        System.out.println(thirdListing.equals(secondListing));
        System.out.println(firstListing.equals(fourthListing));
        
        //print one of the houses' instance variables
        System.out.println(secondListing.getAddress());
        
        //change an instance variable for one of the houses
        thirdListing.setSaleStatus(false);
        System.out.println(thirdListing.getSaleStatus());
        
        //print one of the houses' descriptions
        System.out.println(secondListing);
        System.out.println(firstListing);

        //print showing times
        System.out.println(House.printShowingSchedule(11,14,5));
    }
}

/* Question 1: Methods and Control Structures—
* You’ll be asked to write program code to create objects
* of a class and call methods, and satisfy method specifications
* using expressions, conditional statements, and iterative statements.
*/

/* Question 2: Class Design— 
* You’ll be asked to write program code to define
* a new type by creating a class and satisfy method
* specifications using expressions, conditional statements,
* and iterative statements. 
*/
