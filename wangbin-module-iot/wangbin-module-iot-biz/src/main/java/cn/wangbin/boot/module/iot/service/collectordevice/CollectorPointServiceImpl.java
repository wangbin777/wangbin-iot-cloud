package cn.wangbin.boot.module.iot.service.collectordevice;

import cn.hutool.core.util.StrUtil;
import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorPointPageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorPointSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorPointDO;
import cn.wangbin.boot.module.iot.dal.mysql.collectordevice.CollectorPointMapper;
import cn.wangbin.boot.module.iot.enums.ErrorCodeConstants;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.List;

import static cn.wangbin.boot.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 采集点位配置表 Service 实现类
 *
 * @author system
 */
@Service
@Validated
@Transactional(rollbackFor = Exception.class)
public class CollectorPointServiceImpl implements CollectorPointService {

    @Resource
    private CollectorPointMapper pointMapper;

    @Override
    public Long createPoint(CollectorPointSaveReqVO saveReqVO) {
        // 1. 校验点位ID唯一性（设备内唯一）
        validatePointIdUnique(saveReqVO.getDeviceId(), saveReqVO.getPointId(), null);
        
        // 2. 插入数据
        CollectorPointDO point = BeanUtils.toBean(saveReqVO, CollectorPointDO.class);
        pointMapper.insert(point);
        
        // 3. 返回编号
        return point.getId();
    }

    @Override
    public void updatePoint(CollectorPointSaveReqVO saveReqVO) {
        // 1. 校验存在
        CollectorPointDO existingPoint = validatePointExists(saveReqVO.getId());
        
        // 2. 校验点位ID唯一性
        validatePointIdUnique(saveReqVO.getDeviceId(), saveReqVO.getPointId(), saveReqVO.getId());
        
        // 3. 更新数据
        CollectorPointDO updateObj = BeanUtils.toBean(saveReqVO, CollectorPointDO.class);
        pointMapper.updateById(updateObj);
    }

    @Override
    public void deletePoint(Long id) {
        // 1. 校验存在
        validatePointExists(id);
        
        // 2. 删除数据
        pointMapper.deleteById(id);
    }

    @Override
    public CollectorPointDO getPoint(Long id) {
        return pointMapper.selectById(id);
    }

    @Override
    public List<CollectorPointDO> getPointList(Collection<Long> ids) {
        return pointMapper.selectByIds(ids);
    }

    @Override
    public PageResult<CollectorPointDO> getPointPage(CollectorPointPageReqVO pageReqVO) {
        return pointMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CollectorPointDO> getPointListByDeviceId(String deviceId) {
        return pointMapper.selectByDeviceId(deviceId);
    }

    @Override
    public CollectorPointDO getPointByPointId(String pointId) {
        return pointMapper.selectByPointId(pointId);
    }

    @Override
    public CollectorPointDO getPointByDeviceIdAndPointId(String deviceId, String pointId) {
        return pointMapper.selectByDeviceIdAndPointId(deviceId, pointId);
    }

    @Override
    public List<CollectorPointDO> getPointListByDeviceIds(Collection<String> deviceIds) {
        return pointMapper.selectByDeviceIds(deviceIds);
    }

    @Override
    public List<CollectorPointDO> getPointListByStatus(Integer status) {
        return pointMapper.selectByStatus(status);
    }

    @Override
    public List<CollectorPointDO> getPointListByDataType(String dataType) {
        return pointMapper.selectByDataType(dataType);
    }

    @Override
    public List<CollectorPointDO> getPointListByReadWrite(String readWrite) {
        return pointMapper.selectByReadWrite(readWrite);
    }

    /**
     * 校验采集点位配置是否存在
     */
    private CollectorPointDO validatePointExists(Long id) {
        CollectorPointDO point = pointMapper.selectById(id);
        if (point == null) {
            throw exception(ErrorCodeConstants.POINT_NOT_EXISTS);
        }
        return point;
    }

    /**
     * 校验点位ID唯一性（设备内唯一）
     */
    private void validatePointIdUnique(String deviceId, String pointId, Long excludeId) {
        if (StrUtil.isBlank(deviceId) || StrUtil.isBlank(pointId)) {
            return;
        }
        CollectorPointDO existingPoint = pointMapper.selectByDeviceIdAndPointId(deviceId, pointId);
        if (existingPoint != null && !existingPoint.getId().equals(excludeId)) {
            throw exception(ErrorCodeConstants.POINT_ID_EXISTS);
        }
    }

}