package ru.mirea.chuk;

public class Task4 {
    public static void main (String[] args) {
        int k =4;
        int s =15;
        int count =0;

        for(int n=1000; n<=9999; n++){
            int sum=0;
            int temp = n;

            while(temp>0){
                sum+=temp%10;
                temp/=10;
            }
            if(sum==s){
                count++;
            }
        }
        System.out.println("Четырехзначных чисел с сумой цифр " + s + "=" + count);
    }
}
