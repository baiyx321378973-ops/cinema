package com.Yuxuan.cm.common.exception;

/**
 * 文件大小超过限制异常，用于文件校验
 *
 * @author: Yuxuan
 * @Date: 2026-2-4
 */
public class FileSizeLimitExceededException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public FileSizeLimitExceededException() {
    }

    public FileSizeLimitExceededException(String message) {
        super(message);
    }

}
