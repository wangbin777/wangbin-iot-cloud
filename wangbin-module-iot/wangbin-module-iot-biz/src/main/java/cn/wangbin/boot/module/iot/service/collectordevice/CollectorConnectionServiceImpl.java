package cn.wangbin.boot.module.iot.service.collectordevice;

import cn.wangbin.boot.framework.common.pojo.PageResult;
import cn.wangbin.boot.framework.common.util.object.BeanUtils;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorConnectionPageReqVO;
import cn.wangbin.boot.module.iot.controller.admin.collectordevice.vo.CollectorConnectionSaveReqVO;
import cn.wangbin.boot.module.iot.dal.dataobject.collectordevice.CollectorConnectionDO;
import cn.wangbin.boot.module.iot.dal.mysql.collectordevice.CollectorConnectionMapper;
import cn.wangbin.boot.module.iot.enums.ErrorCodeConstants;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.util.Collection;
import java.util.List;

import static cn.wangbin.boot.framework.common.exception.util.ServiceExceptionUtil.exception;

/**
 * 采集连接配置表 Service 实现类
 *
 * @author system
 */
@Service
@Validated
@Transactional(rollbackFor = Exception.class)
public class CollectorConnectionServiceImpl implements CollectorConnectionService {

    @Resource
    private CollectorConnectionMapper connectionMapper;

    @Override
    public Long createConnection(CollectorConnectionSaveReqVO saveReqVO) {
        // 1. 插入数据
        CollectorConnectionDO connection = BeanUtils.toBean(saveReqVO, CollectorConnectionDO.class);
        connectionMapper.insert(connection);
        
        // 2. 返回编号
        return connection.getId();
    }

    @Override
    public void updateConnection(CollectorConnectionSaveReqVO saveReqVO) {
        // 1. 校验存在
        CollectorConnectionDO existingConnection = validateConnectionExists(saveReqVO.getId());
        
        // 2. 更新数据
        CollectorConnectionDO updateObj = BeanUtils.toBean(saveReqVO, CollectorConnectionDO.class);
        connectionMapper.updateById(updateObj);
    }

    @Override
    public void deleteConnection(Long id) {
        // 1. 校验存在
        validateConnectionExists(id);
        
        // 2. 删除数据
        connectionMapper.deleteById(id);
    }

    @Override
    public CollectorConnectionDO getConnection(Long id) {
        return connectionMapper.selectById(id);
    }

    @Override
    public List<CollectorConnectionDO> getConnectionList(Collection<Long> ids) {
        return connectionMapper.selectByIds(ids);
    }

    @Override
    public PageResult<CollectorConnectionDO> getConnectionPage(CollectorConnectionPageReqVO pageReqVO) {
        return connectionMapper.selectPage(pageReqVO);
    }

    @Override
    public List<CollectorConnectionDO> getConnectionListByConnectionType(String connectionType) {
        return connectionMapper.selectByConnectionType(connectionType);
    }

    /**
     * 校验采集连接配置是否存在
     */
    private CollectorConnectionDO validateConnectionExists(Long id) {
        CollectorConnectionDO connection = connectionMapper.selectById(id);
        if (connection == null) {
            throw exception(ErrorCodeConstants.CONNECTION_NOT_EXISTS);
        }
        return connection;
    }

}