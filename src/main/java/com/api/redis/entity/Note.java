package com.api.redis.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "stream_notes")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Note implements Serializable {

    @Id
    private String id;

    private String title;
    private String content;
    private Date createdAt;
    private boolean live = false;
}
