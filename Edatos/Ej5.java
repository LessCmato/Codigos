public class Ej5 {
    public static void main(String[] args) {
        int i = 1;
        while (i < 101) {
            System.out.println(i);
            
            if (i % 2 == 0) {
                System.out.println(i + " es divisible por 2");
            } else {
                System.out.println(i + " no es divisible por 2");

             if(i% 3 == 0){
                System.out.println(i + " es divisible por 3");

             }

            }
            i++;
        }   
    }
}