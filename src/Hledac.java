public class Hledac {
    StringBuffer sb1 = new StringBuffer("Moje auto je modré auto");
    StringBuffer sb2 = new StringBuffer("Cena je 345 korun");


    public void hledej(){
        System.out.println(sb1.indexOf("auto"));
    }

    public void vyhledej(){
        for (int j=0;j<sb2.length();j++){
            char c = sb2.charAt(j);
            if (Character.isDigit(c)){
                System.out.println(j);
                break;
            }
        }
    }
}
