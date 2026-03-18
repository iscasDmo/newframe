package cn.ac.iscas.common.access.tools.util;

import java.sql.*;
import com.healthmarketscience.jackcess.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;

/**
 * @author zhuquanwen

 * @date 2022/8/2 14:17
 
 */
class AccessJdbcUtilsTest {
    private Connection conn;

    @BeforeEach
    void getConnection() throws SQLException, ClassNotFoundException {
        String path = "D:\\文档资料\\数据中台\\测试数据\\Flights\\flights.mdb";
        conn = AccessJdbcUtils.getConnection(path, "", "");
    }

    @Test
    void testReadDomestic() throws SQLException, IOException {
        String sql = "SELECT * FROM Domestic";
        Statement statement = AccessJdbcUtils.createStatement(conn);
        ResultSet rs = statement.executeQuery(sql);
        try (PrintWriter pw = new PrintWriter("d:/tmp/Domesic.csv", Charset.forName("gbk"))) {
            String str;
            while (rs.next()) {
                str = rs.getString("Address_en") + "," + rs.getString("Address_cn") +
                        "," + rs.getString("Abbreviation");
                pw.println(str);
            }
        }
        Assertions.assertTrue(true);
    }

    @Test
    void testReadAirline() throws SQLException, IOException {
        String sql = "SELECT * FROM AirlineDate2";
        Statement statement = AccessJdbcUtils.createStatement(conn);
        ResultSet rs = statement.executeQuery(sql);
        try (PrintWriter pw = new PrintWriter("d:/tmp/Airline.csv", Charset.forName("gbk"))) {
            String str;
            while (rs.next()) {
                str = rs.getString("startCity") + "," + rs.getString("lastCity") +
                        "," + rs.getString("Company") + "," + rs.getString("AirlineCode") +
                        "," + rs.getString("StartDrome") + "," + rs.getString("ArriveDrome") +
                        "," + rs.getString("StartTime") + "," + rs.getString("ArriveTime") +
                        "," + rs.getString("Mode") + "," + rs.getString("AirlineStop") +
                        "," + rs.getString("Week");
                pw.println(str);
            }
        }
        Assertions.assertTrue(true);
    }

    /**
     * 测试创建表
     * */
    @Test
    void testCreateTable() throws SQLException, IOException {
        //这里同样支持mdb和accdb
        Database db = DatabaseBuilder.create(Database.FileFormat.V2000, new File("d:/tmp/new.mdb"));
        Table newTable;

        //刚才是创建文件，这里是在文件里创建表，字段名，字段类型
        newTable = new TableBuilder("Archives").addColumn(new ColumnBuilder("档案号").setSQLType(Types.VARCHAR))
                .addColumn(new ColumnBuilder("编制单位").setSQLType(Types.VARCHAR))
                .addColumn(new ColumnBuilder("案卷正题名").setSQLType(Types.VARCHAR))
                .addColumn(new ColumnBuilder("案卷题目长度").setSQLType(Types.INTEGER))
                .addColumn(new ColumnBuilder("档案盒规格").setSQLType(Types.VARCHAR))
                .addColumn(new ColumnBuilder("编制单位长度").setSQLType(Types.INTEGER))
                .toTable(db);
        //插入一条数据测试
        newTable.addRow("12", "foo", "212", 44, "323", 56);
        Assertions.assertTrue(true);
    }

    /**
     * 测试向表中插入值
     * */
    @Test
    void testInsert() {
        try {
            Database dbin = DatabaseBuilder.open(new File("d:/tmp/new.mdb"));
            Table table = dbin.getTable("test");
            table.addRow("1", 1, "2", "3");
        } catch (IOException e) {
            e.printStackTrace();
        }
        Assertions.assertTrue(true);
    }

}