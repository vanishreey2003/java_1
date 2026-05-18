package numbers;

public class sum_of_numbers {
    public static void main(String[] args) {
    int sum=0;
    int i=1;
    do{
        sum += i;
        i++;
    }while(i<=100);
    {
        System.out.println("the sum of no from 1 to 100 is "+sum);
        }
    }
}