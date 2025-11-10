import java.util.Scanner;

public class Armstrong {
    public static int countDigit(int n){
        return (int)Math.log10(n)+1;
    }
    public static int calculateValue(int n,int power){
        int sum=0;
        while(n>0){
            sum+=(Math.pow(n%10,power));
            n/=10;
        }
        return sum;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int power=countDigit(n);
        int ans=calculateValue(n, power);
        System.out.println(power);
        if(ans==n) System.out.println("Number is Armstrong");
        else System.out.println("Number is not a armstrong");
    }
}
