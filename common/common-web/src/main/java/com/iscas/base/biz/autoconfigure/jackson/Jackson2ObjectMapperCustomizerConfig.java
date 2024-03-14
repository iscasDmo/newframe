package com.iscas.base.biz.autoconfigure.jackson;

import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;

import java.time.format.DateTimeFormatter;


/**
 * @author zhuquanwen
 */
@SuppressWarnings("unused")
@AutoConfiguration
public class Jackson2ObjectMapperCustomizerConfig {
    private static final String DATE_TIME_FORMAT = "yyyy-MM-dd HH:mm:ss";
    private static final String DATE_FORMAT = "yyyy-MM-dd";

    @Bean
    public Jackson2ObjectMapperBuilderCustomizer jsonCustomizer() {
        return builder -> {
            // 设置时间格式化样式
            builder.simpleDateFormat(DATE_TIME_FORMAT);

            // LocalDate和LocalDateTime的序列化和反序列化时间格式化样式
            builder.serializers(new LocalDateTimeSerializer(DateTimeFormatter.ofPattern(DATE_TIME_FORMAT)));
            builder.serializers(new LocalDateSerializer(DateTimeFormatter.ofPattern(DATE_FORMAT)));
            builder.deserializers(new LocalDateTimeDeserializer(DateTimeFormatter.ofPattern(DATE_TIME_FORMAT)));
            builder.deserializers(new LocalDateDeserializer(DateTimeFormatter.ofPattern(DATE_FORMAT)));
            //使用枚举中的toString方法返回前端，暂不启动，建议使用@JsonValue
//            builder.featuresToEnable(SerializationFeature.WRITE_ENUMS_USING_TO_STRING);

            // 处理Mybatis懒加载后Jackson序列化报错的问题
            builder.failOnEmptyBeans(false);
        };
    }
}
