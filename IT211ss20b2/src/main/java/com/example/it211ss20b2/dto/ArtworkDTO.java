package com.example.it211ss20b2.dto;

public class ArtworkDTO {
}
package com.example.it211ss20b2.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ArtworkDTO {

    private Long id;

    private String title;

    private String description;

    private boolean published;

    private String owner;
}