package com.untuk.eksepsion.singleton;

import com.untuk.eksepsion.config.AppConfig;
import com.untuk.eksepsion.dto.Counter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {AppConfig.class}) // Hanya load konfigurasi yang diperlukan
class SingletonApplicationTest {

    @Autowired
    private ApplicationContext applicationContext;

    @Test
    void testSingleton() {
        Counter counter1 = applicationContext.getBean(Counter.class);
        Counter counter2 = applicationContext.getBean(Counter.class);
        Counter counter3 = applicationContext.getBean(Counter.class);

        counter1.increment();
        counter2.increment();
        counter3.increment();

        System.out.println(counter1.getValue());
        System.out.println(counter2.getValue());
        System.out.println(counter3.getValue());
    }

    private void incrementCounterAsync(Counter counter, int total) {
        new Thread(() -> {
            for (int i = 0; i < total; i++) {
                counter.increment();
            }
        }).start();
    }

    @Test
    void incrementRaceCondition() throws InterruptedException {
        Counter counter1 = applicationContext.getBean(Counter.class);
        Counter counter2 = applicationContext.getBean(Counter.class);
        Counter counter3 = applicationContext.getBean(Counter.class);

        incrementCounterAsync(counter1, 1000000);
        incrementCounterAsync(counter2, 1000000);
        incrementCounterAsync(counter3, 1000000);

        Thread.sleep(5_000L);

        System.out.println(counter1.getValue());
        System.out.println(counter2.getValue());
    }
}
