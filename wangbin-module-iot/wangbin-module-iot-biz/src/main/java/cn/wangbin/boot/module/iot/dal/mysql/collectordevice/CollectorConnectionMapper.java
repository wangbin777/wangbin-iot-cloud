package cn.wangbin.boot.module.iot.dal.mysql.collectordevice;

import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.mybatis.core.mapper.BaseMapperX;
import cn.wangbin.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorConnectionPageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.device.vo.group.IotDeviceGroupPageReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorConnectionDO;
import cn.wangbin.boot.module.iot.dal.dataobject.device.IotDeviceGroupDO;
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

    default PageResult<CollectorConnectionDO> selectPage(CollectorConnectionPageReqVO pageReqVO){
        return selectPage(pageReqVO, new LambdaQueryWrapperX<CollectorConnectionDO>()
                .likeIfPresent(CollectorConnectionDO::getConnectionType, pageReqVO.getConnectionType())
                //.betweenIfPresent(CollectorConnectionDO::getHost, pageReqVO.getHost())
                .eqIfPresent(CollectorConnectionDO::getHost, pageReqVO.getHost())
                .orderByDesc(CollectorConnectionDO::getId));
    }

    /**
     * 根据连接类型查询
     */
    default List<CollectorConnectionDO> selectByConnectionType(String connectionType) {
        return selectList(CollectorConnectionDO::getConnectionType, connectionType);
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