//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

ders beden = new ders("Yılmaz Yavuz", 100, 2);
ders speaking_listening = new ders("Fatma Kaplam", 65, 4);
ders reading_writing = new ders("Ertan Yıldız", 50, 4);
ders almanca = new ders("Şeyda Köse", 96, 4);
ders main_course = new ders("Erman Çekinmez", 80, 10);
ders bilisim = new ders("Özgür Demir", 100, 4);
ders muzik = new ders("Aysel Çalışkan", 100, 2);
ders matematik = new ders("Harun Yavuz", 87, 3);
ders edebiyat = new ders("Mustafa Tekin", 100, 4);
ders rehberlik = new ders("Erman Çekinmez", 100, 1);
ders speaking_listening2 = new ders("Alina", 100, 2);

gun pazartesi = new gun(beden,beden,speaking_listening,speaking_listening,reading_writing,reading_writing,almanca,almanca);
gun sali = new gun(main_course,main_course,almanca,almanca,bilisim,bilisim,speaking_listening2,speaking_listening2);
gun carsamba = new gun(speaking_listening,speaking_listening,muzik,muzik,rehberlik,main_course,main_course,main_course);
gun persembe = new gun(bilisim,bilisim,matematik,main_course,main_course,main_course,edebiyat,edebiyat);
gun cuma = new gun(edebiyat,edebiyat,reading_writing,reading_writing,main_course,main_course,matematik,matematik);


}
