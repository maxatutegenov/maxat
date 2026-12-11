public class Main {
    public static void main(String[] ages) {
//        int a = 5;
//        int b = 7;
//
//        System.out.println(a + b);
//        System.out.print(a + b);
//
//        float f = 5.82f;
//        double d = 5.82;
//        boolean bool = true;
//        bool = false;
//        char i = 'i';
//        String name = "Diyar";
//
//        if (a > b) {
//            System.out.println("a is bigger");
//        } else if (a < b) {
//            System.out.println("a is less");
//        } else {
//            System.out.println("a is equal");
//        }
//
//        int[] arr = {1, 4, 7, 34, 12};
//        int[] arr2 = new int[3];
//
//        for (int i = 0; i < 5; i++) {
//            System.out.println(i + " ");
//        }
//        cout
//        Scanner scanner = new Scanner(System.in);
//        int a = scanner.next
//
//        String name = scanner.nextLine()
//                sout

//        task
        Scanner n = new Scanner(System.in);

        int[] arr = new int[n];

        boolean swapped;

        for(int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
        }

        System.out.println(arr);
    }
}