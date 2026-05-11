//(Duplicate Elimination) Use a one-dimensional array to solve the following problem:
//Write an application that inputs ten numbers, each between 10 and 100, both inclusive. Save
//each number that was read in an array that was initialized to a value of -1 for all elements. Assume
//a value of -1 indicates an array element is empty. You are then to process the array, and remove
//duplicate elements from the array containing the numbers you input. Display the contents of the
//array to demonstrate that the duplicate input values were actually removed. [Note: do not display
//the array elements where the value is -1.]
//
//

import java.util.java
 
public class Elimination {
 
public static void main(String [] args ){
  
Scanner input = new Scanner(System.in)
  
   int [] numbers = new int [10]
   
   
for (int index = 0; index <= numbers.length; index++){
    System.out.print("Enter [10] numbers between 10 to 100: ");
    int number = input.nextInt();
    for(int count = 1: count < numbers.length ; count++){
        numbers[index] = number;
    }
}


   System.out.println(numbers[index]);

}
}
