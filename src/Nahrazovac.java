import static java.lang.Integer.parseInt;

public class Nahrazovac {
    StringBuffer sb1 = new StringBuffer("Dobry den");
    StringBuffer sb2 = new StringBuffer("kocka");
    StringBuffer sb3 = new StringBuffer("Hodnota: 50 korun.");


    public void nahrad(){
        sb1.replace(0, 5, "Dobrý");
        System.out.println(sb1);
    }

    public void kocka(){
        sb2.replace(0, 1, "K");
        System.out.println(sb2);
    }

    public void cislo(){
        for (int j=0;j<sb3.length();j++){

            char c = sb3.charAt(j);


            if (Character.isDigit(c)){
                String a = "" + c;
                int cislo = parseInt(a);

                String hawk = "" + (cislo*2);

                sb3.replace((j), (j+1), hawk);
                System.out.println(sb3);
                break;
            }
        }
    }

}
