package cn.wangbin.boot.framework.desensitize.core.handler;

import cn.wangbin.boot.framework.desensitize.core.base.handler.DesensitizationHandler;
import cn.wangbin.boot.framework.desensitize.core.annotation.Address;

/**
 * {@link Address} 的脱敏处理器
 *
 */
public class AddressHandler implements DesensitizationHandler<Address> {

    @Override
    public String desensitize(String origin, Address annotation) {
        return origin + annotation.replacer();
    }

}
