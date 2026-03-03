package cn.ac.iscas.biz.system.service.impl;

import cn.ac.iscas.biz.system.mapper.SysParamMapper;
import cn.ac.iscas.biz.system.model.SysParam;
import cn.ac.iscas.biz.system.service.SysParamService;
import cn.ac.iscas.common.mybatis.table.service.TableDefinitionService;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponseData;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import cn.ac.iscas.common.web.service.common.CacheService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author zhuquanwen
 * @since 2026-03-03
 */
@Service
@RequiredArgsConstructor
public class SysParamServiceImpl extends ServiceImpl<SysParamMapper, SysParam> implements SysParamService {
    private final TableDefinitionService tableDefinitionService;

    @Autowired
    private CacheService cacheService;

    @Override
    public TableHeaderResponse getHeader() throws BaseException {
        return tableDefinitionService.getTableHeader(SysParam.class, false);
    }

    @Override
    public TableResponseData<SysParam> getData(TableSearchRequest request) throws ValidDataException {
        return tableDefinitionService.searchData(SysParam.class, request, null, null);
    }

    @Override
    public void insert(SysParam param) throws BaseException {
        tableDefinitionService.saveData(SysParam.class, param);
    }

    @Override
    public void edit(SysParam param) throws BaseException {
        tableDefinitionService.editData(SysParam.class, param);
    }

    @Override
    public void batchDelete(List<Integer> ids) {
        LambdaQueryWrapper<SysParam> deleteWrapper = Wrappers.lambdaQuery(SysParam.class)
                .in(SysParam::getId, ids)
                //系统类的参数不允许删除
                .ne(SysParam::getParamType, "系统类");
        List<SysParam> deleteSysParams = list(deleteWrapper);
        // 删除
        remove(deleteWrapper);
        // 清除缓存
        deleteSysParams.stream().map(SysParam::getParamKey)
                .forEach(paramKey -> cacheService.evict("param", paramKey));
    }

    @Override
    @Cacheable(value = "param", key = "#paramKey", condition = "#result!=\"\"")
    public String getParamValue(String paramKey) {
        LambdaQueryWrapper<SysParam> wrapper = Wrappers.lambdaQuery(SysParam.class)
                .eq(SysParam::getParamKey, paramKey);
        SysParam param = this.getOne(wrapper);
        return Optional.ofNullable(param).map(SysParam::getParamValue).orElse("");
    }
}
