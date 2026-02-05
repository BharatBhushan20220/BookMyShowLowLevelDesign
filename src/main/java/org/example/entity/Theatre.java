package org.example.entity;

import java.util.ArrayList;
import java.util.List;

public class Theatre {
    String theatreId;
    String name;
    City city;
    List<Screen> screen=new ArrayList<>();

    public Theatre(String theatreId, String name, City city) {
        this.theatreId = theatreId;
        this.name = name;
        this.city = city;
    }
}
