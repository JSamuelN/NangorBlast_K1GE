/*
 * NIM  : 18225097
 * Nama : Fayza Kamilia
 */
package nangorblast.core;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Bus event sederhana (Observer). Publish aman dipanggil dari game-loop,
 * subscribe/unsubscribe boleh dari thread lain.
 */
public final class EventBus<E> {

    private final List<Subscriber<? super E>> subscribers = new CopyOnWriteArrayList<>();

    public void subscribe(Subscriber<? super E> subscriber) {
        subscribers.add(Objects.requireNonNull(subscriber));
    }

    public void unsubscribe(Subscriber<? super E> subscriber) {
        subscribers.remove(subscriber);
    }

    public void publish(E event) {
        for (Subscriber<? super E> subscriber : subscribers) {
            subscriber.onEvent(event);
        }
    }
}
