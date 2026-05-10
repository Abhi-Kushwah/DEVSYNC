package com.devsync.model;

import jakarta.persistence.*;

import lombok.*;

@Entity

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatMessageEntity {

    @Id

    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    private String sender;

    @Column(length = 5000)
    private String content;

    private String timestamp;
}