package ru.miit.lab3eventsspring.events;

import org.springframework.context.ApplicationEvent;

public class AddEvent extends ApplicationEvent {
    private Integer item;

    public AddEvent(Object source, Integer item) {
        super(source);
        this.item = item;
    }

    public Integer getItem() {
        return item;
    }
}
