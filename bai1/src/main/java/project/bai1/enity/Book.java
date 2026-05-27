package project.bai1.enity;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class Book {

    private Long id;

    private String title;

    private String author;

    private Double price;
}