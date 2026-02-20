package com.czx.uuu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class dept {
    private Integer id;
    private String name;
    private LocalDateTime creatTime;
    private LocalDateTime updateTime;
}
