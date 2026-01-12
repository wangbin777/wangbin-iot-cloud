package cn.wangbin.boot.module.iot.service.collectordevice;

import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorConnectionPageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorConnectionSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorConnectionDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 采集连接配置表 Service
 *
 * @author system
 */
public interface CollectorConnectionService {

    /**
     * 创建采集连接配置
     *
     * @param saveReqVO 创建信息
     * @return 编号
     */
    Long createConnection(@Valid CollectorConnectionSaveReqVO saveReqVO);

    /**
     * 更新采集连接配置
     *
     * @param saveReqVO 更新信息
     */
    void updateConnection(@Valid CollectorConnectionSaveReqVO saveReqVO);

    /**
     * 删除采集连接配置
     *
     * @param id 编号
     */
    void deleteConnection(Long id);

    /**
     * 获得采集连接配置
     *
     * @param id 编号
     * @return 采集连接配置
     */
    CollectorConnectionDO getConnection(Long id);

    /**
     * 获得采集连接配置列表
     *
     * @param ids 编号
     * @return 采集连接配置列表
     */
    List<CollectorConnectionDO> getConnectionList(Collection<Long> ids);

    /**
     * 获得采集连接配置分页
     *
     * @param pageReqVO 分页查询
     * @return 采集连接配置分页
     */
    PageResult<CollectorConnectionDO> getConnectionPage(CollectorConnectionPageReqVO pageReqVO);

    /**
     * 根据连接类型查询
     *
     * @param connectionType 连接类型
     * @return 采集连接配置列表
     */
    List<CollectorConnectionDO> getConnectionListByConnectionType(String connectionType);

}