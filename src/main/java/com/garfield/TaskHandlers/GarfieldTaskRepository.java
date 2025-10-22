package com.garfield.TaskHandlers;

import java.util.List;

import com.garfield.Tasks.Task;
import com.garfield.Tasks.TaskException;

public interface GarfieldTaskRepository {
    // 保存任务
    public void save(Task task);
    // 根据ID查找任务
    Task findById(String id) throws TaskException;
    // 获取所有任务
    List<Task> findAll();
    // 根据编号删除任务
    void deleteById(String id) throws TaskException;
    // 按状态筛选任务
    List<Task> findByStatus(Task.Status status);
    // 更新任务
    void update(Task task) throws TaskException;
 }
