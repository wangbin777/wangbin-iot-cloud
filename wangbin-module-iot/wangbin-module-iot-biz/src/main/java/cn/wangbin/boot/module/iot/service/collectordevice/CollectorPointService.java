package cn.wangbin.boot.module.iot.service.collectordevice;

import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorPointPageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorPointSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorPointDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 采集点位配置表 Service
 *
 * @author system
 */
public interface CollectorPointService {

    /**
     * 创建采集点位配置
     *
     * @param saveReqVO 创建信息
     * @return 编号
     */
    Long createPoint(@Valid CollectorPointSaveReqVO saveReqVO);

    /**
     * 更新采集点位配置
     *
     * @param saveReqVO 更新信息
     */
    void updatePoint(@Valid CollectorPointSaveReqVO saveReqVO);

    /**
     * 删除采集点位配置
     *
     * @param id 编号
     */
    void deletePoint(Long id);

    /**
     * 获得采集点位配置
     *
     * @param id 编号
     * @return 采集点位配置
     */
    CollectorPointDO getPoint(Long id);

    /**
     * 获得采集点位配置列表
     *
     * @param ids 编号
     * @return 采集点位配置列表
     */
    List<CollectorPointDO> getPointList(Collection<Long> ids);

    /**
     * 获得采集点位配置分页
     *
     * @param pageReqVO 分页查询
     * @return 采集点位配置分页
     */
    PageResult<CollectorPointDO> getPointPage(CollectorPointPageReqVO pageReqVO);

    /**
     * 根据设备ID查询
     *
     * @param deviceId 设备ID
     * @return 采集点位配置列表
     */
    List<CollectorPointDO> getPointListByDeviceId(String deviceId);

    /**
     * 根据点位ID查询
     *
     * @param pointId 点位ID
     * @return 采集点位配置
     */
    CollectorPointDO getPointByPointId(String pointId);

    /**
     * 根据设备ID和点位ID查询
     *
     * @param deviceId 设备ID
     * @param pointId 点位ID
     * @return 采集点位配置
     */
    CollectorPointDO getPointByDeviceIdAndPointId(String deviceId, String pointId);

    /**
     * 根据设备ID集合查询
     *
     * @param deviceIds 设备ID集合
     * @return 采集点位配置列表
     */
    List<CollectorPointDO> getPointListByDeviceIds(Collection<String> deviceIds);

    /**
     * 根据状态查询
     *
     * @param status 状态
     * @return 采集点位配置列表
     */
    List<CollectorPointDO> getPointListByStatus(Integer status);

    /**
     * 根据数据类型查询
     *
     * @param dataType 数据类型
     * @return 采集点位配置列表
     */
    List<CollectorPointDO> getPointListByDataType(String dataType);

    /**
     * 根据读写类型查询
     *
     * @param readWrite 读写类型
     * @return 采集点位配置列表
     */
    List<CollectorPointDO> getPointListByReadWrite(String readWrite);

}