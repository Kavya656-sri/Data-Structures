package sort;
import java.util.*;
public class Insertionsort {
public static void bsort(int[] arr) {
	int current=0,j;
for(int i=1;i<arr.length;i++) {
	current=arr[i];
	j=i-1;
	while(j>=0 && arr[j]>current) {

				arr[j+1]=arr[j];

					j--;

				}

				arr[j+1]=current;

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

