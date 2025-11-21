package cn.ac.iscas.common.poi.tools.easyexcel.read;

import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.event.AnalysisEventListener;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;

/**
 *
 * @author zhuquanwen
 * @date 2021/1/24 10:30
 * 
 */
@Slf4j
public class EasyExcelNoneModelListener extends AnalysisEventListener<Map> {
    private List<Map> list;

    public EasyExcelNoneModelListener(List<Map> list) {
        this.list = list;
    }

    @Override
    public void invoke(Map data, AnalysisContext context) {
        list.add(data);
    }

    @Override
    public void doAfterAllAnalysed(AnalysisContext context) {
        log.info("=====解析完成======");
    }

    @Override
    public void invokeHeadMap(Map<Integer, String> headMap, AnalysisContext context) {
        log.info("解析到一条头数据:{}", headMap.toString());
    }
}
