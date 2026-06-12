import java.util.Scanner;
import java.util.Arrays;
public class XoaPhanTuTrongMang {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int[] arr = {10, 4, 6, 7, 8, 6,0,0,0,0};
        System.out.println("Nhập phần tử cần xóa");
        int input = scanner.nextInt();
        int timThay = -1;
        for (int i = 0;i < arr.length;i++){
            if (arr[i] == input){
                timThay = i;
                System.out.println("Tìm thấy "+input+" ở vị trí index "+timThay);
                break;
            }
        }
        if(timThay !=-1){
            for (int xoa = timThay;xoa < arr.length-1;xoa++){
                arr[xoa] = arr[xoa+1];
            }
            arr[arr.length-1] = 0;
            System.out.println("Mảng mới là : "+Arrays.toString(arr));
        }
        else {
            System.out.println("Không tìm thấy số "+input+" trong mảng");
        }

    }
}
