package ru.miit.lab3eventsspring.component;

import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
@Log4j2
public class AppStart {
    @Autowired
    private CollectionManager collectionManager;
    @Autowired
    private ArithmeticalMean arithmeticalMean;
    @Autowired
    private GeometricalMean geometricalMean;

    public void start() {
        collectionManager.addItem(5);
        collectionManager.addItem(7);
        collectionManager.addItem(13);
        log.info("Содержимое списка: " + collectionManager);
        log.info("Результат: " + arithmeticalMean);
        log.info("Результат: " + geometricalMean);

        collectionManager.removeItem(7);
        log.info("Содержимое списка: " + collectionManager);
        log.info("Результат: " + arithmeticalMean);
        log.info("Результат: " + geometricalMean);
    }
}
