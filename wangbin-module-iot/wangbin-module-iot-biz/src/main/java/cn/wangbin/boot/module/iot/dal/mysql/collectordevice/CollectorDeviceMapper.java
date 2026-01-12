package cn.wangbin.boot.module.iot.dal.mysql.collectordevice;

import cn.wangbin.boot.framework.mybatis.core.mapper.BaseMapperX;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceDO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

/**
 * 采集设备主表 Mapper
 *
 * @author system
 */
@Mapper
public interface CollectorDeviceMapper extends BaseMapperX<CollectorDeviceDO> {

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

    /**
     * 根据ID集合查询
     */
    default List<CollectorDeviceDO> selectByIds(Collection<Long> ids) {
        return selectList(new QueryWrapper<CollectorDeviceDO>().in(ids != null && !ids.isEmpty(), "id", ids));
    }

}