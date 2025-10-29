package ATM_Problemi;
import java.util.List;
import java.util.Scanner;

import ATM_Problemi.Faturalar.Fatura;
import ATM_Problemi.Giriş.Banka;
import ATM_Problemi.Hesaplar.Hesap;
import ATM_Problemi.Kullanıcılar.Kullanici;
public class Ana_ATM {
	
	public class ATM {
	    
	    private static Banka banka;
	    private static Scanner scanner;

	    public ATM() {
	        this.scanner = new Scanner(System.in);
	    }

	    
	    public static void main(String[] args) {
	        ATM.baslat();
	    }

	
	    public static void baslat() {
	        System.out.println("       Hoş Geldiniz!       ");
	      
	        while (true) {
	            System.out.print("\nMüşteri Numaranız: ");
	            String musteriNo = scanner.nextLine();
	            System.out.print("PIN Kodunuz: ");
	            String pin = scanner.nextLine();

	           
	            Kullanici aktifKullanici = banka.kullaniciDogrula(musteriNo, pin);

	            if (aktifKullanici != null) {
	                System.out.println("\nGiriş başarılı. Hoş geldiniz, " + aktifKullanici.getAdSoyad());
	                
	                anaMenuGoster(aktifKullanici);
	            } else {
	                System.out.println("Hatalı Müşteri Numarası veya PIN. Lütfen tekrar deneyin.");
	            }
	        }
	    }

	
	    private static void anaMenuGoster(Kullanici kullanici) {
	        String secim;
	        do {
	            System.out.println("\n--- ANA MENÜ ---");
	            System.out.println("1 - Bakiye Sorgulama");
	            System.out.println("2 - Para Çekme");
	            System.out.println("3 - Para Yatırma");
	            System.out.println("4 - Hesaplar Arası Transfer");
	            System.out.println("5 - İşlem Geçmişi");
	            System.out.println("6 - Fatura Ödeme");
	            System.out.println("7 - Şifre Değiştirme");
	            System.out.println("0 - Çıkış Yap (Ana Menüye Dön)");
	            System.out.print("Lütfen yapmak istediğiniz işlemi seçin: ");
	            
	            secim = scanner.nextLine();

	            switch (secim) {
	                case "1":
	                    bakiyeSorgula(kullanici);
	                    break;
	                case "2":
	                    paraCek(kullanici.getVadesizHesap()); 
	                    break;
	                case "3":
	                    paraYatir(kullanici.getVadesizHesap()); 
	                    break;
	                case "4":
	                    hesaplarArasiTransfer(kullanici);
	                    break;
	                case "5":
	                    islemGecmisiGoster(kullanici);
	                    break;
	                case "6":
	                    faturaOde(kullanici);
	                    break;
	                case "7":
	                    sifreDegistir(kullanici);
	                    break;
	                case "0":
	                    System.out.println("Çıkış yapılıyor... Güvenli günler dileriz.");
	                    break; 
	                  
	            }
	        } while (!secim.equals("0")); 
	    }

	    private static void bakiyeSorgula(Kullanici kullanici) {
	        System.out.println("\n--- Bakiye Bilgileri ---");
	        System.out.println(kullanici.getVadesizHesap().getHesapTuru() + " Bakiye: " + kullanici.getVadesizHesap().getBakiye() + " TL");
	        System.out.println(kullanici.getVadeliHesap().getHesapTuru() + " Bakiye: " + kullanici.getVadeliHesap().getBakiye() + " TL");
	    }

	 
	    private static void paraCek(Hesap hesap) {
	        System.out.println("\n--- Para Çekme (" + hesap.getHesapTuru() + ") ---");
	        System.out.print("Çekmek istediğiniz tutar: ");
	        try {
	            double tutar = Double.parseDouble(scanner.nextLine());
	            hesap.paraCek(tutar);
	        } catch (NumberFormatException e) {
	            System.out.println("Hata: Geçersiz tutar girdiniz.");
	        }
	    }

	  
	    private static void paraYatir(Hesap hesap) {
	        System.out.println("\n--- Para Yatırma (" + hesap.getHesapTuru() + ") ---");
	        System.out.print("Yatırmak istediğiniz tutar: ");
	        try {
	            double tutar = Double.parseDouble(scanner.nextLine());
	            hesap.paraYatir(tutar);
	        } catch (NumberFormatException e) {
	            System.out.println("Hata: Geçersiz tutar girdiniz.");
	        }
	    }

	    
	    private static void hesaplarArasiTransfer(Kullanici kullanici) {
	        System.out.println("\n--- Hesaplar Arası Transfer ---");
	        System.out.println("Hangi hesaptan transfer yapmak istiyorsunuz?");
	        System.out.println("1 - Vadesiz Hesaptan -> Vadeli Hesaba");
	        System.out.println("2 - Vadeli Hesaptan -> Vadesiz Hesaba");
	        System.out.print("Seçiminiz: ");
	        String secim = scanner.nextLine();

	        Hesap kaynakHesap, hedefHesap;

	        if (secim.equals("1")) {
	            kaynakHesap = kullanici.getVadesizHesap();
	            hedefHesap = kullanici.getVadeliHesap();
	        } else if (secim.equals("2")) {
	            kaynakHesap = kullanici.getVadeliHesap();
	            hedefHesap = kullanici.getVadesizHesap();
	        } else {
	            System.out.println("Geçersiz seçim.");
	            return;
	        }

	        System.out.print("Transfer edilecek tutar: ");
	        try {
	            double tutar = Double.parseDouble(scanner.nextLine());
	          
	            boolean cekimBasarili = kaynakHesap.paraCek(tutar);
	          
	            if (cekimBasarili) {
	                hedefHesap.paraYatir(tutar);
	                System.out.println("Transfer işlemi başarıyla tamamlandı.");
	            } else {
	                System.out.println("Kaynak hesapta yeterli bakiye olmadığından transfer yapılamadı.");
	            }
	        } catch (NumberFormatException e) {
	            System.out.println("Hata: Geçersiz tutar girdiniz.");
	        }
	    }

