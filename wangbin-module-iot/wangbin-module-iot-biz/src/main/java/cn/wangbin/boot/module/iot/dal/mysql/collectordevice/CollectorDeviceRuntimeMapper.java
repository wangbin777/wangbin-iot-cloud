package cn.wangbin.boot.module.iot.dal.mysql.collectordevice;

import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.mybatis.core.mapper.BaseMapperX;
import cn.wangbin.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceRuntimePageReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceRuntimeDO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

/**
 * 采集设备运行态表 Mapper
 *
 * @author system
 */
@Mapper
public interface CollectorDeviceRuntimeMapper extends BaseMapperX<CollectorDeviceRuntimeDO> {

    default PageResult<CollectorDeviceRuntimeDO> selectPage(CollectorDeviceRuntimePageReqVO pageReqVO){
        return selectPage(pageReqVO, new LambdaQueryWrapperX<CollectorDeviceRuntimeDO>()
                //.likeIfPresent(CollectorDeviceRuntimeDO::getDeviceId, pageReqVO.getDeviceId())
                .eqIfPresent(CollectorDeviceRuntimeDO::getDeviceId, pageReqVO.getDeviceId())
                //.betweenIfPresent(CollectorConnectionDO::getHost, pageReqVO.getHost())
                .eqIfPresent(CollectorDeviceRuntimeDO::getOnline, pageReqVO.getOnline())
                .orderByDesc(CollectorDeviceRuntimeDO::getId));
    }

    /**
     * 根据设备ID查询
     */
    default CollectorDeviceRuntimeDO selectByDeviceId(Long deviceId) {
        return selectOne(CollectorDeviceRuntimeDO::getDeviceId, deviceId);
    }

    /**
     * 根据在线状态查询
     */
    default List<CollectorDeviceRuntimeDO> selectByOnline(Boolean online) {
        return selectList(CollectorDeviceRuntimeDO::getOnline, online);
    }

    /**
     * 根据设备ID集合查询
     */
    default List<CollectorDeviceRuntimeDO> selectByDeviceIds(Collection<Long> deviceIds) {
        return selectList(new QueryWrapper<CollectorDeviceRuntimeDO>().in(deviceIds != null && !deviceIds.isEmpty(), "device_id", deviceIds));
    }

}