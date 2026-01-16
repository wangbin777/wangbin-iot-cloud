package cn.wangbin.boot.module.iot.service.collectordevice;

import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDevicePageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 采集设备主表 Service
 *
 * @author system
 */
public interface CollectorDeviceService {

    /**
     * 创建采集设备
     *
     * @param saveReqVO 创建信息
     * @return 编号
     */
    Long createDevice(@Valid CollectorDeviceSaveReqVO saveReqVO);

    /**
     * 更新采集设备
     *
     * @param saveReqVO 更新信息
     */
    void updateDevice(@Valid CollectorDeviceSaveReqVO saveReqVO);

    /**
     * 删除采集设备
     *
     * @param id 编号
     */
    void deleteDevice(Long id);

    /**
     * 获得采集设备
     *
     * @param id 编号
     * @return 采集设备
     */
    CollectorDeviceDO getDevice(Long id);

    /**
     * 获得采集设备列表
     *
     * @param ids 编号
     * @return 采集设备列表
     */
    List<CollectorDeviceDO> getDeviceList(Collection<Long> ids);

    /**
     * 获得采集设备列表
     *
     * @param serviceId 服务id
     * @return 采集设备列表
     */
    List<CollectorDeviceDO> getDeviceList(String serviceId);

    /**
     * 获得采集设备分页
     *
     * @param pageReqVO 分页查询
     * @return 采集设备分页
     */
    PageResult<CollectorDeviceDO> getDevicePage(CollectorDevicePageReqVO pageReqVO);

    /**
     * 根据设备编码查询
     *
     * @param deviceCode 设备编码
     * @return 采集设备
     */
    CollectorDeviceDO getDeviceByDeviceCode(String deviceCode);

    /**
     * 根据分组ID查询
     *
     * @param groupId 分组ID
     * @return 采集设备列表
     */
    List<CollectorDeviceDO> getDeviceListByGroupId(Long groupId);

    /**
     * 根据协议类型查询
     *
     * @param protocolType 协议类型
     * @return 采集设备列表
     */
    List<CollectorDeviceDO> getDeviceListByProtocolType(String protocolType);

}