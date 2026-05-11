import java.util.Arrays;
import java.util.Scanner;
public class TaskTwo{
 public static int[] arrayStore(int numbers){

Scanner inputCollector = new Scanner(System.in);
int[] arr = new int[10];
for (int count = arr.length-1; count >= 0; count--){
System.out.print("Enter number: ");
  arr[count] = inputCollector.nextInt();
}
for(int count = arr.length-1; count >= 0; count--){
}
//  int number = inputCollector.nextInt();    
    return arr;

}

  public static void main(String[] args){
System.out.println(Arrays.toString(arrayStore(1)));


}

}
