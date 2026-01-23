package cn.wangbin.boot.module.iot.service.collectordevice;

import cn.hutool.core.util.StrUtil;
import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDevicePageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceDO;
import cn.wangbin.boot.module.iot.dal.mysql.collectordevice.CollectorDeviceMapper;
import cn.wangbin.boot.module.iot.enums.ErrorCodeConstants;
import jakarta.annotation.Resource;
import oracle.sql.BOOLEAN;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.List;

import static cn.wangbin.boot.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 采集设备主表 Service 实现类
 *
 * @author system
 */
@Service
@Validated
@Transactional(rollbackFor = Exception.class)
public class CollectorDeviceServiceImpl implements CollectorDeviceService {

    @Resource
    private CollectorDeviceMapper deviceMapper;

    @Override
    public Long createDevice(CollectorDeviceSaveReqVO saveReqVO) {
        // 1. 校验设备编码唯一性
        validateDeviceCodeUnique(saveReqVO.getDeviceCode(), null);
        
        // 2. 插入数据
        CollectorDeviceDO device = BeanUtils.toBean(saveReqVO, CollectorDeviceDO.class);
        deviceMapper.insert(device);
        
        // 3. 返回编号
        return device.getId();
    }

    @Override
    public void updateDevice(CollectorDeviceSaveReqVO saveReqVO) {
        // 1. 校验存在
        CollectorDeviceDO existingDevice = validateDeviceExists(saveReqVO.getId());
        
        // 2. 校验设备编码唯一性
        validateDeviceCodeUnique(saveReqVO.getDeviceCode(), saveReqVO.getId());
        
        // 3. 更新数据
        CollectorDeviceDO updateObj = BeanUtils.toBean(saveReqVO, CollectorDeviceDO.class);
        deviceMapper.updateById(updateObj);
    }

    @Override
    public void deleteDevice(Long id) {
        // 1. 校验存在
        validateDeviceExists(id);
        
        // 2. 删除数据
        deviceMapper.deleteById(id);
    }

    @Override
    public CollectorDeviceDO getDevice(Long id) {
        return deviceMapper.selectById(id);
    }

    @Override
    public List<CollectorDeviceDO> getDeviceList(Collection<Long> ids) {
        return deviceMapper.selectByIds(ids);
    }

    @Override
    public List<CollectorDeviceDO> getDeviceList(String serviceId) {
        return deviceMapper.selectList(new LambdaQueryWrapperX<CollectorDeviceDO>()
                .eqIfPresent(CollectorDeviceDO::getEnabled, true)
                );
    }

    @Override
    public PageResult<CollectorDeviceDO> getDevicePage(CollectorDevicePageReqVO pageReqVO) {
        return deviceMapper.selectPage(pageReqVO);
    }

    @Override
    public CollectorDeviceDO getDeviceByDeviceCode(String deviceCode) {
        return deviceMapper.selectByDeviceCode(deviceCode);
    }

    @Override
    public List<CollectorDeviceDO> getDeviceListByGroupId(Long groupId) {
        return deviceMapper.selectByGroupId(groupId);
    }

    @Override
    public List<CollectorDeviceDO> getDeviceListByProtocolType(String protocolType) {
        return deviceMapper.selectByProtocolType(protocolType);
    }

    /**
     * 校验采集设备是否存在
     */
    private CollectorDeviceDO validateDeviceExists(Long id) {
        CollectorDeviceDO device = deviceMapper.selectById(id);
        if (device == null) {
            throw exception(ErrorCodeConstants.DEVICE_NOT_EXISTS);
        }
        return device;
    }

    /**
     * 校验设备编码唯一性
     */
    private void validateDeviceCodeUnique(String deviceCode, Long excludeId) {
        if (StrUtil.isBlank(deviceCode)) {
            return;
        }
        CollectorDeviceDO existingDevice = deviceMapper.selectByDeviceCode(deviceCode);
        if (existingDevice != null && !existingDevice.getId().equals(excludeId)) {
            throw exception(ErrorCodeConstants.DEVICE_NAME_EXISTS);
        }
    }

}