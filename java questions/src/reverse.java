import java.util.Scanner;

public class  reverse {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        //reverse a digit leetcode question
        int x=sc.nextInt();
        long rev=0;
        long rem;
        int temp=Math.abs(x);
        while(temp>0){
            rem=temp%10;
            rev=rev*10+rem;
            temp/=10;
        }if(rev> Integer.MAX_VALUE || rev<Integer.MIN_VALUE){
            System.out.println(0);
        }else if(x>0){
            System.out.println((int)rev);}
        else{
            System.out.println((int)-rev);}
    }
    }

