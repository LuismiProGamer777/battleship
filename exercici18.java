package Arrays;
import java.util.Arrays;
import java.util.Scanner;

//hola
//Ara estem al pc del jhon, clone fet.

public class exercici18 { 
    public static void main(String[] args) {
    Scanner llegir = new Scanner(System.in);
    char[] lletra = {'A','B','C','D','E'};
    int[] nums ={1,2,3,4,5};
    char[][] casell = new char[5][5];
    boolean guanyes = false;
    int vaixelF1 = (int) (Math.random()*casell.length);
    int vaixelC1 = (int) (Math.random()*casell.length);


    int vaixelF2 = (int) (Math.random()*casell.length);
    int vaixelC2 = (int) (Math.random()*casell.length);


    for(int l = 0;l<lletra.length;l++){
        System.out.print("\t"+lletra[l]);
    }
    System.out.println();
     for(int i = 0;i<casell.length;i++){
    System.out.print(nums[i]+"\t");
        for(int j=0;j<casell[i].length;j++){
            casell[i][j] = '*';
            System.out.print(casell[i][j]+"\t");
        }
        System.out.println();
    }


    casell[vaixelF1][vaixelC1] = 'V';
    casell[vaixelF2][vaixelC2] = 'V';




    do {
    System.out.println("introdueix les coordenades (ej. B4):");
    String coordenada = llegir.nextLine();


    int fLine1 = coordenada.charAt(0) - 'A';
    int cLine1 = coordenada.charAt(1) - '1';
    int fLine2 = coordenada.charAt(0) - 'A';
    int cLine2 = coordenada.charAt(1) - '1';
    System.out.println(casell[fLine1][cLine1]);


    if(casell[fLine1][cLine1] == 'V' && casell[fLine2][cLine2] == 'V'){
        System.out.println(coordenada+" = HAS GUANYAT");
        casell[vaixelF1][vaixelC1] = 'V';
        guanyes = true;
    } else {
        System.out.println(coordenada+" = AIGUA");
        casell[fLine1][cLine1] = 'A';


    }
    } while (guanyes != true);
   


    for(int i = 0;i<casell.length;i++){
    System.out.print(nums[i]+"\t");
        for(int j=0;j<casell[i].length;j++){
            System.out.print(casell[i][j]+"\t");
        }
        System.out.println();
    }
    llegir.close();
    }
}
