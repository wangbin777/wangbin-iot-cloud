package cn.wangbin.boot.module.iot.controller.admin.collectordevice;

import cn.wangbin.boot.framework.common.pojo.CommonResult;
import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorConnectionPageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorConnectionRespVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorConnectionSaveReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.ProtocolFieldConfigRespVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorConnectionDO;
import cn.wangbin.boot.module.iot.service.collectordevice.CollectorConnectionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Collection;
import java.util.List;

import static cn.wangbin.boot.framework.common.pojo.CommonResult.success;
import static cn.wangbin.boot.framework.common.util.collection.CollectionUtils.convertList;

/**
 * 采集连接配置表 Controller
 *
 * @author system
 */
@Tag(name = "管理后台 - 采集连接配置")
@RestController
@RequestMapping("/iot/collector-connection")
@Validated
public class CollectorConnectionController {

    @Resource
    private CollectorConnectionService connectionService;

    @PostMapping("/create")
    @Operation(summary = "创建采集连接配置")
    @PreAuthorize("@ss.hasPermission('iot:collector-connection:create')")
    public CommonResult<Long> createConnection(@Validated @RequestBody CollectorConnectionSaveReqVO saveReqVO) {
        Long id = connectionService.createConnection(saveReqVO);
        return success(id);
    }

    @PostMapping("/update")
    @Operation(summary = "更新采集连接配置")
    @PreAuthorize("@ss.hasPermission('iot:collector-connection:update')")
    public CommonResult<Boolean> updateConnection(@Validated @RequestBody CollectorConnectionSaveReqVO saveReqVO) {
        connectionService.updateConnection(saveReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除采集连接配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('iot:collector-connection:delete')")
    public CommonResult<Boolean> deleteConnection(@RequestParam("id") Long id) {
        connectionService.deleteConnection(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得采集连接配置")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('iot:collector-connection:query')")
    public CommonResult<CollectorConnectionRespVO> getConnection(@RequestParam("id") Long id) {
        CollectorConnectionDO connection = connectionService.getConnection(id);
        return success(BeanUtils.toBean(connection, CollectorConnectionRespVO.class));
    }

    @GetMapping("/list")
    @Operation(summary = "获得采集连接配置列表")
    @Parameter(name = "ids", description = "编号列表", required = true, example = "1024,2048")
    @PreAuthorize("@ss.hasPermission('iot:collector-connection:query')")
    public CommonResult<List<CollectorConnectionRespVO>> getConnectionList(@RequestParam("ids") Collection<Long> ids) {
        List<CollectorConnectionDO> connections = connectionService.getConnectionList(ids);
        return success(convertList(connections, connection -> BeanUtils.toBean(connection, CollectorConnectionRespVO.class)));
    }

    @GetMapping("/page")
    @Operation(summary = "获得采集连接配置分页")
    @PreAuthorize("@ss.hasPermission('iot:collector-connection:query')")
    public CommonResult<PageResult<CollectorConnectionRespVO>> getConnectionPage(CollectorConnectionPageReqVO pageReqVO) {
        PageResult<CollectorConnectionDO> pageResult = connectionService.getConnectionPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CollectorConnectionRespVO.class));
    }

    @GetMapping("/protocol-fields")
    @Operation(summary = "根据协议类型获取字段配置")
    @Parameter(name = "protocolType", description = "协议类型", required = true, example = "MODBUS_RTU")
    @PreAuthorize("@ss.hasPermission('iot:collector-connection:query')")
    public CommonResult<List<ProtocolFieldConfigRespVO>> getProtocolFields(@RequestParam("protocolType") String protocolType) {
        List<ProtocolFieldConfigRespVO> fields = ProtocolFieldConfigRespVO.buildProtocolFields(protocolType);
        return success(fields);
    }

}