/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tugaspraktikum1;

/*
 *  Nama  : An'Amatus Syafira Aulia Azahra
 *  NPM   : 2510631170013
 *  Kelas : 2A Informatika 
 *  MatKul: PBO pertemuan ke-1
 */
public class Nilai {
  String NIM;
  String Nama;
  double NilaiAbsen;
  double NilaiTugas;
  double NilaiUTS;
  double NilaiUAS;
  double NilaiAkhir;
  
  void Nilai (){
      
  }
  void CetakNilai (){
      NilaiAkhir = (NilaiAbsen *0.10) + (NilaiTugas *0.10) + (NilaiUTS * 0.30) + (NilaiUAS *0.40);
      
      System.out.println("NIM                 : "+ NIM);
      System.out.println("Nama                : "+ Nama);
      System.out.println("Nilai Absen [10%}   : "+ NilaiAbsen);
      System.out.println("Nilai Tugas [20%}   : "+ NilaiTugas);
      System.out.println("Nilai UTS   [30%}   : "+ NilaiUTS);
      System.out.println("Nilai UAS   [40%}   : "+ NilaiUAS);
      
      System.out.println("Nilai Akhir         : "+ NilaiAkhir);
  }
}