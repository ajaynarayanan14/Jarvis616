package org.array;
//Array-- multiple values of similar datatypes
//index based
//allow duplicates
public class checkArray {
    public static void main(String[] args) {
 // 	Array
 //      dataTppe variableName [] = new data type[Length};
//        a[0] =10;
//    a[0] =20;
//     a[0] =30; or
        int a[] = {10, 20, 30, 40, 50};
        System.out.println("For Loop");
 //     for loop --- index based        
        for (int i = 0; i < 5; i++) {
            System.out.println(a[i]);
        }
        System.out.println("\nEnhanced For Loop");
        //enhanced for loop --- value based
        for (int b : a) {
            System.out.println(b);
        }
        // 3x3 2D Array
        //dataType variableName[] = new dataType{length];
        int c[][] = new int[3][3];
        c[0][0] = 11;
        c[0][1] = 12;
        c[0][2] = 13;
        c[1][0] = 21;
        c[1][1] = 22;
        c[1][2] = 23;
        c[2][0] = 31;
        c[2][1] = 32;
        c[2][2] = 33;
        System.out.println("\n2D Array Nested For Loop");
        // nested for loop
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.println(c[i][j]);
            }    
        }
        System.out.println("\n2D Array Nested Enhanced For Loop");
        //enhanced nested for loop
        for (int[] d: c) {
            for (int e:d) {
                System.out.println(e);
            }   
        }
    }
}
