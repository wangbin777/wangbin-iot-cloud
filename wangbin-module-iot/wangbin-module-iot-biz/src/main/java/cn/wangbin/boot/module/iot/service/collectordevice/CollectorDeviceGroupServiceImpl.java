package cn.wangbin.boot.module.iot.service.collectordevice;

import cn.hutool.core.util.StrUtil;
import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceGroupPageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceGroupSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceGroupDO;
import cn.wangbin.boot.module.iot.dal.mysql.collectordevice.CollectorDeviceGroupMapper;
import cn.wangbin.boot.module.iot.enums.ErrorCodeConstants;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.List;

import static cn.wangbin.boot.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 采集设备分组 Service 实现类
 *
 * @author system
 */
@Service
@Validated
@Transactional(rollbackFor = Exception.class)
public class CollectorDeviceGroupServiceImpl implements CollectorDeviceGroupService {

    @Resource
    private CollectorDeviceGroupMapper deviceGroupMapper;

    @Override
    public Long createDeviceGroup(CollectorDeviceGroupSaveReqVO saveReqVO) {
        // 1. 校验分组编码唯一性
        validateGroupCodeUnique(saveReqVO.getGroupCode(), null);
        
        // 2. 插入数据
        CollectorDeviceGroupDO deviceGroup = BeanUtils.toBean(saveReqVO, CollectorDeviceGroupDO.class);
        deviceGroupMapper.insert(deviceGroup);
        
        // 3. 返回编号
        return deviceGroup.getId();
    }

    @Override
    public void updateDeviceGroup(CollectorDeviceGroupSaveReqVO saveReqVO) {
        // 1. 校验存在
        CollectorDeviceGroupDO existingGroup = validateDeviceGroupExists(saveReqVO.getId());
        
        // 2. 校验分组编码唯一性
        validateGroupCodeUnique(saveReqVO.getGroupCode(), saveReqVO.getId());
        
        // 3. 更新数据
        CollectorDeviceGroupDO updateObj = BeanUtils.toBean(saveReqVO, CollectorDeviceGroupDO.class);
        deviceGroupMapper.updateById(updateObj);
    }

    @Override
    public void deleteDeviceGroup(Long id) {
        // 1. 校验存在
        validateDeviceGroupExists(id);
        
        // 2. 删除数据
        deviceGroupMapper.deleteById(id);
    }

    @Override
    public CollectorDeviceGroupDO getDeviceGroup(Long id) {
        return deviceGroupMapper.selectById(id);
    }

    @Override
    public List<CollectorDeviceGroupDO> getDeviceGroupList(Collection<Long> ids) {
        return deviceGroupMapper.selectByIds(ids);
    }

    @Override
    public PageResult<CollectorDeviceGroupDO> getDeviceGroupPage(CollectorDeviceGroupPageReqVO pageReqVO) {
        return deviceGroupMapper.selectPage(pageReqVO);
    }

    @Override
    public CollectorDeviceGroupDO getDeviceGroupByGroupCode(String groupCode) {
        return deviceGroupMapper.selectByGroupCode(groupCode);
    }

    @Override
    public List<CollectorDeviceGroupDO> getDeviceGroupListByParentId(Long parentId) {
        return deviceGroupMapper.selectByParentId(parentId);
    }

    /**
     * 校验采集设备分组是否存在
     */
    private CollectorDeviceGroupDO validateDeviceGroupExists(Long id) {
        CollectorDeviceGroupDO deviceGroup = deviceGroupMapper.selectById(id);
        if (deviceGroup == null) {
            throw exception(ErrorCodeConstants.DEVICE_GROUP_NOT_EXISTS);
        }
        return deviceGroup;
    }

    /**
     * 校验分组编码唯一性
     */
    private void validateGroupCodeUnique(String groupCode, Long excludeId) {
        if (StrUtil.isBlank(groupCode)) {
            return;
        }
        CollectorDeviceGroupDO existingGroup = deviceGroupMapper.selectByGroupCode(groupCode);
        if (existingGroup != null && !existingGroup.getId().equals(excludeId)) {
            throw exception(ErrorCodeConstants.DEVICE_GROUP_CODE_EXISTS);
        }
    }

}