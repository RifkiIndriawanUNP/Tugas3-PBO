import java.util.Scanner; // scanner untuk input data

//programutama
public class demoDataMhs {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);  // buat variablr input

        System.out.print("Masukkan jumlah data: "); // muncul sebagai keterangan inputan
        int jml = input.nextInt(); // input patokan jumlah mahasiswa yang akan diisi
        input.nextLine(); 

        // membuat array untuk menampung objek mahasiswa yang banyak
        HitungNilai[] daftar = new HitungNilai[jml];

        // proses inputan dengan looping, batasnya sesuai dengan jml
        for (int i = 0; i < jml; i++) {
            System.out.println("\nInput data ke-" + (i+1)); // +1 karena list mulai dari 0
            System.out.print("NIM   : "); String nim = input.nextLine();
            System.out.print("Nama  : "); String nama = input.nextLine();
            int nilai;
            // membuat loop semisal inputan nilai tidak sesuai (diluar 0-100)
            while(true){
                System.out.println("Nilai   :"); nilai = input.nextInt();
                input.nextLine();
                
                if (nilai >= 0 && nilai <= 100){
                    break; // keluar loop jika inputan sesuai
                }
                else{
                    System.out.println("Input nilai anda salah!!!");
                }

            }

            daftar[i] = new HitungNilai(nim, nama, nilai);
        }

        // output
        System.out.println("\n== List data nilai mahasiswa ==");
        for (int i = 0; i < jml; i++) {
            daftar[i].printData();
        }

        // atribut untuk keperluan output
        int jmlLulus = 0;
        int jmlTidakLulus = 0;
        int jmlA = 0; 
        int jmlB = 0;
        int jmlC = 0;
        int jmlD = 0;
        int jmlE = 0;
        String siapaLulus = "";
        String siapaTidakLulus = "";
        String siapaA = "";
        String siapaB = "";
        String siapaC = "";
        String siapaD = "";
        String siapaE = "";

        double totalNilai = 0; // tampungan menghitung rata-rata

        // loop untuk nilai
        for (int i = 0; i < jml; i++) {
            totalNilai += daftar[i].nilai;

            // Cek lulus/tidak dengan membandingkan status dan masukkan variable
            if (daftar[i].status.equals("Lulus")) {
                jmlLulus++;
                siapaLulus += daftar[i].nama + ", "; // masukkan nama
            } 
            else {
                jmlTidakLulus++;
                siapaTidakLulus += daftar[i].nama + ", ";
            }

            // Hitung per Grade dan masukkan ke variablr
            if (daftar[i].grade.equals("A")) {
                jmlA++;
                siapaA += daftar[i].nama + ", ";
            } else if (daftar[i].grade.equals("B")) {
                jmlB++;
                siapaB += daftar[i].nama + ", ";
            } else if (daftar[i].grade.equals("D")) {
                jmlD++;
                siapaD += daftar[i].nama + ", ";
            }
        }

        // Cetak akhir
        System.out.println("Jumlah Mahasiswa : " + jml);
        System.out.println("Jumlah Mahasiswa yang Lulus : " + jmlLulus + " yaitu " + siapaLulus);
        System.out.println("Jumlah Mahasiswa yang Tidak Lulus : " + jmlTidakLulus + " yaitu " + siapaTidakLulus);
        System.out.println("Jumlah Mahasiswa dengan Nilai A = " + jmlA + " yaitu " + siapaA);
        System.out.println("Jumlah Mahasiswa dengan Nilai B = " + jmlB + " yaitu " + siapaB);
        System.out.println("Jumlah Mahasiswa dengan Nilai C = " + jmlC + " yaitu " + siapaC);
        System.out.println("Jumlah Mahasiswa dengan Nilai D = " + jmlD + " yaitu " + siapaD);
        System.out.println("Jumlah Mahasiswa dengan Nilai E = " + jmlE + " yaitu " + siapaE);

        // Rata-rata 
        System.out.print("Rata-rata nilai mahasiswa adalah : ");
        // looping untuk melihat nilai mana saja yang dijumlahkan
        for (int i = 0; i < jml; i++) {
            System.out.print(daftar[i].nilai + (i == jml - 1 ? "" : "+"));
        }
        System.out.println(" / " + jml + " = " + (totalNilai / jml));
    }
}