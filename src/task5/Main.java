package task5;

public class Main {
    public static void main(String[] args) {
        BMW bmw =new BMW("X5");
        bmw.startEngine();

        Tesla tesla=new Tesla("Q8");
        tesla.chargeBattery();
        tesla.startEngine();
    }
}


//Əgər Electric də abstrakt sinif olsaydı,
// Tesla həm Vehicle,
// həm də Electric sinfindən birbaşa miras ala bilməzdi.
//Vehicle ortaq xüsusiyyətləri saxlamaq üçün abstrakt sinifdir.
//Electric isə əlavə bir davranışı müəyyən etdiyi üçün interfeysdir
