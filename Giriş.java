package ATM_Problemi;
import java.util.ArrayList;
import java.util.List;
import ATM_Problemi.Kullanıcılar.Kullanici;
public class Giriş {

	public class Banka {
	    
	    private List<Kullanici> kullanicilar;

	    public Banka() {
	        this.kullanicilar = new ArrayList<>();
	        
	        Kullanici k1 = new Kullanici("Ali Veli", "12345", "1234" );
	        Kullanici k2 = new Kullanici("Ayşe Yılmaz", "54321", "4321");
	        
	        
	        kullanicilar.add(k1);
	        kullanicilar.add(k2);
	    }

	   
	    public Kullanici kullaniciDogrula(String musteriNo, String pin) {
	        for (Kullanici kullanici : kullanicilar) {
	            if (kullanici.getMusteriNo().equals(musteriNo)) {
	            	if (kullanici.pinDogrula(pin)) {return kullanici; } 
	                else { return null;  }  
	            	                         }}
	        
	      return null;}
	   
	}}
