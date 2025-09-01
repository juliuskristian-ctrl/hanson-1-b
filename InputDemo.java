import java.util.Scanner;

public class InputDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Masukkan nama anda: ");
        String nama = scanner.nextLine();

        System.out.println("Masukkan umur anda: ");
        int umur = scanner.nextInt();
        System.out.println("Hello " + nama + ", umur anda: " + umur + "tahun.");

    }
}
