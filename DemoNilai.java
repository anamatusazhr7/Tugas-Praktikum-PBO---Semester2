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
public class DemoNilai {
    public static void main(String [] args){
        
    Nilai nilai = new Nilai();
    
    nilai.NIM = "2510631170013";
    nilai.Nama = "An'Amatus Syafira Aulia Azahra";
    nilai.NilaiAbsen = 90;
    nilai.NilaiTugas = 89;
    nilai.NilaiUTS = 97;
    nilai.NilaiUAS = 98;
    
    nilai.CetakNilai();
    }
}
