package cn.wangbin.boot.module.iot.dal.mysql.collectordevice;

import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.mybatis.core.mapper.BaseMapperX;
import cn.wangbin.boot.framework.mybatis.core.query.LambdaQueryWrapperX;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceGroupPageReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceGroupDO;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 采集设备分组 Mapper
 *
 * @author system
 */
@Mapper
public interface CollectorDeviceGroupMapper extends BaseMapperX<CollectorDeviceGroupDO> {

    default PageResult<CollectorDeviceGroupDO> selectPage(CollectorDeviceGroupPageReqVO pageReqVO){
        return selectPage(pageReqVO, new LambdaQueryWrapperX<CollectorDeviceGroupDO>()
                .likeIfPresent(CollectorDeviceGroupDO::getGroupName, pageReqVO.getGroupName())
                //.betweenIfPresent(CollectorConnectionDO::getHost, pageReqVO.getHost())
                .eqIfPresent(CollectorDeviceGroupDO::getGroupCode, pageReqVO.getGroupCode())
                .eqIfPresent(CollectorDeviceGroupDO::getParentId, pageReqVO.getParentId())
                .orderByDesc(CollectorDeviceGroupDO::getId));
    }

    /**
     * 根据分组编码查询
     */
    default CollectorDeviceGroupDO selectByGroupCode(String groupCode) {
        return selectOne(CollectorDeviceGroupDO::getGroupCode, groupCode);
    }

    /**
     * 根据父分组ID查询
     */
    default List<CollectorDeviceGroupDO> selectByParentId(Long parentId) {
        return selectList(CollectorDeviceGroupDO::getParentId, parentId);
    }


}