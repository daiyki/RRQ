import java.util.Scanner;
public class Main {

    public void UserInput(){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter Number of Process: ");
        int process = scanner.nextInt();
        int y = 2; 
        
        int[][] table = new int[process][y];

        System.out.println("Enter AT and BT: ");
        for (int a = 0; a < process; a++){
            for(int b = 0; b < y; b++){
                table[a][b] = scanner.nextInt();
            }
        }
        System.out.print("Enter Quantum Slash");
        int qSlash = scanner.nextInt();

        System.out.println("Process Table:");
        for(int a = 0; a < process; a++){
            for(int b = 0; b < y; b++){
                System.out.print(table[a][b] + " ");
            }
           System.out.println();
        }
        scanner.close();
    }
    public static void main(String[] args){
        Main UserInput = new Main();
        UserInput.UserInput();
    }
}
