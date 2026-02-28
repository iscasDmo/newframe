# 工程使用说明 
---

# 使用说明

## 1.多数据源切换

`application.yml`中通过spring.datasource.dynamic.datasource.xxx 各个配置指定各组数据源配置，
同时将数据源的IP、端口、schema等信息提取至db.config.xxx中，方便部署时统一改配置。
`spring.datasource.dynamic.primary`指定默认数据源。
可参考`cn.ac.iscas.common.mybatis.test`中的测试查看多数据源切换的使用方法。

### 1.1 注解方式切换数据源
在需要切换数据源的方法上添加`@Ds`注解，指定数据源名称即可。

### 1.2 配置文件方式切换数据源
在`application.yml`中配置`db.config.db1.packages`属性，指定数据源1的包名。

### 1.3 代码中切换数据源
在代码中调用`DynamicDataSourceContextHolder.push(dsName)`方法，指定数据源名称即可。

## 2.多数据源本地事务管理
单独一个数据源事务添加`@Transactional`注解。

在需要开启事务的方法上添加`@DsTransactional`注解。

更复杂的事务需集成seata进行管理,暂未集成。


版本更新日志
===================================================

- 3.2.0-20241223-1

  - 1、 [新增]springboot升级至3.4.1
  - 2、 [新增]新增SystemTools、JwtSdkUtils、OfdUtils工具类
  - 3、 [新增]新增common-clamav-tools模块
  - 4、 [新增]新增common-rules-tools模块，添加QlExpression、Aviator、drools规则引擎工具类
  - 5、 [优化]升级common-docker-tools模块的依赖版本
  - 6、 [优化]升级common-etcd-tools模块的依赖版本
  - 7、 [优化]升级common-harbor-tools模块的依赖版本
  - 8、 [优化]ZipUtils工具类中各个方法添加压缩文件名编码方式参数
  - 9、 [优化]templet模块中优化各个实体的构建方式
  - 10、[优化]重构ApiSignUtils，工具类名修改为SingApiUtils
  - 11、[修复]修复springboot3.x以后socketIo不可用的BUG
  - 12、[修复]修复redis工具类中的BUG
  - 13、[修复]修复TableDefinitionService工具类中的BUG
  - 14、[移除]删除pageHelper(可使用mybatis-plus的分页插件)
  - 15、[移除]暂时移除knife4j(兼容问题)

-----------------------------------------------

