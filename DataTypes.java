import java.util.Scanner;

public class DataTypes {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in); 
        System.err.print("Masukan Banyak T: ");  
        int T = input.nextInt(); //input banyak T 

        for (int i = 1; i <= T; i++) { //loop sebanyak jumlah T
             
            try{ //menentukan angka yang diinput masuk ke tipe data yang mana dan try-catch ini untuk mencegah crash
                long angka = input.nextLong(); 
                System.out.println(angka + " can be fitted in : ");

                if (angka >= -128 && angka <= 127)
                    System.out.println("* byte");
    
                 if (angka>= -32_768 && angka <= 32_767)
                    System.out.println("* short");
    
                 if (angka >= -2_147_483_648 && angka <= 2_147_483_647)
                    System.out.println("* int");
    
                 if (angka >= -9_223_372_036_854_775_808L && angka <= 9_223_372_036_854_775_807L)
                    System.out.println("* long");
    
            }catch(Exception e){
                System.out.println(input.next()+" can't be fitted anywhere.");
                input.nextLine();
            } 

        } 
            
        input.close();
    }
}
