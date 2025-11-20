import static java.lang.Integer.parseInt;

public class Mazac {
    StringBuffer sb1 = new StringBuffer("NevimcoDelat");
    StringBuffer sb2 = new StringBuffer("Program");
    StringBuffer sb3 = new StringBuffer("A1b2C3d4E5");


    public void maz(){
        sb1.delete(0, 5);
        System.out.println(sb1);
    }

    public void mazickuj(){
        sb2.deleteCharAt(2);
        System.out.println(sb2);
    }

    public void odcisluj(){
        for (int j=0;j<sb3.length();j++){

            char c = sb3.charAt(j);


            if (Character.isDigit(c)){
                sb3.deleteCharAt(j);
            }
        }
        System.out.println(sb3);
    }
}
