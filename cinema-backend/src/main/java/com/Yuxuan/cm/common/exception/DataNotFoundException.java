package com.Yuxuan.cm.common.exception;

/**
 * 数据未找到异常
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
public class DataNotFoundException extends RuntimeException {

    static final long serialVersionUID = -7034897190745456227L;

    public DataNotFoundException() {
        super();
    }

    public DataNotFoundException(String message) {
        super(message);
    }

}
