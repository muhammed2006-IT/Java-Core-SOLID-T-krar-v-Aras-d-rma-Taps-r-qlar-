package task8;

public class Main {
    public static void main(String[] args) {
        String s1 = "Java";
        String s2 = "Java";
        String s3 = new String("Java");

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s3));

        //  lokal dəyişənlərin s1 s2 s3
        //  referansları metod işləyərkən Stack-də saxlanılır.
        //  String obyektləri isə Heap-də olur.
        //  String Pool da Heap-in daxilindəki xüsusi sahədir.
        //s3 de ise heap de string obyekti yaradilir

        //s1 == s2 — true, çünki hər iki referans eyni obyekti göstərir.
        //s1 == s3 — false, çünki referanslar fərqli obyektləri göstərir.
        //s1.equals(s3) — true, çünki equals() mətnin məzmununu müqayisə edir,
        // obyektlərin yaddaşdakı eyniliyini yox.

    }
}
