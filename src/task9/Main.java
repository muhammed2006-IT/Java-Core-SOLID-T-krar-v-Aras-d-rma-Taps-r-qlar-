package task9;

public class Main {
    public static void main(String[] args) {
        Integer a = 100, b = 100;
        Integer c = 200, d = 200;


        System.out.println(a == b);
        System.out.println(c == d);

        //Avtomatik boxing zamanı Integer dəyəri Integer.valueOf() vasitəsilə yaradılır.
        // JVM -128–`127` aralığındakı Integer obyektlərini keşdə saxlayır
        // və eyni dəyər üçün adətən eyni obyekti qaytarır.


        //- Metaspace: yüklənmiş klassların strukturu və metadata-sı burada saxlanılır.
        // Metodlar haqqında məlumat və metodların bytecode-u da klass metadata-sının bir hissəsidir.
        //- Heap: obyektlər burada yerləşir. Statik sahələr (static field-lər) klassın Class obyektinə bağlıdır
        // və Java 8+ HotSpot JVM-də Heap-də saxlanılır.

    }
}
