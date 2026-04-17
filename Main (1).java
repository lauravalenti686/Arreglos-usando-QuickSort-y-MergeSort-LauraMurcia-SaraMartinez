public class Main {

    public static void main(String[] args) {

        int[] datos = {7700, 6, 9, 349, 0, 5, 6, 278, 794, 45, 1080, 7};

        System.out.println("Arreglo original:");

        Arreglos objQuick = new Arreglos(datos);
        objQuick.show();

        objQuick.quickSort(0, datos.length - 1);
        System.out.println("Resultado QuickSort:");
        objQuick.show();

        Arreglos objMerge = new Arreglos(datos);
        objMerge.mergeSort(0, datos.length - 1);

        System.out.println("Resultado MergeSort:");
        objMerge.show();
    }
}
