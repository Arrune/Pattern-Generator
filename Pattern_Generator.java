//Name: Arrune Nimalan
//Date: 10/30/2025
//Description:  This program contains methods that generate unique and different patterns using while loops or for loops.
public class Pattern_Generator{
    //precondition: This method is called with positive number for rows.
    //postcondition: Will print a pattern of stars where in each row, 2 more stars are added to the previous row
    public static void stars(int rows){
        String starSymbol = "*";
        int i = 0;
        while(i < rows){
            System.out.println(starSymbol);
            i++;
            starSymbol+= "**";
        }
    }

    //precondition: This method is called with a positive number for rows.
    //postcondition: Will print a triangle pattern where in each row, the previous number is increased by 1 and it printed that many times
    public static void triangle(int rows){
        int currentRow = 1;
        while (currentRow <= rows){
            int repeatNumber = 1;
            while (repeatNumber <= currentRow){
                System.out.print(currentRow);
                repeatNumber++;
            }
            System.out.println();
            currentRow++;
        }
    }

    //precondition: This method is called with a positive odd number for star
    //postcondition: Will print a pattern of odd numbers starting from the number given (start) and is printed that many times in it's row, then decreases by 2 until it reaches 1
    public static void odds(int start){
        for (int i = start; i >= 1; i-=2){
            for (int count = 1; count <= i; count++){
                System.out.print(i);
            }
            System.out.println();
        }
    }

    //precondition: This method will be called with a positive number for maxE
    //postcondition: Will print a pattern of letters of E's and O's. If the number is even, 
    //it starts with O's and vice versa for odd numbers. The number of letters printed in each row corresponds to the row number. 
    //Once it reaches the number given (maxE), it starts to decrease back by 1
    public static void eo(int maxE){
        boolean startsWithE = !(maxE % 2 == 0);
        String letter;
        for (int i = 1; i <= maxE; i++){
            if (startsWithE){
                if (i % 2 == 1){
                    letter = "E";
                }
                else {
                    letter = "O";
                }
            }
            else {
                if (i % 2 == 1){
                    letter = "O";
                }
                else {
                    letter = "E";
                }
            }
            for (int count = 1; count <= i; count ++){
            System.out.print(letter);
            }
            System.out.println();
        }
        for (int i = maxE -1; i>= 1; i--){
            if (startsWithE){
                if (i % 2 == 0){
                    letter = "O";
                }
                else {
                    letter = "E";
                }
            }
            else {
                if (i % 2 == 0){
                    letter = "E";
                }
                else {
                    letter = "O";
                }
            }
            for (int count = 1; count <= i; count++){
                System.out.print(letter);
            }
            System.out.println();
        }
    }

    //precondition: This method is called with a positive number for rows.
    //postcondition: Will print a pyramid pattern where in each row, the row number is printed multiple times with spaces. 
    //Each row has 2 less numbers and 1 more spaces than the previous row
    public static void pyramid(int rows){
        for (int i = 1; i <= rows; i++ ){
            for (int spaces = 1; spaces < i; spaces++){
                System.out.print(" ");
            }
            int printedNumbers = (rows - i)*2 + 1;
            for (int count = 1; count <= printedNumbers; count++){
                System.out.print(i);
            }
            System.out.println();
        }
    }

    public static void main (String[] args){
        Pattern_Generator.stars(7);
        System.out.println();
        Pattern_Generator.triangle(9);
        System.out.println();
        Pattern_Generator.odds(9);
        System.out.println();
        Pattern_Generator.eo(5);
        System.out.println();
        Pattern_Generator.pyramid(5);
    }
}
