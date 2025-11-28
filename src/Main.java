import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        ArrayList<Nevnap> nevnapok = new ArrayList<>();
        Scanner f = new Scanner(new File("src/nevnap.csv"));
            while (f.hasNextLine()){
                String[] sor = f.nextLine().split(";");
                String nev = sor[0];
                int[] nevnap = new int[sor.length-1];
                for (int i = 1; i < sor.length; i++){
                    nevnap[i-1] = Integer.parseInt(sor[i]);
                }
                nevnapok.add(new Nevnap(nevnap, nev));
            }

        System.out.println("Összesen "+nevnapok.size()+" név beolvasva.");

        System.out.println("A tizedik névnap "+nevnapok.get(9).nev+", akinek "+ nevnapok.get(9).nevnap.length +" névnapja van" );

        System.out.printf("1) János névnapjai: ");
        for (Nevnap janosnevnap : nevnapok) {
            if(janosnevnap.nev.contains("János")){
                for (int i = 0; i < janosnevnap.nevnap.length; i++) {
                    if(i == janosnevnap.nevnap.length-1){
                        System.out.printf(janosnevnap.nevnap[i]+"\n");
                    }else{
                        System.out.printf(janosnevnap.nevnap[i]+", ");
                    }

                }

            }
        }

        System.out.printf("2) Április elsején van a névnapja:");
        for (Nevnap aaprilisegy: nevnapok){
            for (int i = 0; i < aaprilisegy.nevnap.length; i++) {
                if(aaprilisegy.nevnap[i]==401){
                    System.out.printf(" "+aaprilisegy.nev);
                }
            }
        }

        System.out.printf("\n3) Legtöbb névnapja (");
        int legtobbnevnap = 0;
        String legtobbnevnapnev = "";
        for (Nevnap legtobbnevnapVariable: nevnapok){
            if(legtobbnevnap < legtobbnevnapVariable.nevnap.length){
                legtobbnevnap = legtobbnevnapVariable.nevnap.length;
                legtobbnevnapnev = legtobbnevnapVariable.nev;
            }
        }
        System.out.printf(""+legtobbnevnap+") "+ legtobbnevnapnev+" nevűeknek van!");
        System.out.printf("\n De ugyan annyi névnapja van még: ");

        for(Nevnap randomVar: nevnapok){
            if(randomVar.nevnap.length == legtobbnevnap && !randomVar.nev.equals(legtobbnevnapnev)){
                System.out.printf(" "+randomVar.nev);
            }
        }

        int osszesNevNap = 0;
        for(Nevnap nevNapSzamolas: nevnapok){
            osszesNevNap += nevNapSzamolas.nevnap.length;
        }
        System.out.println("\n 4) Összesen "+osszesNevNap+" nap van a nevekhez rendelve");

        System.out.println("5) Az egyes hónapokban tartott névnapok száma:");





    }
}