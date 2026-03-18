package cn.ac.iscas.common.influxdb.tools;

import org.influxdb.dto.BatchPoints;
import org.influxdb.dto.Point;
import org.influxdb.dto.QueryResult;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;
import java.util.concurrent.TimeUnit;

class Test2 {
    private InfluxDBConnection influxDBConnection;

    @BeforeEach
    void before() {
        influxDBConnection = new InfluxDBConnection("111", "111",
                "http://192.168.100.22:8086", "test3", "hour");
        influxDBConnection.createRetentionPolicy("test3", "hour", 10, 1, true);
    }

    @Test
    void testBatchInsert() {
        long start = System.currentTimeMillis();
        long l = System.currentTimeMillis();
        long count = 0;
        for (int i = 0; i < 10000; i++) {
            BatchPoints.Builder batchPointsBuilder = BatchPoints.database("test3");
            for (int j = 0; j < 5000; j++) {
                Point.Builder builder = Point.measurement("m1");
                builder.tag(Map.of("a" + i, "test" + l));
                builder.fields(Map.of("A", "A" + l));
                l += 500L;
                builder.time(l, TimeUnit.MILLISECONDS);
                batchPointsBuilder.point(builder.build());

                Point.Builder builder2 = Point.measurement("m1");
                builder2.tag(Map.of("a" + i, "test" + l));
                builder2.fields(Map.of("A", "A" + l));
                l += 500L;
                builder2.time(l, TimeUnit.MILLISECONDS);
                batchPointsBuilder.point(builder2.build());
            }
            BatchPoints batchPoints = batchPointsBuilder.build();
            try {
                influxDBConnection.batchInsert(batchPoints);
            } catch (Exception _) {
                //重试
                for (int j = 0; j < 5; j++) {
                    try {
                        influxDBConnection.batchInsert(batchPoints);
                        break;
                    } catch (Exception _) {
                    }
                    try {

                        TimeUnit.MILLISECONDS.sleep(200);
                    } catch (InterruptedException ex) {
                        throw new RuntimeException(ex);
                    }
                }
            }
            count = count + 10000L;
            System.out.println("==============已经插入" + count + "条");
        }
        long end = System.currentTimeMillis();
        System.out.println(">>>>>>>>>>>>>>>>>插入总计耗时:" + (end - start) + "毫秒");
        Assertions.assertTrue(count > 0);

    }


    /**
     * 测试删除
     */
    @Test
    void testDel() {
        QueryResult queryResult = influxDBConnection.executeCommand("DELETE FROM test3");
        System.out.println(queryResult);
        Assertions.assertNotNull(queryResult);
    }

    /**
     * 测试总数
     */
    @Test
    void testCount() {
        long s = System.currentTimeMillis();
        QueryResult queryResult = influxDBConnection.executeCommand("SELECT count(time) FROM m1");
        System.out.println("耗时：" + (System.currentTimeMillis() - s) + "毫秒");
        System.out.println(queryResult.getResults().getFirst().getSeries().getFirst().getValues().size());
        Assertions.assertNotNull(queryResult);
    }

    /**
     * 测试删除
     */
    @Test
    void testSelect() {
        long s = System.currentTimeMillis();
        QueryResult queryResult = influxDBConnection.executeCommand("SELECT * FROM m1 where time >= '2022-11-28T00:00:00Z' and time <= '2022-11-29T00:00:00Z' limit 10000");
        System.out.println("耗时：" + (System.currentTimeMillis() - s) + "毫秒");
        System.out.println(queryResult.getResults().getFirst().getSeries().getFirst().getValues().size());
        Assertions.assertNotNull(queryResult);
    }

}
