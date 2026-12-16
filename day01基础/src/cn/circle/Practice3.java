package cn.circle;

import java.util.Random;

public class Practice3 {
    static void main(String[] args) {
        String c = genderCheckCode(4);
        System.out.println(c);
    }

    public static String genderCheckCode(int len) {
        //验证码生成
        String checkCode = "";
        //数字、大小写字母： 48-56 65-90 97-122 ，强制类型转换
        Random r = new Random();

        for (int i = 1; i <= len; i++) {
            int choose = r.nextInt(3);
            switch (choose) {
                case 0 -> checkCode += (char) r.nextInt('0', '9');
                case 1 -> checkCode += (char) r.nextInt('A', 'Z');
                case 2 -> checkCode += (char) r.nextInt('a', 'z');
            }
        }

        return checkCode;
    }
}
