package org.example.entity;

import java.util.ArrayList;
import java.util.List;

public class Screen {
    public String screenId;
    public List<Seat> seats = new ArrayList<>();

    public Screen(String screenId) {
        this.screenId = screenId;
    }

    @Override
    public String toString() {
        return "Screen{" +
                "screenId='" + screenId + '\'' +
                ", seats=" + seats +
                '}';
    }
}
