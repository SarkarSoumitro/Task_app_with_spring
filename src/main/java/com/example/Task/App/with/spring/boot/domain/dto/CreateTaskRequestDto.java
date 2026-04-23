package com.example.Task.App.with.spring.boot.domain.dto;

import com.example.Task.App.with.spring.boot.domain.entity.TaskPriority;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;

public record CreateTaskRequestDto(
        @NotBlank
        @NotNull(message = ERROR_MESSAGE_TITLE_LENGTH)
        @Length(max = 255, message = ERROR_MESSAGE_TITLE_LENGTH)
        String title,
        @Nullable
        @Length(max = 1000,message = ERROR_MESSAGE_DESCRIPTION_LENGTH)
        String description,

         @FutureOrPresent(message = "")
         @Nullable
         LocalDate dueDate,

        @NotNull(message = ERROR_MESSAGE_PRIORITY)
        TaskPriority priority
) {
    private static  final String ERROR_MESSAGE_TITLE_LENGTH =
            "Title must be 1 to 255 character";

    private static  final String ERROR_MESSAGE_DESCRIPTION_LENGTH=
            "Description must be less than one 1000 character";

    private static final String ERROR_MESSAGE_DUE_DATE_FUTURE =
            "Due date must be in the future";

    private static final String ERROR_MESSAGE_PRIORITY =
            "Task priority must be provided";

}
