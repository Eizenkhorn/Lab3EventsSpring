package ru.miit.lab3eventsspring.component;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import ru.miit.lab3eventsspring.events.AddEvent;
import ru.miit.lab3eventsspring.events.RemoveEvent;

@Service
public class ArithmeticalMean {
    private double sum = 0;

    private int count = 0;

    private double result = 0;

    @EventListener
    public void calculateAdded(AddEvent addEvent) {
        sum+=addEvent.getItem();
        count++;
        result = sum/count;
    }

    @EventListener
    public void calculateRemoved(RemoveEvent removeEvent) {
        sum-=removeEvent.getItem();
        count--;
        result = count<1 ? 0 : sum/count;
    }

    @Override
    public String toString() {
        return "ArithmeticalMean{" +
                "result=" + result +
                '}';
    }
}
