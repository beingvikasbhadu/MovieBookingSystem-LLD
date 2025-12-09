package bookingAsset;

import java.util.ArrayList;
import java.util.List;

public class Theater {
    Integer number;
    List<Screen> screens=new ArrayList<>();
    Location location;

    public Theater(Integer number, Location location) {
        this.number = number;
        this.location = location;
    }

    public void addScreen(Screen newScreen)
    {
        this.screens.add(newScreen);
    }

    public void removeShow(Screen screen)
    {
        this.screens.remove(screen);
    }

    public Integer getNumber() {
        return number;
    }

    public List<Screen> getScreens() {
        return screens;
    }

    public Location getLocation() {
        return location;
    }



    @Override
    public String toString() {
        return "Theater{" +
                "number=" + number +
                ", screens=" + screens +
                ", location=" + location +
                '}';
    }
}
