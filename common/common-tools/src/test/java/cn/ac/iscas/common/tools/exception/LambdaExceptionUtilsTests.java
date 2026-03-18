package cn.ac.iscas.common.tools.exception;

import cn.ac.iscas.common.tools.exception.lambda.Lambdas;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.List;

/**
 * @author zhuquanwen
 * @date 2021/2/17 14:19
 */
class LambdaExceptionUtilsTests {
    private List<String> list = Arrays.asList("1", "2", "0", "4", "8x");

    @Test
    void test0() {
        try {
            list.forEach(i -> System.out.println((100 / Integer.parseInt(i))));
        } catch (Exception e) {
            e.printStackTrace();
        }
        Assertions.assertTrue(true);
    }

    @Test
    void test2() {
        try {
            list.forEach(i -> {
                File file = new File(i);
                try {
                    FileInputStream fileInputStream = new FileInputStream(file);
                    System.out.println(fileInputStream);
                } catch (FileNotFoundException e) {
                    throw new RuntimeException(e);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        Assertions.assertTrue(true);
    }

    @Test
    void test3() {
        try {
            list.forEach(Lambdas.wrappeConsumer(i -> {
                File file = new File(i);
                FileInputStream fileInputStream = new FileInputStream(file);
                System.out.println(fileInputStream);
            }));
        } catch (Exception e) {
            e.printStackTrace();
        }
        Assertions.assertTrue(true);
    }

    @Test
    void test31() {
        list.forEach(Lambdas.wrappeConsumer(i -> {
            File file = new File(i);
            FileInputStream fileInputStream = new FileInputStream(file);
            System.out.println(fileInputStream);
        }));
        Assertions.assertTrue(true);
    }

    @Test
    void test4() {
        try {
            list.stream().map(Lambdas.wrapperFunction(i -> "lalala" + Integer.parseInt(i)))
                    .forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Assertions.assertTrue(true);
    }

    @Test
    void test5() {
        try {
            list.stream().filter(Lambdas.wrapperPredicate(i -> i.length() == 1))
                    .forEach(System.out::println);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Assertions.assertTrue(true);
    }
}
