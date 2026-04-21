public class HitungNilai extends Mahasiswa {  // class turunan dari superclass mahasiswa
    // atribut
    String grade;
    String status;

    // setter
    public HitungNilai(String nim, String nama, int nilai) {
        super(nim, nama, nilai);// mengambil dari superclass
        
        // program hitung nilai dengan ketentuan pada soal menggunakan logika if-else
        if (nilai >= 80 && nilai <= 100) {
            grade = "A";
            status = "Lulus";
        } 
        else if (nilai >= 70) {
            grade = "B";
            status = "Lulus";
        } 
        else if (nilai >= 60) {
            grade = "C";
            status = "Lulus";
        } 
        else if (nilai >= 50) {
            grade = "D";
            status = "Tidak Lulus";
        }
        else {
            grade = "E";
            status = "Tidak Lulus";
        }
    }

    public void printData() {
        System.out.println("NIM : " + nim);
        System.out.println("Nama: " + nama);
        System.out.println("Nilai : " + nilai);
        System.out.println("Grade: " + grade);
        System.out.println("==========================================");
    }
}