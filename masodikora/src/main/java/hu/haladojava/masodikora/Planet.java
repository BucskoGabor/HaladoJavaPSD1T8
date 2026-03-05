package hu.haladojava.masodikora;

import lombok.Data;

import java.util.Objects;

public class Planet {
    private final String name;
    private final Double radius;

    public Planet(String name, Double radius) {
        this.name = name;
        this.radius = radius;
    }

    public String getName() {
        return name;
    }

    public Double getRadius() {
        return radius;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Planet planet = (Planet) o;
        return Objects.equals(name, planet.name);
    }

    @Override
    public String toString() {
        return "Planet{" + "name=" + name + ", radius=" + radius + '}';
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
