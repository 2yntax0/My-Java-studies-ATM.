package ATM_Problemi;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public class Hesaplar {

	public class Hesap {
	    private String hesapTuru;
	    private double bakiye;
	    
	    private ArrayList<String> islemGecmisi;

	   
	    public Hesap(String hesapTuru, double baslangicBakiye) {
	        this.hesapTuru = hesapTuru;
	        this.bakiye = baslangicBakiye;
	        this.islemGecmisi = new ArrayList<>();
	        islemEkle("Hesap oluşturuldu. Başlangıç Bakiye: " + baslangicBakiye);}

	   
	    public void paraYatir(double tutar) {
	        if (tutar > 0) {
	            this.bakiye += tutar;
	            System.out.println(tutar + " TL yatırıldı. Yeni bakiye: " + this.bakiye);
	            islemEkle(tutar + " TL yatırıldı.");} 
	        else { System.out.println("Geçersiz tutar.");}  }

	  
	    public boolean paraCek(double tutar) {
	        if (tutar > 0 && tutar <= this.bakiye) {
	            this.bakiye -= tutar;
	            System.out.println(tutar + " TL çekildi. Kalan bakiye: " + this.bakiye);
	            islemEkle(tutar + " TL çekildi.");
	            return true; 
	        } else if (tutar > this.bakiye) {
	            System.out.println("Yetersiz bakiye. Mevcut bakiye: " + this.bakiye);
	            return false; }
	            System.out.println("Geçersiz tutar.");
	            return false; }

	   
	    private void islemEkle(String mesaj) {
	        LocalDateTime simdi = LocalDateTime.now();
	        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
	        String formatliTarih = simdi.format(format);
	        this.islemGecmisi.add(formatliTarih + " - " + mesaj);}

	    
	    public void islemGecmisiniGoster() {
	        System.out.println("\n--- " + this.hesapTuru + " Hesap İşlem Geçmişi ---");
	        if (islemGecmisi.isEmpty()) {
	            System.out.println("Görüntülenecek işlem bulunmamaktadır.");} 
	        else {
	            for (int i = islemGecmisi.size() - 1; i >= 0; i--) {
	                System.out.println(islemGecmisi.get(i));       }         }
	        System.out.println("--------------------------------------");}

	    public double getBakiye() { return bakiye;}

	    public String getHesapTuru() {return hesapTuru;}

}}
