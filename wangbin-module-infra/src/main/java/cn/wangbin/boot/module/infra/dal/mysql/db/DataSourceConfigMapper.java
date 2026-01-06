package cn.wangbin.boot.module.infra.dal.mysql.db;

import cn.wangbin.boot.framework.mybatis.core.mapper.BaseMapperX;
import cn.wangbin.boot.module.infra.dal.dataobject.db.DataSourceConfigDO;
import org.apache.ibatis.annotations.Mapper;

/**
 * 数据源配置 Mapper
 *
 * @author w源码
 */
@Mapper
public interface DataSourceConfigMapper extends BaseMapperX<DataSourceConfigDO> {
}
