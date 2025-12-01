public class Main {
    public static void main(String[] args) {
        //test üçün dəyişənlər (bu dəyərləri dəyişə bilərsiniz)
        String seher = "Bakı";//"Bakı","Sumqayıt","Xırdalan" və ya digər
        double sifarisMeblegi = 32.12;//sifarişin ümumi məbləği
        double catdirilmaQiymeti = -1;//ilkin qiymət, -1 xəta vəziyyəti göstərir

        System.out.println();
        System.out.println("---> KURYER ÇATDIRILMA HESABLAYıCıSı <---");
        System.out.println();
        System.out.println("səhər: "+seher);
        System.out.println("sifariş məbləği: "+sifarisMeblegi+" AZN");
        System.out.println();

        //1)səhər seçimi üçün 'switch' bloku
        switch(seher) {
            case "Bakı":
                catdirilmaQiymeti=5.0;
                System.out.println("Bakı üçün standart çatdırılma: 5 AZN");
                break;
            case "Sumqayıt":
                catdirilmaQiymeti=7.0;
                System.out.println("Sumqayıt üçün standart çatdırılma: 7 AZN");
                break;
            case "Xırdalan":
                catdirilmaQiymeti=6.0;
                System.out.println("Xırdalan üçün standart çatdırılma: 6 AZN");
                break;
            default:
                //xidmət olmayan şəhərlər üçün
                System.out.println("'"+seher+"' üçün xidmət mövcud deyil!!!");
                break;
        }

        //2)səhər düzgün seçilibsə, sifariş məbləğini yoxla
        if(catdirilmaQiymeti != -1){
            //'if-else' bloku ilə pulsuz çatdırılma şərtinin yoxlanılması
            if(sifarisMeblegi > 50.0){
                catdirilmaQiymeti = 0.0;//catdırılma pulsuz olur
                System.out.println("sifariş məbləği 50 AZN-dən çox olduğu üçün çatdırılma PULSUZ!");
            } else {System.out.println("sifariş məbləği 50 AZN-dən az olduğu üçün standart qiymət tətbiq olunur.");}

            //yekun nəticənin çap edilməsi
            System.out.println();
            System.out.println("                                           *** YEKUN NƏTİCƏ ***");
            System.out.println("                                   yekun çatdırılma qiyməti: "+catdirilmaQiymeti+" AZN");
            System.out.println();
        }
    }
}
