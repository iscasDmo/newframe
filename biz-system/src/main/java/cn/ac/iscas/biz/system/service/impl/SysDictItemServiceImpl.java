package cn.ac.iscas.biz.system.service.impl;

import cn.ac.iscas.biz.system.mapper.SysDictItemMapper;
import cn.ac.iscas.biz.system.model.SysDictItem;
import cn.ac.iscas.biz.system.service.SysDictItemService;
import cn.ac.iscas.common.mybatis.table.service.TableDefinitionService;
import cn.ac.iscas.common.template.exception.BaseException;
import cn.ac.iscas.common.template.exception.ValidDataException;
import cn.ac.iscas.common.template.view.table.TableHeaderResponse;
import cn.ac.iscas.common.template.view.table.TableResponseData;
import cn.ac.iscas.common.template.view.table.TableSearchRequest;
import cn.ac.iscas.common.web.service.common.CacheService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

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
public class SysDictItemServiceImpl extends ServiceImpl<SysDictItemMapper, SysDictItem> implements SysDictItemService {
    private final TableDefinitionService tableDefinitionService;

    @Autowired
    private CacheService cacheService;

    @Override
    public TableHeaderResponse getHeader() throws BaseException {
        return tableDefinitionService.getTableHeader(SysDictItem.class, false);
    }

    @Override
    public TableResponseData<SysDictItem> getData(TableSearchRequest request, String dictType) throws ValidDataException {
        return tableDefinitionService.searchData(SysDictItem.class, request,
                null, "dict_data_type = '" + dictType + "'");
    }

    @Override
    public void add(SysDictItem dictItem) throws BaseException {
        tableDefinitionService.saveData(SysDictItem.class, dictItem);
    }

    @Override
    public void edit(SysDictItem dictItem) throws BaseException {
        tableDefinitionService.editData(SysDictItem.class, dictItem);
    }

    @Override
    public void deleteData(List<Integer> ids) {
        LambdaQueryWrapper<SysDictItem> delWrapper = Wrappers.lambdaQuery(SysDictItem.class)
                .in(SysDictItem::getId, ids);
        List<SysDictItem> dictItems = list(delWrapper);
        if (CollectionUtils.isNotEmpty(dictItems)) {
            remove(delWrapper);
            // 删除缓存
            dictItems.stream().map(SysDictItem::getDictDataType)
                    .forEach(type -> cacheService.evict("dict", type));
        }
    }

    @Override
    @Cacheable(value = "dict", key = "#dictType")
    public List<SysDictItem> getDictItem(String dictType) {
        LambdaQueryWrapper<SysDictItem> wrapper = Wrappers.lambdaQuery(SysDictItem.class)
                .eq(SysDictItem::getDictDataType, dictType);
        return list(wrapper);
    }
}
