package de.unv.game.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Resource {
    Stat resource;
    Stat maxResource;
    int amount;
    int percentage;

    public Resource copy() {
        return new Resource(resource, maxResource, amount, percentage);
    }
}