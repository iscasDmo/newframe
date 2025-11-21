package cn.ac.iscas.common.poi.tools.easyexcel.read;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.Data;

import java.util.Date;

/**
 *
 * @author zhuquanwen
 * @date 2021/1/24 10:24
 * 
 */
@Data
public class EasyExcelNameDemoVO {
    @ExcelProperty("字符串")
    private String str;
    @ExcelProperty("日期")
    private Date date;
    @ExcelProperty("数字")
    private double d;

}
