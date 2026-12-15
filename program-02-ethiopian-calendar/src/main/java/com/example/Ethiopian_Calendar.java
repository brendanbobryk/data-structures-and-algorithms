/*
CS-146 Sec 05
Program 2: Ethiopian Calendar
Brendan Bobryk
*/
package com.example;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Ethiopian_Calendar 
{
    // Constant variables
    static final int NUM_MONTHS = 13;
    static final boolean IS_LEAP_YEAR = true;
    static final String LEAP_YEAR_HEADER = "\nTHE NUMBERS BELOW ARE FOR A LEAP YEAR";
    static final String NONLEAP_YEAR_HEADER = "\nTHE NUMBERS BELOW ARE FOR A NON-LEAP YEAR";

    public static void printResults(int numberOfDays, int ethiopianYear)
    {
        System.out.println("The corresponding year in Ethiopia is " + ethiopianYear);

        // Heading to show whether it is a leap year or not
        if (IS_LEAP_YEAR)
        {
            System.out.println( LEAP_YEAR_HEADER );
        } else
        {
            System.out.println( NONLEAP_YEAR_HEADER );
        }

        // Prints remaining results
        System.out.printf( "%-40s %d%n", "The number of days in a year:", numberOfDays );
        System.out.printf( "%-40s %d%n", "The number of months in a year:", NUM_MONTHS);
        System.out.printf( "%-40s %.2f%n", "The average number of days per month:", ((float) numberOfDays / NUM_MONTHS) );
    }

    public static int getYear(Scanner input)
    {
        int year = 0;

        // Retrieves a california year from the user, including error handling
        while (year == 0)
        {
            try
            {
                System.out.print( "Enter a year in California: " );
                year = input.nextInt();

                if (year < 1)
                {
                    System.out.println( "Please enter a valid year." );
                    year = 0;
                }
            } catch (InputMismatchException e) 
            {
                System.out.println( "Please enter a valid year." );
                input.next();
            }
        }

        return year;
    }

    public static boolean getDate(Scanner input)
    {
        boolean beforeDate = false;
        boolean validInput = false;

        // Retrieves if the date is before September 11/12 from user, including error handling
        while (!validInput)
        {
            if (IS_LEAP_YEAR)
            {
                System.out.print( "Is the date before September 12? (true/false): " );
            } else
            {
                System.out.print( "Is the date before September 11? (true/false): " );
            }

            try
            {
                beforeDate = input.nextBoolean();
                validInput = true;
            } catch (InputMismatchException e) 
            {
                System.out.println( "Please enter either true or false." );
                input.next();
            }
        }

        return beforeDate;
    }
    public static void main( String[] args )
    {
        Scanner input = new Scanner(System.in);
        int numberOfDays = 0;
        int californiaYear = getYear(input);
        boolean date = getDate(input);
        int ethiopianYear = 0;

        // Calculates Ethiopean year
        if (date){
            ethiopianYear = californiaYear - 8;
        } else
        {
            ethiopianYear = californiaYear - 7;
        }

        // Ensures a nonnegative Ethiopean year
        if (ethiopianYear < 0)
        {
            ethiopianYear = 0;
        }

        // Calculation for number of days in the year depending on whether or not it is a leap year
        if (IS_LEAP_YEAR)
        {
            numberOfDays = (((NUM_MONTHS - 1) * 30) + 6);
        } else
        {
            numberOfDays = (((NUM_MONTHS - 1) * 30) + 5);
        }

        printResults(numberOfDays, ethiopianYear);

        input.close();
    }
}
