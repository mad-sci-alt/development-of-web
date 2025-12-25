package com.personmis.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Position Entity
 */
@Data
public class Position implements Serializable {
    private static final long serialVersionUID = 1L;

    private Long id;
    private String name;
    private String level;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

