package com.klef.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name = "movie")
public class Movie {
    @Id
    private int id;
    private String name;
    private String date;
    private String status;

    public Movie() {}

    public Movie(int id, String name, String date, String status) {
        this.id = id;
        this.name = name;
        this.date = date;
        this.status = status;
    }
}
