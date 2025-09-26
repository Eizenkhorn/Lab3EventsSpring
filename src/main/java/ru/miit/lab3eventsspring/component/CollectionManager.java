package ru.miit.lab3eventsspring.component;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;
import org.springframework.stereotype.Service;
import ru.miit.lab3eventsspring.events.AddEvent;
import ru.miit.lab3eventsspring.events.RemoveEvent;

import java.util.ArrayList;
import java.util.List;

@Service
public class CollectionManager implements ApplicationEventPublisherAware {
    private ApplicationEventPublisher applicationEventPublisher;
    private final List<Integer> list = new ArrayList<>();

    @Override
    public void setApplicationEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public void addItem(Integer item) {
        list.add(item);
        AddEvent addEvent = new AddEvent(this,item);
        applicationEventPublisher.publishEvent(addEvent);
    }

    public void removeItem(Integer item) {
        if(list.contains(item)) {
            list.remove(item);
            RemoveEvent removeEvent = new RemoveEvent(this,item);
            applicationEventPublisher.publishEvent(removeEvent);
        }
    }

    @Override
    public String toString() {
        return "CollectionManager{" +
                "list=" + list +
                '}';
    }
}
