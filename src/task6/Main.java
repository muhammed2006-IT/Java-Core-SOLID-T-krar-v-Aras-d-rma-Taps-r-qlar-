package task6;

public class Main {
    //1. Closed vəziyyəti — normal iş
    //Bu, sistemin adi işlədiyi vəziyyətdir.
    // Circuit Breaker sorğuların Kredit tarixçəsi servisinə keçməsinə icazə verir
    // və nəticələri izləyir.
    //Kredit tarixçəsi servisi cavab verirsə,
    // Balans yoxlama servisi cavabı istifadə edib əməliyyatı davam etdirir.
    // Əgər sorğular timeout olur və ya ardıcıl xətalar yaranırsa,
    // Circuit Breaker bu uğursuzluqları sayır.
    // Uğursuzluqlar müəyyən edilmiş həddi keçəndə Open vəziyyətinə keçir.


    //2. Open vəziyyəti — qoruma rejimi
    //Open vəziyyətində Circuit Breaker Kredit tarixçəsi servisinə yeni sorğular göndərmir.
    // Sorğuya cavab gözləyib vaxt itirmək əvəzinə,
    // Balans yoxlama servisi dərhal xəta və ya “xidmət hazırda əlçatan deyil” cavabı qaytarır.
    // Biznes qaydasından asılı olaraq, balans yoxlaması davam etdirilə,
    // təxirə salına və ya istifadəçidən bir qədər sonra yenidən cəhd etməsi istənilə bilər.
    //Breaker müəyyən müddət Open vəziyyətində qalır.
    // Bu müddət ərzində Kredit tarixçəsi servisi bərpa oluna bilər.
    // Müddət bitəndə Circuit Breaker vəziyyəti Half-Open edir.


    //3. Half-Open vəziyyəti — ehtiyatlı yoxlama
    //Half-Open vəziyyətində Circuit Breaker servisin bərpa olunub-olunmadığını yoxlamaq üçün
    // məhdud sayda sınaq sorğusuna icazə verir.
    //- Sınaq sorğusu uğurlu olarsa,
    // Circuit Breaker servisin işlədiyini qəbul edir və Closed vəziyyətinə qayıdır.
    //- Sınaq sorğusu yenə timeout olarsa və ya xətayla nəticələnərsə,
    // Circuit Breaker Open vəziyyətinə qayıdır.
    // Beləliklə, sıradan çıxmış servisə yenidən çoxlu sorğu göndərilmir

    //Circuit Breaker olmasa, Balans yoxlama servisi hər sorğu üçün cavab verməyən
    // Kredit tarixçəsi servisini gözləyər.
    // Nəticədə sorğular yığılar, resurslar məşğul qalar,
    // istifadəçilər uzun müddət cavab gözləyər və problem digər servislərə də yayıla bilər.
    // Məsələn, sorğuların sayı artdıqca bağlantılar və işçi proseslər dolub bitə bilər.
}
