import java.util.Scanner;
public class TimMin {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Nhập vào số lượng phần tử: ");
        int size = input.nextInt();
        int[] arr = new int[size];
        for (int i=0; i < size; i++) {
            System.out.println("Nhập giá trị cho phần tử thứ " + (i+1) + ": ");
            arr[i] = input.nextInt();
        }
        int min = arr[0];
        for (int i=1; i < size; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Giá trị nhỏ nhất: " + min);
    }
}