package com.usac.archivos.models;

import java.io.Serializable;
import java.util.UUID;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(of = "id")
public class VideoGame implements Serializable {
    
    private final UUID id;
    private String tittle;
    private Platform platform;
    private int hoursPlayed;
    private boolean completed;

    public VideoGame(String title, Platform platform, int hoursPlayed, boolean completed) {
        this.id = UUID.randomUUID();
        this.tittle = title;
        this.platform = platform;
        this.hoursPlayed = hoursPlayed;
        this.completed = completed;
    }

    @Override
    public String toString() {
        return this.id + " " + this.tittle + " "
                + this.platform + " - " + this.hoursPlayed
                + " - " + (this.completed ? "Completado" : "Incompleto");
    }

}
