package com.personmis.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Department Entity
 */
@Data
public class Department implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private Long parentId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

