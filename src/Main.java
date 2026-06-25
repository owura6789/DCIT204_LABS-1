import java.util.Scanner;
import java.util.Arrays;


public class Main {


public static void main(String[] args){


Scanner input = new Scanner(System.in);



System.out.print("Enter array size: ");
int size = input.nextInt();


int[] array = new int[size];



for(int i=0;i<size;i++){

System.out.print("Enter element "+(i+1)+": ");

array[i] = input.nextInt();

}



System.out.print("Enter target value: ");

int target = input.nextInt();



int result1 = Algorithm.linearSearch(array,target);



System.out.println("\nLinear Search Result:");

if(result1 != -1){

System.out.println("Target found at index "+result1);

}

else{

System.out.println("Target not found");

}



Arrays.sort(array);



int result2 = Algorithm.binarySearch(array,target);



System.out.println("\nBinary Search Result:");

if(result2 != -1){

System.out.println("Target found at index "+result2);

}

else{

System.out.println("Target not found");

}


}

}