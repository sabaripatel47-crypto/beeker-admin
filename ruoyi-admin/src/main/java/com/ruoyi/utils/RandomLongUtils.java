package com.ruoyi.utils;

import java.util.concurrent.ThreadLocalRandom;

public class RandomLongUtils {

    /**
     * 生成随机的8位long数字（10,000,000 到 99,999,999）
     */
    public static long generate8DigitLong() {
        return ThreadLocalRandom.current().nextLong(10000000L, 100000000L);
    }

    /**
     * 生成包含前导零的8位数字字符串
     */
    public static String generate8DigitString() {
        long number = ThreadLocalRandom.current().nextLong(100000000L);
        return String.format("%08d", number);
    }

    /**
     * 生成指定数量的8位随机long
     */
    public static long[] generate8DigitLongs(int count) {
        long[] results = new long[count];
        for (int i = 0; i < count; i++) {
            results[i] = generate8DigitLong();
        }
        return results;
    }

    public static void main(String[] args) {
        System.out.println("单个8位long: " + generate8DigitLong());
        System.out.println("8位字符串: " + generate8DigitString());

        long[] numbers = generate8DigitLongs(5);
        System.out.println("多个8位long:");
        for (long num : numbers) {
            System.out.println(num);
        }
    }
}