//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in
import java.util.Scanner;

public class Chessproblemc {
    public static String determineColor(String s) {
        // Write your logic here to determine the color based on the string s.
        // Return "Black" or "White" based on the problem statement.
        char []c=s.toCharArray();
        int row =Character.getNumericValue(s.charAt(1));
        if(c[0]=='d' || c[0]=='b' || c[0]== 'f'|| c[0]=='h'){
            if(row%2==0){
                return "Black";}
            else{
                return "White";}
        }else{
            if(row%2!=0){
                return "Black";}
            else{return "White";}}

    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine().trim();
        String result = determineColor(s);
        System.out.println(result);
    }
}