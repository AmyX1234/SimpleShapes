//done by: Amy (for loops), Fiona (switch statements), Nika (error checking)
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.println("Hello! This is a program to crate shapes.\nWhat shape do you want to create? Select its number.\nThe options are:\n1) Rectangle\n2) Triangle\n3) Diamond");
        int shape;
        while (true) {
            try {
                shape = console.nextInt();
                while (shape!=1 && shape!=2 && shape!=3) {
                    console.nextLine();
                    System.out.println("Please, enter the number of a shape");
                    shape = console.nextInt();
                }
                break;
            } catch (InputMismatchException e) {
                console.nextLine();
                System.out.println("Please, enter the number of a shape");
            }
        } //number of the shape error checking
        switch(shape){
            case 1:
                System.out.println("Now, input the height.");
                int heightRec;
                int lengthRec;
                while (true) {
                    try {
                        heightRec = console.nextInt();
                        break;
                    } catch (InputMismatchException e) {
                        console.nextLine();
                        System.out.println("Please, try again. You need to enter an integer.");
                    }
                }
                System.out.println("Now, input the length.");
                while (true) {
                    try {
                        console.hasNextInt();
                        lengthRec = console.nextInt();
                        break;
                    } catch (InputMismatchException e) {
                        console.nextLine();
                        System.out.println("Please, try again. You need to enter an integer.");
                    }
                }
                System.out.print(" ");
                for (int i = 1; i<=lengthRec; i++) {
                    System.out.print("_");
                }
                System.out.println(" ");
                for (int l = 1; l <= (heightRec-1); l++)
                {
                    System.out.print("|");
                    for(int j = 1; j <= lengthRec; j++){
                        System.out.print(" ");
                    }
                    System.out.println("|");
                }
                System.out.print("|");
                for (int i = 1; i<=lengthRec; i++) {
                    System.out.print("_");
                }
                System.out.print("|");
                break;
            case 2:
                System.out.println("Now, input the height of the triangle.");
                int heightTri;
                while (true) {
                    try {
                        heightTri = console.nextInt();
                        break;
                    } catch (InputMismatchException e) {
                        console.nextLine();
                        System.out.println("Please, try again. You need to enter an integer.");
                    }
                }//height error checking
                for (int i = 1; i<heightTri; i++){
                    System.out.print("|");
                    for (int l = 1; l<i; l++){
                        System.out.print(" ");
                    }
                    System.out.println("\\");
                }
                System.out.print("|");
                for (int k = 1; k<heightTri; k++){
                    System.out.print("_");
                }
                System.out.print("\\");
                break;
            case 3:
                int lengthDia;
                System.out.println("Now, input the length of one side.");
                while (true) {
                    try {
                        lengthDia = console.nextInt();
                        break;
                    } catch (InputMismatchException e) {
                        console.nextLine();
                        System.out.println("Please, try again. You need to enter an integer.");
                    }
                }
                int count = 1;
                for (int i = 1; i <= (2*lengthDia)-1; i++) {
                    for (int l = count; l<=lengthDia; l++) {
                        System.out.print(" ");
                    }
                    for (int j = 1; j<=(count*2) - 1; j++) {
                        System.out.print("*");
                    }
                    if (i<lengthDia) {
                        count++;
                    } else {
                        count--;
                    }
                    System.out.println(" ");
                }
                break;
            default: System.out.println("this should never print");
        }//end of switch
        console.close();
    }
}