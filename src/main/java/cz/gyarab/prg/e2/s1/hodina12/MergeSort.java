package cz.gyarab.prg.e2.s1.hodina12;

public class MergeSort {

    // bubbleSort: 2 *( n^2 - 2n + 1)
    // selSort: n^2 +2n - 3

    void merge(int[] arr, int leftStart, int rightStart, int rightEnd) {
        int velikostLeftHromadky = rightStart - leftStart;
        int velikostRightHromadky = rightEnd - rightStart;

        int[] hromadkaLeft = new int[velikostLeftHromadky];
        int[] hromadkaRight = new int[velikostRightHromadky];





       // TODO!!
    }


    static void main() {
        int[] arr = {7, 1, 4, 2};

        //merge(arr, 0, 1, 2);
        //merge(arr, 2, 3, 4);
        //merge(arr, 0, 2, 4);
    }
}
