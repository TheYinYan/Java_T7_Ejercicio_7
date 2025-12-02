public class App {
    public static int[] crearArry(int[] num) {
        for (int i = 0; i < num.length; i++) {
            num[i] = (int) (Math.random() * 21);
        }
        return num;
    }

    public static void pintarArray(int[] arry) {
        for (int i = 0; i < arry.length; i++) {
            System.out.print(arry[i] + " ");
        }
    }

    public static int max(int[] arry) {
        int numMax = arry[0];
        for (int i = 0; i < arry.length; i++) {
            numMax = (arry[i] > numMax) ? arry[i] : numMax;
        }
        return numMax;
    }

    public static int min(int[] arry) {
        int numMin = arry[0];
        for (int i = 0; i < arry.length; i++) {
            numMin = (arry[i] < numMin) ? arry[i] : numMin;
        }
        return numMin;
    }

    public static void main(String[] args) throws Exception {
        int[] num = new int[100];
        num = crearArry(num);

        System.out.println();
        pintarArray(num);

        System.out.println();
        int numero = Integer.parseInt(System.console().readLine("Intruduce el numero de los mostrados "));
        int sustituto = Integer.parseInt(System.console().readLine("Intruduce el numero para sustituir "));

        for (int i = 0; i < num.length; i++) {
            System.out.printf("%s ",(num[i] == numero) ? "\""+sustituto+"\"" : num[i]);
        }
    }
}