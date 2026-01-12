package cn.wangbin.boot.module.iot.service.collectordevice;

import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceRuntimePageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceRuntimeSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceRuntimeDO;
import cn.wangbin.boot.module.iot.dal.mysql.collectordevice.CollectorDeviceRuntimeMapper;
import cn.wangbin.boot.module.iot.enums.ErrorCodeConstants;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.List;

import static cn.wangbin.boot.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 采集设备运行态表 Service 实现类
 *
 * @author system
 */
@Service
@Validated
@Transactional(rollbackFor = Exception.class)
public class CollectorDeviceRuntimeServiceImpl implements CollectorDeviceRuntimeService {

    @Resource
    private CollectorDeviceRuntimeMapper runtimeMapper;

    @Override
    public Long createRuntime(CollectorDeviceRuntimeSaveReqVO saveReqVO) {
        // 1. 校验设备ID唯一性（一个设备只能有一条运行态记录）
        validateDeviceIdUnique(saveReqVO.getDeviceId(), null);
        
        // 2. 插入数据
        CollectorDeviceRuntimeDO runtime = BeanUtils.toBean(saveReqVO, CollectorDeviceRuntimeDO.class);
        runtimeMapper.insert(runtime);
        
        // 3. 返回编号
        return runtime.getId();
    }

    @Override
    public void updateRuntime(CollectorDeviceRuntimeSaveReqVO saveReqVO) {
        // 1. 校验存在
        CollectorDeviceRuntimeDO existingRuntime = validateRuntimeExists(saveReqVO.getId());
        
        // 2. 校验设备ID唯一性
        validateDeviceIdUnique(saveReqVO.getDeviceId(), saveReqVO.getId());
        
        // 3. 更新数据
        CollectorDeviceRuntimeDO updateObj = BeanUtils.toBean(saveReqVO, CollectorDeviceRuntimeDO.class);
        runtimeMapper.updateById(updateObj);
    }

    @Override
    public void deleteRuntime(Long id) {
        // 1. 校验存在
        validateRuntimeExists(id);
        
        // 2. 删除数据
        runtimeMapper.deleteById(id);
    }

    @Override
    public CollectorDeviceRuntimeDO getRuntime(Long id) {
        return runtimeMapper.selectById(id);
    }

    @Override
    public List<CollectorDeviceRuntimeDO> getRuntimeList(Collection<Long> ids) {
        return runtimeMapper.selectByIds(ids);
    }

    @Override
    public PageResult<CollectorDeviceRuntimeDO> getRuntimePage(CollectorDeviceRuntimePageReqVO pageReqVO) {
        return runtimeMapper.selectPage(pageReqVO);
    }

    @Override
    public CollectorDeviceRuntimeDO getRuntimeByDeviceId(Long deviceId) {
        return runtimeMapper.selectByDeviceId(deviceId);
    }

    @Override
    public List<CollectorDeviceRuntimeDO> getRuntimeListByDeviceIds(Collection<Long> deviceIds) {
        return runtimeMapper.selectByDeviceIds(deviceIds);
    }

    @Override
    public List<CollectorDeviceRuntimeDO> getRuntimeListByOnline(Boolean online) {
        return runtimeMapper.selectByOnline(online);
    }

    /**
     * 校验采集设备运行态是否存在
     */
    private CollectorDeviceRuntimeDO validateRuntimeExists(Long id) {
        CollectorDeviceRuntimeDO runtime = runtimeMapper.selectById(id);
        if (runtime == null) {
            throw exception(ErrorCodeConstants.RUNTIME_NOT_EXISTS);
        }
        return runtime;
    }

    /**
     * 校验设备ID唯一性
     */
    private void validateDeviceIdUnique(Long deviceId, Long excludeId) {
        if (deviceId == null) {
            return;
        }
        CollectorDeviceRuntimeDO existingRuntime = runtimeMapper.selectByDeviceId(deviceId);
        if (existingRuntime != null && !existingRuntime.getId().equals(excludeId)) {
            throw exception(ErrorCodeConstants.RUNTIME_DEVICE_ID_EXISTS);
        }
    }

}