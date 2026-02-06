import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        double kdvOrani = 0.0;
        double toplamKdv = 0.0;
        double kdv = 0.0;
        double para = 0.0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Girdiğiniz para 1000'den büyükse %8 küçükse %18 KDV Uygulanır.");
        System.out.print("Para Giriniz: ");
        para = scanner.nextDouble();
        System.out.println("KDV'siz fiyat: "+para);
        if  (para > 1000){
            kdvOrani = 0.08;
            kdv = para * kdvOrani;
            toplamKdv = para + kdv;
        }else if (para <= 1000) {
            kdvOrani = 0.18;
            kdv = para * kdvOrani;
            toplamKdv = para + kdv;
        } else {
        System.out.println("Geçerli para giriniz.");
        return;
        }
        System.out.println("Uygulanan KDV farkı: "+kdv);
        System.out.println("KDV'li fiyat: "+toplamKdv);

    }
}