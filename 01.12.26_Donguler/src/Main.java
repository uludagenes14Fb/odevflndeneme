//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
ArrayList<Integer> sayilar = new ArrayList<>();
public void siralama(){

    for (int tur=0; tur<9; tur++) {
        for (int i = 0; i < 9 - tur; i++) {

            if (sayilar.get(i) > sayilar.get(i + 1)) {

                int a = sayilar.get(i);
                int b = sayilar.get(i + 1);

                sayilar.set(i, b);
                sayilar.set(i + 1, a);

            }}}}
        void main () {

            for (int j=0; j<10 ; j++){

                int sayi = new Random().nextInt(1,100);
                sayilar.add(sayi);
            }
            siralama();
            System.out.println(sayilar);
        }
