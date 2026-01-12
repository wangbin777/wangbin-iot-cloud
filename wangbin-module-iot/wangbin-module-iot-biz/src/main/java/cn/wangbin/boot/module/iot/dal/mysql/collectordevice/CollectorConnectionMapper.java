package cn.wangbin.boot.module.iot.dal.mysql.collectordevice;

import cn.wangbin.boot.framework.mybatis.core.mapper.BaseMapperX;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorConnectionDO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

/**
 * 采集连接配置表 Mapper
 *
 * @author system
 */
@Mapper
public interface CollectorConnectionMapper extends BaseMapperX<CollectorConnectionDO> {

    /**
     * 根据连接类型查询
     */
    default List<CollectorConnectionDO> selectByConnectionType(String connectionType) {
        return selectList(CollectorConnectionDO::getConnectionType, connectionType);
    }

    /**
     * 根据ID集合查询
     */
    default List<CollectorConnectionDO> selectByIds(Collection<Long> ids) {
        return selectList(new QueryWrapper<CollectorConnectionDO>().in(ids != null && !ids.isEmpty(), "id", ids));
    }

    /**
     * 根据TCP/UDP参数查询
     */
    default List<CollectorConnectionDO> selectByTcpParams(String host, Integer port) {
        return selectList(new QueryWrapper<CollectorConnectionDO>()
                .eq("connection_type", "TCP")
                .eq("host", host)
                .eq("port", port));
    }

    /**
     * 根据串口参数查询
     */
    default List<CollectorConnectionDO> selectBySerialParams(String serialPort) {
        return selectList(new QueryWrapper<CollectorConnectionDO>()
                .eq("connection_type", "SERIAL")
                .eq("serial_port", serialPort));
    }

}