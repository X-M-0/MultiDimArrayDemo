import java.util.Scanner;
public class StreetsAndHouse {
        public static void main(String[] args) {
            // 1. 创建一个长度为15的整数数组
            int[] residents = new int[15];

            // 2. 从键盘读取15个整数，填充数组
            Scanner scanner = new Scanner(System.in);
            System.out.println("请输入15个整数（每个门牌号的居民数，共15个）：");
            for (int i = 0; i < 15; i++) {
                System.out.print("门牌号 " + i + " 的居民数：");
                residents[i] = scanner.nextInt();
            }
            scanner.close();

            // 3. 分别计算偶数门牌号和奇数门牌号的居民总数
            int sumEven = 0;
            int sumOdd = 0;
            for (int idx = 0; idx < residents.length; idx++) {
                if (idx % 2 == 0) { // 偶数门牌号（包括0）
                    sumEven += residents[idx];
                } else { // 奇数门牌号
                    sumOdd += residents[idx];
                }
            }

            // 4. 输出结果
            if (sumOdd > sumEven) {
                System.out.println("More residents live in houses with odd numbers.");
            } else if (sumEven > sumOdd) {
                System.out.println("Houses with even numbers have more residents.");
            } else {
                System.out.println("The number of residents on both sides of the street is equal.");
            }
        }
    }

