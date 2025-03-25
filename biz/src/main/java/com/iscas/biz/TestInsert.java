package com.iscas.biz;

import java.sql.*;
import java.util.Random;
import java.util.UUID;

/**
 *
 * @version 1.0
 * @author zhuquanwen
 * @date 2025/2/24 15:59
 */

public class TestInsert {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        String url = "jdbc:dm://172.16.10.161:5236";
        Class.forName("dm.jdbc.driver.DmDriver");
        Connection conn = DriverManager.getConnection(url, "SYSDBA", "SYSDBA");
        String politSql = "SELECT * FROM FLIGHT_TRAINING.POLIT";
        Statement statement = conn.createStatement();
        ResultSet resultSet = statement.executeQuery(politSql);
        Random r = new Random();
        while (resultSet.next()) {
            String id = resultSet.getString("ID");
            String name = resultSet.getString("NAME");
            String sex = resultSet.getString("SEX");
            Integer age = resultSet.getInt("AGE");
            String unit = resultSet.getString("UNIT");
            Integer duration = resultSet.getInt("DURATION");
            String trainingSql = "SELECT * FROM FLIGHT_TRAINING.TRAINING WHERE polit_id = '" + id + "'";
            Statement statement1 = conn.createStatement();
            ResultSet resultSet1 = statement1.executeQuery(trainingSql);
            while (resultSet1.next()) {
                String insertSql = "INSERT INTO FLIGHT_TRAINING.POLIT_TRAINING_PORTRAIT VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
                PreparedStatement preparedStatement = conn.prepareStatement(insertSql);
                // ID
                preparedStatement.setString(1, UUID.randomUUID().toString());
                // POLIT_ID
                preparedStatement.setString(2, id);
                // NAME
                preparedStatement.setString(3, name);
                // SEX
                preparedStatement.setString(4, sex);
                // AGE
                preparedStatement.setInt(5, age);
                // UNIT
                preparedStatement.setString(6, unit);
                // TRAINING_ID
                preparedStatement.setString(7, resultSet1.getString("ID"));
                // TIME
                preparedStatement.setTimestamp(8, resultSet1.getTimestamp("TIME"));
                // TECHNICAL
                int tech = 6 + r.nextInt(5);
                tech = r.nextInt(2) == 0 ? 8 + r.nextInt(2) : tech;
                preparedStatement.setInt(9, tech);
                // ENV_ADAPTABILITY
                int env = 6 + r.nextInt(5);
                env = r.nextInt(2) == 0 ? 8 + r.nextInt(2) : env;
                preparedStatement.setInt(10, env);
                // DECISION TODO
                int decision = 6 + r.nextInt(5);
                decision = r.nextInt(2) == 0? 8 + r.nextInt(2) : decision;
                preparedStatement.setInt(11, decision);
                // PSYCHOLOGICAL
                int psy = 6 + r.nextInt(5);
                psy = r.nextInt(2) == 0? 8 + r.nextInt(2) : psy;
                preparedStatement.setInt(12, psy);
                // AIRCRAFT_TYPE
                preparedStatement.setString(13, resultSet1.getString("AIRCRAFT_TYPE"));
                // LANDING_SPEED
                preparedStatement.setDouble(14, resultSet1.getDouble("LANDING_SPEED"));
                // DOWNWARD_ANGLE
                preparedStatement.setDouble(15, resultSet1.getDouble("DOWNWARD_ANGLE"));
                // GROUDING_POINT_LOCATION
                preparedStatement.setDouble(16, resultSet1.getDouble("GROUDING_POINT_LOCATION"));
                // PITCH_ANGLE
                preparedStatement.setDouble(17, resultSet1.getDouble("PITCH_ANGLE"));
                // LANDING_ROLL_ANGLE
                preparedStatement.setDouble(18, resultSet1.getDouble("LANDING_ROLL_ANGLE"));
                // LEVELING_HEIGHT
                preparedStatement.setDouble(19, resultSet1.getDouble("LEVELING_HEIGHT"));
                // GROUNDING_LOAD
                preparedStatement.setDouble(20, resultSet1.getDouble("GROUNDING_LOAD"));
                // WIND_SPEED
                preparedStatement.setDouble(21, resultSet1.getDouble("WIND_SPEED"));
                // WIND_DIRECTION
                preparedStatement.setDouble(22, resultSet1.getDouble("WIND_DIRECTION"));
                // VISIBILITY
                preparedStatement.setDouble(23, resultSet1.getDouble("VISIBILITY"));
                // SPLINT_CONDITION
                preparedStatement.setString(24, resultSet1.getString("SPLINT_CONDITION"));
                // WEATHER
                preparedStatement.setString(25, resultSet1.getString("WEATHER"));
                // ERROR_COUNT
                int i = r.nextInt(6);
                int x = i == 0 ? 0 : 1;
                preparedStatement.setInt(26, x);
                // DECISION_DURATION
                if (x > 0) {
                    int decisionDuration = 200 + r.nextInt(2000);
                }
                preparedStatement.setInt(27, x);
                // CORRECTION_EFFECT
                preparedStatement.setInt(28, 1);
                // GO_AROUND
                preparedStatement.setString(29, "否");
                // DURATION
                preparedStatement.setDouble(30, 3 + r.nextInt(5));
                preparedStatement.executeUpdate();
                preparedStatement.close();
            }
            resultSet1.close();
        }
        resultSet.close();
    }
}
