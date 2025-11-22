package org.flywaydb.core.internal.database.dm;

import com.github.mengweijin.flyway.database.dm.DmDatabase;
import com.github.mengweijin.flyway.database.dm.DmParser;
import org.flywaydb.core.api.ResourceProvider;
import org.flywaydb.core.api.configuration.Configuration;
import org.flywaydb.core.internal.database.base.Database;
import org.flywaydb.core.internal.database.base.DatabaseType;
import org.flywaydb.core.internal.jdbc.JdbcConnectionFactory;
import org.flywaydb.core.internal.jdbc.StatementInterceptor;
import org.flywaydb.core.internal.parser.Parser;
import org.flywaydb.core.internal.parser.ParsingContext;

import java.sql.Connection;
import java.sql.Types;
import java.util.regex.Pattern;

/**
 * @author zhuquanwen
 * @version 1.0
 * @date 2024/1/4 16:29
 */
public class DmDatabaseType extends DatabaseType {
    private static final Pattern USERNAME_PASSWORD_PATTERN = Pattern.compile("^jdbc:dm:[a-zA-Z0-9#_$]+/([a-zA-Z0-9#_$]+)@.*");

    public DmDatabaseType() {}

    @Override
    public String getName() {
        return "DM";
    }

    @Override
    public int getNullType() {
        return Types.VARCHAR;
    }

    @Override
    public boolean handlesJDBCUrl(String url) {
        return url.startsWith("jdbc:dm");
    }

    @Override
    public String getDriverClass(String url, ClassLoader classLoader) {
        return "dm.jdbc.driver.DmDriver";
    }

    @Override
    public boolean handlesDatabaseProductNameAndVersion(String databaseProductName, String databaseProductVersion, Connection connection) {
        return databaseProductName.startsWith("DM");
    }

    @Override
    public Database createDatabase(Configuration configuration, JdbcConnectionFactory jdbcConnectionFactory, StatementInterceptor statementInterceptor) {
        return new DmDatabase(configuration, jdbcConnectionFactory, statementInterceptor);
    }

    @Override
    public Parser createParser(Configuration configuration, ResourceProvider resourceProvider, ParsingContext parsingContext) {
        return new DmParser(configuration, parsingContext);
    }


//    public Pattern getJDBCCredentialsPattern() {
//        return USERNAME_PASSWORD_PATTERN;
//    }


//    public boolean handlesDatabaseProductNameAndVersion(String databaseProductName, String databaseProductVersion, Connection connection) {
//        return databaseProductName.startsWith("DM");
//    }
//
//    public Database<DmConnection> createDatabase(Configuration configuration, JdbcConnectionFactory jdbcConnectionFactory, StatementInterceptor statementInterceptor) {
//        return new DmDatabase(configuration, jdbcConnectionFactory, statementInterceptor);
//    }
//
//    public Parser createParser(Configuration configuration, ResourceProvider resourceProvider, ParsingContext parsingContext) {
//        return new DmParser(configuration, parsingContext);
//    }
//
//    public SqlScriptExecutorFactory createSqlScriptExecutorFactory(JdbcConnectionFactory jdbcConnectionFactory, CallbackExecutor callbackExecutor, StatementInterceptor statementInterceptor) {
//        return (connection, undo, batch, outputQueryResults) -> {
//            return new DmSqlScriptExecutor(new JdbcTemplate(connection, this), callbackExecutor, undo, batch, outputQueryResults, statementInterceptor);
//        };
//    }

}
