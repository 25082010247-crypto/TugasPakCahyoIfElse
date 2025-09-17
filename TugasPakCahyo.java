import java.util.Scanner;

public class TugasPakCahyo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double hargabarang, jumlahBarang, diskon=0, diskonmember=0, total, totalBaru, totalBaru2;
        String member;

        hargabarang=50000;
        System.out.print("Masukan Jumlah = ");  
        jumlahBarang=sc.nextDouble();
        total=hargabarang*jumlahBarang;
        System.out.println("Total Awal Anda ="+total);

        if (total>100000 && total<=200000) {
            diskon=0.1*total;
            System.out.println("Diskon : "+diskon);
        }
        else if (total>200001 && total<=300000) {
            diskon=0.2*total;
            System.out.println("Diskon : "+diskon);            
        }
        else if (total>300001 && total<=400000) {
            diskon=0.3*total;
            System.out.println("Diskon : "+diskon);            
        }
        
        totalBaru=total-diskon;
        System.out.println("Total Baru Anda = "+totalBaru);

        sc.nextLine();
        System.out.print("Apakah Anda Member? (Iya/Tidak): ");
        member = sc.nextLine();
        
        if (member.equalsIgnoreCase("Iya")) {
            diskonmember=0.05*totalBaru;
            System.out.println("Diskon Tambahan Anda = "+diskonmember);            
        }
        else if (member.equalsIgnoreCase("Tidak")) {
            diskonmember=0;            
        }

        totalBaru2=total-(diskon+diskonmember);
        System.out.println("Total Akhir Anda = "+totalBaru2);

        }
    }
