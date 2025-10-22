package com.garfield.Tasks;

// 针对非法情况（如任务标题为空、任务编号重复、记录不存在等），使用自定义异常TaskException进行处理
public class TaskException extends Exception {
    public TaskException() {
        super();
    }
    public TaskException(String message) {
        super(message);
    }
    public TaskException(String message, Throwable cause) {
        super(message, cause);
    }
}
