public class Sestrih {
    StringBuffer sb1 = new StringBuffer("Test");


    public void strihej(){
        System.out.println(sb1.length());
        System.out.println(sb1.capacity());
        sb1.trimToSize();
        System.out.println(sb1.length());
        System.out.println(sb1.capacity());
    }
}
