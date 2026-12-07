//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;
ArrayList<Integer> sayilar = new ArrayList<>(List.of(31,37,3,27,91,5,11,7,70,19)); //fb ilk 11 oyuncu numaraları

void main() {
for (int tur=0; tur<9; tur++){
    for(int i=0; i<9-tur; i++) {

        if (sayilar.get(i) > sayilar.get(i+1)){

            int a = sayilar.get(i);
            int b = sayilar.get(i+1);

            sayilar.set(i, b)   ;
            sayilar.set(i+1,a);
        }

    }}
    System.out.println(sayilar);
}


