package edu.icm.blog.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Blog {

    private Long id;
    private String name;
    private String title;
    private String content;
    private byte[] image;
    private LocalDate date;
}
