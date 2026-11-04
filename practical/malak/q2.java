package malak;

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author STUDENT
 */


    import java.util.Scanner;

class Location {

    private double maxValue;
    private int column;

    
    public double getMaxValue() {
        return maxValue;
    }

    public int getColumn() {
        return column;
    }

   
    public void locateLargest(double[] values) {

        maxValue = values[0];
        column = 0;

        for (int i = 1; i < values.length; i++) {
            if (values[i] > maxValue) {
                maxValue = values[i];
                column = i;
            }
        }
    }
}

public class q2 {

    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter the number of elements: ");
            int size = input.nextInt();
            
            double[] numbers = new double[size];
            
            System.out.println("Enter the array elements:");
            
            for (int i = 0; i < size; i++) {
                numbers[i] = input.nextDouble();
            }
            
            Location location = new Location();
            
            location.locateLargest(numbers);
            
            System.out.println("The largest value is: "
                    + location.getMaxValue());
            
            System.out.println("The location (index) is: "
                    + location.getColumn());
        }
    }
}
    


