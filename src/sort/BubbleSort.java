package sort;
import java.util.*;
 class BubbleSort {

		public static void bsort(int[] arr) {

			for (int i = 0; i < arr.length; i++) {

				for (int j = 0; j < arr.length-1; j++) {

					if (arr[j] > arr[j+1]) {

						int temp = arr[j];

						arr[j] = arr[j+1];

						arr[j+1]= temp;

						

					}

				}

			}

		}



		public static void main(String[] args) {

			Scanner s = new Scanner(System.in);

			System.out.println("Enter the size:");

			int size = s.nextInt();

			int[] arr = new int[size];

			for (int i = 0; i < size; i++) {

				arr[i] = s.nextInt();



			}

			bsort(arr);

			for (int i : arr)

				System.out.println(i);



		}

	}



