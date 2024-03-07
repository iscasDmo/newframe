package com.iscas.biz.util;

import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.*;
import com.baomidou.mybatisplus.generator.config.rules.DbColumnType;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;

import java.sql.Types;
import java.util.Collections;

/**
 * mybatis代码生成器
 *
 * @author zhuquanwen
 * @version 1.0
 * @date 2018/9/26 16:59
 * @since jdk1.8
 */
@SuppressWarnings("unused")

public class MybatisPlusGeneratorHelper {
    public static void main(String[] args) {
        generator();
    }

    public static void generator() {
        FastAutoGenerator.create("jdbc:mysql://172.16.10.101:3306/newframe?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Shanghai&useSSL=false&autoReconnect=true&autoReconnectForPools=true&connectTimeout=30000&socketTimeout=60000&allowMultiQueries=true&rewriteBatchedStatements=true&allowPublicKeyRetrieval=true",
                        "root", "root")
                .globalConfig(builder -> {
                    builder.author("iscas") // 设置作者
                            .enableSwagger() // 开启 swagger 模式
                            .outputDir("D:/tmp/mp"); // 指定输出目录
                })
                .dataSourceConfig(builder -> builder.typeConvertHandler((globalConfig, typeRegistry, metaInfo) -> {
                    int typeCode = metaInfo.getJdbcType().TYPE_CODE;
                    if (typeCode == Types.SMALLINT) {
                        // 自定义类型转换
                        return DbColumnType.INTEGER;
                    }
                    return typeRegistry.getColumnType(metaInfo);

                }))
                .packageConfig(builder -> {
                    builder.parent("com.iscas.mp.samples.generator") // 设置父包名
                            .moduleName("system") // 设置父包模块名
                            .pathInfo(Collections.singletonMap(OutputFile.xml, "D:/tmp/mp")); // 设置mapperXml生成路径
                })
                .strategyConfig(builder -> {
                    builder.addInclude("test_yy") // 设置需要生成的表名
                            .addTablePrefix("t_", "c_"); // 设置过滤表前缀
                })
                .templateEngine(new FreemarkerTemplateEngine()) // 使用Freemarker引擎模板，默认的是Velocity引擎模板
                .execute();
    }

//    public void generator() {
//        AutoGenerator mpg = new AutoGenerator();
//        GlobalConfig config = new GlobalConfig();
//        DataSourceConfig dataSourceConfig = new DataSourceConfig();
//        dataSourceConfig.setDbType(DbType.MYSQL)
//                .setUrl(dbUrl)
//                .setUsername(username)
//                .setPassword(password)
//                .setDriverName(driverClassName);
//        StrategyConfig strategyConfig = new StrategyConfig();
//        strategyConfig
//                .setCapitalMode(true)
//                .setEntityLombokModel(true)
////                .setDbColumnUnderline(true)
//                .setNaming(NamingStrategy.underline_to_camel);
//        config.setActiveRecord(false)
//                .setEnableCache(false)
////                .setAuthor("zhuquanwen")
//                // 这里就直接输出到项目里面，不用再复制进来
//                .setOutputDir(parentPath)
//                .setFileOverride(true)
//                .setServiceName("%sService");
//        new AutoGenerator().setGlobalConfig(config)
//                .setDataSource(dataSourceConfig)
//                .setStrategy(strategyConfig)
//                .setPackageInfo(
//                        new PackageConfig()
//                                .setParent(parentPackageName)
//                                .setController("controller")
//                                .setEntity("model")
//                ).execute();
//    }

}
