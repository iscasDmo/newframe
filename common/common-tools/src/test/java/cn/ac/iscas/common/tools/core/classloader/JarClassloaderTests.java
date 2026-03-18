package cn.ac.iscas.common.tools.core.classloader;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/**
 * 类加载器测试
 *
 * @author zhuquanwen

 * @date 2019/4/11 10:07
 
 */
class JarClassloaderTests {

    /**
     * 测试classloader，不带缓存，不从缓存读类的字节数组，也不存入缓存
     * */
    @Test
    void test2() throws IllegalAccessException, InstantiationException, ClassNotFoundException, NoSuchMethodException, InvocationTargetException {
        JarLoader jarLoader2 = new JarLoader(new String[]{"H:/ideaProjects/integration-dev/ig-bootstrap/src/main/resources" +
                "/component/mysqlreader.jar"});
        ClassLoaderSwapper classLoaderSwapper2 = ClassLoaderSwapper.newCurrentThreadClassLoaderSwapper();
        classLoaderSwapper2.setCurrentThreadClassLoader(jarLoader2);
        Class<?> bClass = JarLoader.outerLoadClass("cn.ac.iscas.datasong.ig.component.mysqlreader.MysqlReader");
        Object o2 = bClass.getDeclaredConstructor().newInstance();

        classLoaderSwapper2.restoreCurrentThreadClassLoader();
        Method initMethod = bClass.getDeclaredMethod("init", Map.class);
        HashMap<String, Object> params2 = new HashMap<>();
        Object invoke2 = initMethod.invoke(o2, params2);
        Assertions.assertNotNull(invoke2);
    }

    /**
     * 测试加载mysql-reader, 带缓存
     * */
    @Test
    void test3()  {
        System.out.println("=========================开始测试，读取指定jar包=========================");
        JarLoader jarLoader = new JarLoader(new String[]{"H:/ideaProjects/integration-dev/ig-bootstrap/src/main/resources/" +
                "component/mysqlreader.jar"});
        ClassLoaderSwapper classLoaderSwapper = ClassLoaderSwapper.newCurrentThreadClassLoaderSwapper();
        classLoaderSwapper.setCurrentThreadClassLoader(jarLoader);
        try {
            Class<?> adClass = JarLoader.outerLoadClass("cn.ac.iscas.datasong.ig.component.mysqlreader.MysqlReader");
            Object o = adClass.getDeclaredConstructor().newInstance();

            Method initMethod = adClass.getDeclaredMethod("init", Map.class);
            HashMap<String, Object> params = new HashMap<>();
            initMethod.invoke(o, params);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            classLoaderSwapper.restoreCurrentThreadClassLoader();
        }
        Assertions.assertTrue(true);
    }


    /**
     * 测试classloader，不带缓存，不从缓存读类的字节数组，也不存入缓存
     * */
    @Test
    void test4() throws IllegalAccessException, InstantiationException, ClassNotFoundException, NoSuchMethodException, InvocationTargetException {
        JarLoader jarLoader2 = new JarLoader(new String[]{"H:/ideaProjects/integration-dev/ig-bootstrap/src/main/resources" +
                "/component/csvreader.jar"});
        ClassLoaderSwapper classLoaderSwapper2 = ClassLoaderSwapper.newCurrentThreadClassLoaderSwapper();
        classLoaderSwapper2.setCurrentThreadClassLoader(jarLoader2);
        Class<?> bClass = JarLoader.outerLoadClass("cn.ac.iscas.datasong.ig.component.csvreader.CsvReader");
        Object o2 = bClass.getDeclaredConstructor().newInstance();


        Method initMethod = bClass.getDeclaredMethod("init", Map.class);
        HashMap<String, Object> params2 = new HashMap<>();
        Object invoke2 = initMethod.invoke(o2, params2);
        classLoaderSwapper2.restoreCurrentThreadClassLoader();
        Assertions.assertNotNull(invoke2);
    }

    /**
     * 测试classloader
     * */
    @Test
    void testx() throws IllegalAccessException, InstantiationException, ClassNotFoundException, NoSuchMethodException, InvocationTargetException {
        JarLoader jarLoader2 = new JarLoader(new String[]{"C:\\ideaProjects\\data-middle-office-branch-test\\dmo-biz\\dmo-db\\dmo-db-invoke\\src\\main\\" +
                "resources\\dboperates\\dmo-db-sftp-0.0.1.jar"});
        ClassLoaderSwapper classLoaderSwapper2 = ClassLoaderSwapper.newCurrentThreadClassLoaderSwapper();
        classLoaderSwapper2.setCurrentThreadClassLoader(jarLoader2);
        Class<?> bClass = JarLoader.outerLoadClass("cn.ac.iscas.dmo.db.sftp.SftpOperate");
        Object o2 = bClass.getDeclaredConstructor().newInstance();

        classLoaderSwapper2.restoreCurrentThreadClassLoader();
        Method initMethod = bClass.getDeclaredMethod("dbAlreadyInitialized", String.class);
        Object invoke2 = initMethod.invoke(o2, "test");
        System.out.println(invoke2);
        Assertions.assertNotNull(invoke2);
    }
}
