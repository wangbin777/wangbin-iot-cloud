package cn.wangbin.boot.module.iot.dal.mysql.collectordevice;

import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.mybatis.core.mapper.BaseMapperX;
import cn.wangbin.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorPointPageReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceDO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorPointDO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

/**
 * 采集点位配置表 Mapper
 *
 * @author system
 */
@Mapper
public interface CollectorPointMapper extends BaseMapperX<CollectorPointDO> {

    default PageResult<CollectorPointDO> selectPage(CollectorPointPageReqVO pageReqVO){
        return selectPage(pageReqVO, new LambdaQueryWrapperX<CollectorPointDO>()
                .likeIfPresent(CollectorPointDO::getPointName, pageReqVO.getPointName())
                .eqIfPresent(CollectorPointDO::getPointCode, pageReqVO.getPointCode())
                .eqIfPresent(CollectorPointDO::getStatus, pageReqVO.getStatus())
                //.betweenIfPresent(CollectorConnectionDO::getHost, pageReqVO.getHost())
                .eqIfPresent(CollectorPointDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(CollectorPointDO::getId));
    }

    /**
     * 根据设备ID查询
     */
    default List<CollectorPointDO> selectByDeviceId(String deviceId) {
        return selectList(CollectorPointDO::getDeviceId, deviceId);
    }

    /**
     * 根据点位ID查询
     */
    default CollectorPointDO selectByPointId(String pointId) {
        return selectOne(CollectorPointDO::getPointId, pointId);
    }

    /**
     * 根据设备ID和点位ID查询
     */
    default CollectorPointDO selectByDeviceIdAndPointId(String deviceId, String pointId) {
        return selectOne(new QueryWrapper<CollectorPointDO>()
                .eq("device_id", deviceId)
                .eq("point_id", pointId));
    }

    /**
     * 根据设备ID集合查询
     */
    default List<CollectorPointDO> selectByDeviceIds(Collection<String> deviceIds) {
        return selectList(new QueryWrapper<CollectorPointDO>().in(deviceIds != null && !deviceIds.isEmpty(), "device_id", deviceIds));
    }

    /**
     * 根据状态查询
     */
    default List<CollectorPointDO> selectByStatus(Integer status) {
        return selectList(CollectorPointDO::getStatus, status);
    }

    /**
     * 根据数据类型查询
     */
    default List<CollectorPointDO> selectByDataType(String dataType) {
        return selectList(CollectorPointDO::getDataType, dataType);
    }

    /**
     * 根据读写类型查询
     */
    default List<CollectorPointDO> selectByReadWrite(String readWrite) {
        return selectList(CollectorPointDO::getReadWriter, readWrite);
    }


}