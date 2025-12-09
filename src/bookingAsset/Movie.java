package bookingAsset;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Movie {
    String name;
    LocalDate releaseDate;
    LocalTime duration;

    public Movie(String name, LocalDate releaseDate, LocalTime duration) {
        this.name = name;
        this.releaseDate = releaseDate;
        this.duration = duration;
    }

    public String getName() {
        return name;
    }

    public LocalDate getReleaseDate() {
        return releaseDate;
    }

    public LocalTime getDuration() {
        return duration;
    }

    @Override
    public String toString() {
        return "Movie{" +
                "name='" + name + '\'' +
                ", releaseDate=" + releaseDate +
                ", duration=" + duration +
                '}';
    }
}
