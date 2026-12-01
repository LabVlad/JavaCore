package org.example.test;

import org.example.BlockingQueue;
import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;


public class BaseTest {

    @Test
    void blocksWhenFull() throws Exception {
        BlockingQueue<Integer> q = new BlockingQueue<>(1);
        q.enqueue(1);
        try(ExecutorService service = Executors.newSingleThreadExecutor()){
            Future<?> f = service.submit(() -> {
                q.enqueue(2);
                return null;
            });
            Thread.sleep(200);

            assertFalse(f.isDone(), "Не блокируется");
            assertEquals(1, q.dequeue());
            f.get(2, TimeUnit.SECONDS);
        }
    }



    @Test
    void blocksWhenEmpty() throws Exception {
        BlockingQueue<Integer> q = new BlockingQueue<>(1);
        try(ExecutorService service = Executors.newSingleThreadExecutor()){
            Future<?> f = service.submit(q::dequeue);
            Thread.sleep(200);

            assertFalse(f.isDone(), "Не блокируется");
            q.enqueue(1);
            assertEquals(1, f.get(2, TimeUnit.SECONDS));
        }
    }

}
