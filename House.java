public class House
{
    //create 4 instance variables (one String, one boolean, two integers)
    private String address = "";
    private boolean forSale = false;
    private int bedrooms = 0;
    private int sqFootage = 0;
   
    //create a default constructor
    public House()
    {
        address = "1210 West Lowen St, Wilmington CA, 90744";
        forSale = false;
        bedrooms = 3;
        sqFootage = 934;
    }
    //create a constructor
    public House(String userAddress, boolean userForSale, int userBedrooms, int userSqFootage)
    {
        address = userAddress;
        forSale = userForSale;
        bedrooms = userBedrooms;
        sqFootage = userSqFootage;
    }
    //create 4 accessors/"Getters"
    public String getAddress()
    {
        return address;
    }
    public boolean getSaleStatus()
    {
        return forSale;
    }
    public int getNumBedrooms()
    {
        return bedrooms;
    }
    public int getSqFootage()
    {
        return sqFootage;
    }
    //create 4 mutators/"Setters"
    public void setAddress(String newAddress)
    { // allows the user to change the address
        address = newAddress;
    }
    public void setSaleStatus(boolean newForSale)
    { // allows the user to change the sale status
        forSale = newForSale;
    }
    public void setNumBedrooms(int newBedrooms)
    { // allows the user to change the bedrooms
        bedrooms = newBedrooms;
    }
    public void setSqFootage(int newSqFootage)
    { // allows the user to change the square footage information
        sqFootage = newSqFootage;
    }
    //create a toString method
    public String toString()
    { // sets all the values to a string for when printed, not including address as it's already a string
        String description1 = "The address is " + address + ". The house is " + sqFootage + " sq. ft. and has " + bedrooms + " bedrooms. This house is for sale.";
        String description2 = "The address is " + address + ". The house is " + sqFootage + " sq. ft. and has " + bedrooms + " bedrooms. This house is not for sale.";
        if (forSale == false)
        {
            return description2;
        }
        else
        {
            return description1;
        }
    }
    //create a .equals method
    public static boolean houseEquals(House one, House two)
    {
        if(one.toString().equals(two.toString()) || one.toString() == two.toString())
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    // showing schedule method
    public static int printShowingSchedule(int startHour, int endHour, int showingMinutes)
    { // user may have to input times in a 24-hour clock schedule. For example, 14:00 instead of 2:00 pm
        int startMinute = startHour * 60; //converts to minutes
        int endMinute = endHour * 60;
        
        int totalTime = endMinute - startMinute - showingMinutes;
        int totalShowings = 0;

        int j = 0;
        int hour = startHour;
        System.out.println(startHour + ":00");
        
        for(int i = 0; i < totalTime; i+=showingMinutes) // print showing times
        {
            j += showingMinutes;
            if (j % 60 == 0 && j != 0)
            {
                j = 0;
                hour++;
            }
            if (j < 10)
            {
                System.out.println(hour + ":0" + j);
            }
            else
            {
                System.out.println(hour + ":" + j);
            }
        }   
        
        while (totalTime > 0) // calculate total showings 
        {
            totalShowings++;
            totalTime -= showingMinutes;
        }
        return totalShowings;
    }

    /*create a method that prints the showing schedule
    * by asking the user for a showing start time, showing
    * end time, and how long each showing will last. Return the
    * number of possible showings during that time frame.
    */
}
