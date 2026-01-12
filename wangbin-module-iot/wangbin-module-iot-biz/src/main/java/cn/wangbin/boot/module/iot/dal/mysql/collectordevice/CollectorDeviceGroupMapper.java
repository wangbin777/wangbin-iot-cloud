package cn.wangbin.boot.module.iot.dal.mysql.collectordevice;

import cn.wangbin.boot.framework.mybatis.core.mapper.BaseMapperX;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceGroupDO;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.Collection;
import java.util.List;

/**
 * 采集设备分组 Mapper
 *
 * @author system
 */
@Mapper
public interface CollectorDeviceGroupMapper extends BaseMapperX<CollectorDeviceGroupDO> {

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

    /**
     * 根据ID集合查询
     */
    default List<CollectorDeviceGroupDO> selectByIds(Collection<Long> ids) {
        return selectList(new QueryWrapper<CollectorDeviceGroupDO>().in(ids != null && !ids.isEmpty(), "id", ids));
    }

}