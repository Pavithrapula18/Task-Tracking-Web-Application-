package com.taskproject.tasks.mappers;

import com.taskproject.tasks.domain.dto.TaskDto;
import com.taskproject.tasks.domain.entities.Task;

public interface TaskMapper {

    Task fromDto(TaskDto taskDto);

    TaskDto toDto(Task task);

}
