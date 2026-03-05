import java.util.*;
public class AverageOfNumbers{
    public float Average(){
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many numbers you want to take");
        int num = sc.nextInt();
        int nums;
        for(int i = 1; i<=num; i++){
            System.out.println("enter "+ i + " number");
            nums = sc.nextInt();
        }
    }

}