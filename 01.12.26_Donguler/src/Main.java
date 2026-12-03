//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
ArrayList<Integer> sayilar = new ArrayList<>(List.of(31,37,3,27,91,5,11,7,70,19));

void main() {
for (int tur=0; tur<9; tur++){
    for(int i=0; i<9-tur; i++) {

        if (sayilar.get(i) > sayilar.get(i+1)){

        Collections.swap(sayilar, i , i+1);
        }

    }}
    System.out.println(sayilar);
}


