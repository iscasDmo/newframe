package cn.ac.iscas.biz.system.service.impl;

import cn.ac.iscas.biz.system.mapper.SysDictItemMapper;
import cn.ac.iscas.biz.system.mapper.SysDictTypeMapper;
import cn.ac.iscas.biz.system.model.SysDictItem;
import cn.ac.iscas.biz.system.model.SysDictType;
import cn.ac.iscas.biz.system.service.SysDictTypeService;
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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.Serializable;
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
public class SysDictTypeServiceImpl extends ServiceImpl<SysDictTypeMapper, SysDictType> implements SysDictTypeService {
    private final TableDefinitionService tableDefinitionService;

    @Autowired
    private CacheService cacheService;

    @Autowired
    private SysDictItemMapper dictItemMapper;

    @Override
    public TableHeaderResponse getHeader() throws BaseException {
        return tableDefinitionService.getTableHeader(SysDictType.class, false);
    }

    @Override
    public TableResponseData<SysDictType> getData(TableSearchRequest request) throws ValidDataException {
        return tableDefinitionService.searchData(SysDictType.class, request, null, null);
    }

    @Override
    public void saveData(SysDictType dictType) throws BaseException {
        tableDefinitionService.saveData(SysDictType.class, dictType);
    }

    @Override
    public void editData(SysDictType dictType) throws BaseException {
        tableDefinitionService.editData(SysDictType.class, dictType);
    }

    @Override
    @Transactional(rollbackFor = BaseException.class)
    public void deleteByIds(List<Integer> ids) {
        // 先删除字典数据
        LambdaQueryWrapper<SysDictType> delWrapper = Wrappers.lambdaQuery(SysDictType.class)
                .in(SysDictType::getId, ids)
                .ne(SysDictType::getDictType, "系统类");
        List<SysDictType> dictTypes = list(delWrapper);
        remove(delWrapper);
        List<String> types = dictTypes.stream().map(SysDictType::getDictType).toList();
        if (CollectionUtils.isNotEmpty(types)) {
            // 删除对应的字典值
            LambdaQueryWrapper<SysDictItem> delItemWrapper = Wrappers.lambdaQuery(SysDictItem.class)
                    .in(SysDictItem::getDictDataType, types);
            dictItemMapper.delete(delItemWrapper);
            // 清除缓存
            types.forEach(type -> cacheService.evict("dict", type));
        }
    }
}
