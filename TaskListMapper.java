package com.taskproject.tasks.mappers;

import com.taskproject.tasks.domain.dto.TaskListDto;
import com.taskproject.tasks.domain.entities.TaskList;

public interface TaskListMapper {

    TaskList fromDto(TaskListDto taskListDto);
    TaskListDto toDto(TaskList taskList);
}