	    private static void islemGecmisiGoster(Kullanici kullanici) {
	        System.out.println("\n--- İşlem Geçmişi ---");
	        System.out.println("Hangi hesabın geçmişini görmek istiyorsunuz?");
	        System.out.println("1 - Vadesiz Hesap");
	        System.out.println("2 - Vadeli Hesap");
	        System.out.print("Seçiminiz: ");
	        String secim = scanner.nextLine();

	        if (secim.equals("1")) {
	            kullanici.getVadesizHesap().islemGecmisiniGoster();
	        } else if (secim.equals("2")) {
	            kullanici.getVadeliHesap().islemGecmisiniGoster();
	        } else {
	            System.out.println("Geçersiz seçim.");
	        }
	    }
	    
	 
	    private static void faturaOde(Kullanici kullanici) {
	        System.out.println("\n--- Fatura Ödeme ---");
	        List<Fatura> faturalar = kullanici.getFaturalar();
	        
	        if(faturalar.stream().allMatch(Fatura::isOdendiMi)) {
	            System.out.println("Ödenecek faturanız bulunmamaktadır.");
	            return;
	        }

	        System.out.println("Ödenmemiş Faturalarınız:");
	   
	        for (int i = 0; i < faturalar.size(); i++) {
	            if (!faturalar.get(i).isOdendiMi()) {
	                System.out.println((i + 1) + " - " + faturalar.get(i));
	            }
	        }
	        
	        System.out.print("\nÖdemek istediğiniz faturanın numarasını girin (İptal için 0): ");
	        try {
	            int secimNo = Integer.parseInt(scanner.nextLine());
	            if (secimNo == 0) {
	                System.out.println("Fatura ödeme iptal edildi.");
	                return;
	            }
	            
	            if (secimNo > 0 && secimNo <= faturalar.size()) {
	                Fatura secilenFatura = faturalar.get(secimNo - 1);
	                
	                if(secilenFatura.isOdendiMi()) {
	                    System.out.println("Bu fatura zaten ödenmiş.");
	                    return;
	                }
	                
	                System.out.println("Seçilen Fatura: " + secilenFatura.getFaturaTipi() + " - Tutar: " + secilenFatura.getTutar() + " TL");
	                System.out.print("Ödemeyi onaylıyor musunuz? (E/H): ");
	                String onay = scanner.nextLine();
	                
	                if (onay.equalsIgnoreCase("E")) {
	                    boolean odemeBasarili = kullanici.getVadesizHesap().paraCek(secilenFatura.getTutar());
	                    if (odemeBasarili) {
	                        secilenFatura.ode(); 
	                        System.out.println(secilenFatura.getFaturaTipi() + " faturası başarıyla ödendi.");
	                    } else {
	                        System.out.println("Vadesiz hesapta yetersiz bakiye. Fatura ödenemedi.");
	                    }
	                } else {
	                    System.out.println("Fatura ödeme işlemi iptal edildi.");
	                }
	            } else {
	                System.out.println("Geçersiz fatura numarası.");
	            }

	        } catch (NumberFormatException e) {
	            System.out.println("Hata: Geçersiz numara girdiniz.");
	        }
	    }
	    

	    private static void sifreDegistir(Kullanici kullanici) {
	        System.out.println("\n--- Şifre Değiştirme ---");
	        System.out.print("Lütfen mevcut PIN kodunuzu girin: ");
	        String mevcutPin = scanner.nextLine();
	        
	    
	        if (kullanici.pinDogrula(mevcutPin)) {
	            System.out.print("Yeni PIN kodunuzu girin (4 haneli): ");
	            String yeniPin1 = scanner.nextLine();
	            System.out.print("Yeni PIN kodunuzu tekrar girin: ");
	            String yeniPin2 = scanner.nextLine();
	            
	          
	            if (yeniPin1.equals(yeniPin2) && yeniPin1.length() == 4) {
	                kullanici.pinDegistir(yeniPin1);
	            } else if (yeniPin1.length() != 4) {
	                System.out.println("Hata: PIN kodu 4 haneli olmalıdır.");
	            } else {
	                System.out.println("Hata: Girdiğiniz yeni PIN kodları uyuşmuyor.");
	            }
	        } else {
	            System.out.println("Hata: Mevcut PIN kodunuz yanlış!");
	        }
	    }
	}
	
	

}
