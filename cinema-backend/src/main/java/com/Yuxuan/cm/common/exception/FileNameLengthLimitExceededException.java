package com.Yuxuan.cm.common.exception;

/**
 * 文件名字长度超过限制异常，用于文件校验
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
public class FileNameLengthLimitExceededException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public FileNameLengthLimitExceededException() {
    }

    public FileNameLengthLimitExceededException(String message) {
        super(message);
    }

}
