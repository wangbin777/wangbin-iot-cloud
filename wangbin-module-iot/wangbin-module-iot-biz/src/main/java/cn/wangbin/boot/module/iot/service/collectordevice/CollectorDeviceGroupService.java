package cn.wangbin.boot.module.iot.service.collectordevice;

import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceGroupPageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorDeviceGroupSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorDeviceGroupDO;
import jakarta.validation.Valid;

import java.util.Collection;
import java.util.List;

/**
 * 采集设备分组 Service
 *
 * @author system
 */
public interface CollectorDeviceGroupService {

    /**
     * 创建采集设备分组
     *
     * @param saveReqVO 创建信息
     * @return 编号
     */
    Long createDeviceGroup(@Valid CollectorDeviceGroupSaveReqVO saveReqVO);

    /**
     * 更新采集设备分组
     *
     * @param saveReqVO 更新信息
     */
    void updateDeviceGroup(@Valid CollectorDeviceGroupSaveReqVO saveReqVO);

    /**
     * 删除采集设备分组
     *
     * @param id 编号
     */
    void deleteDeviceGroup(Long id);

    /**
     * 获得采集设备分组
     *
     * @param id 编号
     * @return 采集设备分组
     */
    CollectorDeviceGroupDO getDeviceGroup(Long id);

    /**
     * 获得采集设备分组列表
     *
     * @param ids 编号
     * @return 采集设备分组列表
     */
    List<CollectorDeviceGroupDO> getDeviceGroupList(Collection<Long> ids);

    /**
     * 获得采集设备分组分页
     *
     * @param pageReqVO 分页查询
     * @return 采集设备分组分页
     */
    PageResult<CollectorDeviceGroupDO> getDeviceGroupPage(CollectorDeviceGroupPageReqVO pageReqVO);

    /**
     * 根据分组编码查询
     *
     * @param groupCode 分组编码
     * @return 采集设备分组
     */
    CollectorDeviceGroupDO getDeviceGroupByGroupCode(String groupCode);

    /**
     * 根据父分组ID查询
     *
     * @param parentId 父分组ID
     * @return 采集设备分组列表
     */
    List<CollectorDeviceGroupDO> getDeviceGroupListByParentId(Long parentId);

}