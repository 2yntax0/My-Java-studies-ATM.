package ATM_Problemi;
import java.util.ArrayList;
import java.util.List;

import ATM_Problemi.Faturalar.Fatura;
import ATM_Problemi.Hesaplar.Hesap;
public class Kullanıcılar {

	
	public class Kullanici {
	    private String adSoyad;
	    private String musteriNo;
	    private String pin;
	    
	   
	    private Hesap vadesizHesap;
	    private Hesap vadeliHesap; 

	   
	    private List<Fatura> faturalar;

	    public Kullanici(String adSoyad, String musteriNo, String pin) {
	        this.adSoyad = adSoyad;
	        this.musteriNo = musteriNo;
	        this.pin = pin;
	        
	      
	        this.vadesizHesap = new Hesap("Vadesiz", 1500.0); 
	        this.vadeliHesap = new Hesap("Vadeli", 5000.0); 
	        
	     
	        this.faturalar = new ArrayList<>();
	        this.faturalar.add(new Fatura("Elektrik", 150.75));
	        this.faturalar.add(new Fatura("Su", 80.50));
	        this.faturalar.add(new Fatura("İnternet", 120.00));
	    }

	   
	    public boolean pinDogrula(String denenenPin) {
	        return this.pin.equals(denenenPin);
	    }

	    
	    public void pinDegistir(String yeniPin) {
	       
	        this.pin = yeniPin;
	        System.out.println("PIN kodunuz başarıyla değiştirildi.");
	    }
	    
	    public String getAdSoyad() {
	        return adSoyad;
	    }

	    public String getMusteriNo() {
	        return musteriNo;
	    }

	    public Hesap getVadesizHesap() {
	        return vadesizHesap;
	    }
	    
	    public Hesap getVadeliHesap() {
	        return vadeliHesap;
	    }

	    public List<Fatura> getFaturalar() {
	        return faturalar;
	    }
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
