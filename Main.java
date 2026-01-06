//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        int i = 5;
//        while(i>=1){
//            int j = 5;
//            while(j>=i){
//                System.out.print(" "+j);
//                j--;
//            }
//            System.out.println();
//            i--;
//        }

//         int i = 5;
//         while(i>=1){
//             int j = i;
//             while(j<=5){
//                 System.out.print(j+" ");
//                 j++;
//             }
//             System.out.println();
//             i--;
//         }

//        int i =5;
//        while(i>=1) {
//            int j = 5;
//            while(j>=i) {
//                System.out.print(j+" ");
//                j--;
//            }
//            System.out.println();
//            i--;
//        }

//       int i = 1;
//       while(i<=5){
//           int j = 1;
//           while(j<=i){
//            System.out.print(j+" ");
//            j++;
//           }
//           System.out.println();
//           i++;
//       }

//       int i = 5;
//       while(i>=1){
//           int j = 5;
//           while(j>=i){
//               System.out.print(j+" ");
//               j--;
//           }
//           System.out.println();
//           i--;
//       }

//       char i = 'A';
//        while (i <= 'D') {
//            char j = 'A';
//            while (j <= i) {
//                System.out.print(j+" ");
//                j++;
//            }
//            System.out.println();
//            i++;
//        }

//        char i ='D';
//        while (i >= 'A') {
//            char j = 'D';
//            while(j>=i){
//                System.out.print(j+" ");
//                j--;
//            }
//            System.out.println();
//            i--;
//        }


        for(int i=5; i>=1; i--) {

            for(int s = 1; s<i; s++) {
                System.out.print(" ");
            }

            for(int j = i; j<=5;j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }

//          int i = 1;
//          while(i<=5){
//              int s=1;
//              while(s<=5-i){
//                  System.out.print(" ");
//                  s++;
//              }
//              int j = 1;
//              while(j<=i){
//                  System.out.print(j+" ");
//                  j++;
//              }
//              System.out.println();
//              i++;
//          }
//
//        int k = 5;
//        while(k>=1){
//            int s=1;
//            while(s<9-k){
//                System.out.print(" ");
//                s++;
//            }
//            int j = 1;
//            while(j<=k){
//                System.out.print(j+" ");
//                j++;
//            }
//            System.out.println();
//            k--;
//        }
//
//        int k = 1;
//        while(k<=5){
//            int s=1;
//            while(s<=5-i){
//                System.out.print(" ");
//                s++;
//            }
//            int j = 1;
//            while(j<=k){
//                System.out.print(j+" ");
//                j++;
//            }
//            System.out.println();
//            k++;
//        }

//          int i = 5;
//        do{
//            int j = 5;
//            do{
//                System.out.print(j+" ");
//                j--;
//            }while(j>=i);
//            System.out.println();
//            i--;
//        }while(i>=1);

//        for(int i=1;i<=5;i++) {
//            for(int j=1;j<=i;j++) {
//                System.out.print(j+" ");
//            }
//            System.out.println();
//        }

        for(char i='A';i<=68;i++) {
            for(char j='A';j<=i;j++) {
                System.out.print(j+" ");
            }
            System.out.println();
        }



    }
}