package cn.ac.iscas.common.poi.tools.easyexcel.write;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Date;

/**
 *
 * @author zhuquanwen
 * @date 2021/1/24 12:09
 * 
 */
@Data
@AllArgsConstructor
public class EasyExcelDemoData {
    @ExcelProperty(value = "字符串", index = 0)
    private String str;
    @ExcelProperty(value = "日期", index = 1)
    private Date date;
    @ExcelProperty(value = "数值", index = 2)
    private double d;
    private String toIgnore;
}
