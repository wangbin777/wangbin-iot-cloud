package cn.wangbin.boot.module.iot.dal.mysql.collectordevice;

import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.mybatis.core.mapper.BaseMapperX;
import cn.wangbin.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDevicePageReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 采集设备主表 Mapper
 *
 * @author system
 */
@Mapper
public interface CollectorDeviceMapper extends BaseMapperX<CollectorDeviceDO> {

    /**
     * 分页查询
     * @param pageReqVO
     * @return
     */
    default PageResult<CollectorDeviceDO> selectPage(CollectorDevicePageReqVO pageReqVO){
        return selectPage(pageReqVO, new LambdaQueryWrapperX<CollectorDeviceDO>()
                .likeIfPresent(CollectorDeviceDO::getDeviceName, pageReqVO.getDeviceName())
                .eqIfPresent(CollectorDeviceDO::getDeviceCode, pageReqVO.getDeviceCode())
                .eqIfPresent(CollectorDeviceDO::getGroupId, pageReqVO.getGroupId())
                .eqIfPresent(CollectorDeviceDO::getProtocolType, pageReqVO.getProtocolType())
                .eqIfPresent(CollectorDeviceDO::getStatus, pageReqVO.getStatus())
                .eqIfPresent(CollectorDeviceDO::getEnabled, pageReqVO.getEnabled())
                //.betweenIfPresent(CollectorConnectionDO::getHost, pageReqVO.getHost())
                .eqIfPresent(CollectorDeviceDO::getStatus, pageReqVO.getStatus())
                .orderByDesc(CollectorDeviceDO::getId));
    }

    /**
     * 根据设备编码查询
     */
    default CollectorDeviceDO selectByDeviceCode(String deviceCode) {
        return selectOne(CollectorDeviceDO::getDeviceCode, deviceCode);
    }

    /**
     * 根据分组ID查询
     */
    default List<CollectorDeviceDO> selectByGroupId(Long groupId) {
        return selectList(CollectorDeviceDO::getGroupId, groupId);
    }

    /**
     * 根据协议类型查询
     */
    default List<CollectorDeviceDO> selectByProtocolType(String protocolType) {
        return selectList(CollectorDeviceDO::getProtocolType, protocolType);
    }

    /**
     * 根据连接ID查询
     */
    default List<CollectorDeviceDO> selectByConnectionId(Long connectionId) {
        return selectList(CollectorDeviceDO::getConnectionId, connectionId);
    }

}