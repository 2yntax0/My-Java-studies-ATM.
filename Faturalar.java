package ATM_Problemi;

public class Faturalar {

	public class Fatura {
	    private String faturaTipi;
	    private double tutar;
	    private boolean odendiMi;

	    public Fatura(String faturaTipi, double tutar) {
	        this.faturaTipi = faturaTipi;
	        this.tutar = tutar;
	        this.odendiMi = false; 
	    }

	   
	    public String getFaturaTipi() {
	        return faturaTipi;
	    }

	    public double getTutar() {
	        return tutar;
	    }

	    public boolean isOdendiMi() {
	        return odendiMi;
	    }

	   
	    public void ode() {
	        this.odendiMi = true;
	    }

	   
	    public String toString() {
	        return faturaTipi + " Faturası - Tutar: " + tutar + " TL - Durum: " + (odendiMi ? "Ödendi" : "Ödenmedi");
	    }
	}
	
	
	
	
	
	
	
	

}
