import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

Scanner sc = new Scanner(System.in);

        System.out.println("----------q1---------");

        System.out.println("enter First number");
        int n1 = sc.nextInt();
        System.out.println("enter second number");
        int n2 = sc.nextInt();
        System.out.println("enter third number");
        int n3 = sc.nextInt();
        sc.nextLine();
        if(n1==n2&&n2==n3){
            System.out.println("Numbers are equals");
        }else {
            System.out.println("The  large number is "+ Math.max(n1,Math.max(n1,n3)));
        }

        System.out.println("----------q2---------");
        System.out.println("enter string ");
String str = sc.nextLine();
        System.out.println("enter the index to get the character Starting with 0");
int index= sc.nextInt();
        System.out.println("the character is : "+ str.charAt(index));

        System.out.println("----------q3---------");

int sum = 0;
while (true){
    System.out.println("enter numbers to print the sum of these numbers (enter 0 to exite)");
    int numberUser = sc.nextInt();
    if(numberUser==0){
        break;
    }else {
        sum +=numberUser;
    }

}
        System.out.println("The sum of these numbers is "+ sum);

        System.out.println("----------q4---------");

//      [10, -21 , 30, 31, -25]
int[] arrayNumber={10, -21 , 30, 31, -25};
for( int n:arrayNumber) {
    if (n > 0) {
        System.out.println(n + " is a positive number");
    } else if (n < 0) {
        System.out.println(n + " is a Negative number");
    } else {
        System.out.println(n + " is a Zero");
    }
}
        System.out.println("----------q5---------");
//[“Tuwaiq”, “Bootcamp” , “Student”,”JAVA”]
String[] origanlArray ={"Tuwaiq", "Bootcamp" , "Student","JAVA"};
//        ArrayList <String> word = new ArrayList<>();
//        word.add("Tuwaiq");
//        word.add("Bootcamp");
//        word.add("Student");
//        word.add("JAVA");


        ArrayList <String> shortWord = new ArrayList<>(); // the shortest word will be in this array
        int shortWordLength =origanlArray[0].length(); //assume the first word in the array is the shortest word


        // to find the short length of word
for(String w :origanlArray){
    if(w.length()<shortWordLength){
        shortWordLength=w.length();
    }
}

//here i compare the short length withe all if its equle then add it to the shortWord Array
    for(String wo:origanlArray){
        if (wo.length()==shortWordLength){
            shortWord.add(wo);
        }
    }
    System.out.print(shortWord); //print the shortest word









    }//end main
}











