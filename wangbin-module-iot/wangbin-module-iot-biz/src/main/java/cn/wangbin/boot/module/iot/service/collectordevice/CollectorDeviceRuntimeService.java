package cn.wangbin.boot.module.iot.service.collectordevice;

import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceRuntimePageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceRuntimeSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceRuntimeDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 采集设备运行态表 Service
 *
 * @author system
 */
public interface CollectorDeviceRuntimeService {

    /**
     * 创建采集设备运行态
     *
     * @param saveReqVO 创建信息
     * @return 编号
     */
    Long createRuntime(@Valid CollectorDeviceRuntimeSaveReqVO saveReqVO);

    /**
     * 更新采集设备运行态
     *
     * @param saveReqVO 更新信息
     */
    void updateRuntime(@Valid CollectorDeviceRuntimeSaveReqVO saveReqVO);

    /**
     * 删除采集设备运行态
     *
     * @param id 编号
     */
    void deleteRuntime(Long id);

    /**
     * 获得采集设备运行态
     *
     * @param id 编号
     * @return 采集设备运行态
     */
    CollectorDeviceRuntimeDO getRuntime(Long id);

    /**
     * 获得采集设备运行态列表
     *
     * @param ids 编号
     * @return 采集设备运行态列表
     */
    List<CollectorDeviceRuntimeDO> getRuntimeList(Collection<Long> ids);

    /**
     * 获得采集设备运行态分页
     *
     * @param pageReqVO 分页查询
     * @return 采集设备运行态分页
     */
    PageResult<CollectorDeviceRuntimeDO> getRuntimePage(CollectorDeviceRuntimePageReqVO pageReqVO);

    /**
     * 根据设备ID查询
     *
     * @param deviceId 设备ID
     * @return 采集设备运行态
     */
    CollectorDeviceRuntimeDO getRuntimeByDeviceId(Long deviceId);

    /**
     * 根据设备ID集合查询
     *
     * @param deviceIds 设备ID集合
     * @return 采集设备运行态列表
     */
    List<CollectorDeviceRuntimeDO> getRuntimeListByDeviceIds(Collection<Long> deviceIds);

    /**
     * 根据在线状态查询
     *
     * @param online 在线状态
     * @return 采集设备运行态列表
     */
    List<CollectorDeviceRuntimeDO> getRuntimeListByOnline(Boolean online);

}