package cn.ac.iscas.common.poi.tools;

/**
 * @author zhuquanwen
 * @date 2021/6/2 19:46
 */
@FunctionalInterface
public interface FlowExcelDataProducer {

    /**
     * supply
     *
     * @param times     当前调用次数
     * @param sheetName sheet页名
     * @return cn.ac.iscas.dmo.common.tools.office.excel.ExcelUtils.ExcelResult
     * @date 2022/4/18
     */
    @SuppressWarnings("rawtypes")
    ExcelUtils.ExcelResult supply(int times, String sheetName);
}
