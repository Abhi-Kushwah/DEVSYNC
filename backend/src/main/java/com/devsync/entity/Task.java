// package com.devsync.entity;

// import jakarta.persistence.*;
// import lombok.*;

// @Entity
// @Table(name = "tasks")
// @Getter
// @Setter
// @NoArgsConstructor
// @AllArgsConstructor
// @Builder
// public class Task {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;

//     private String title;

//     private String description;

//     private String assignedTo;

//     private String status;

//     private String priority;

//     private String deadline;

//     private String boardColumn;
// }

package com.devsync.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 1000)
    private String description;

    private String assignedTo;

    private String status;

    private String priority;

    private String deadline;

    private String boardColumn;
}