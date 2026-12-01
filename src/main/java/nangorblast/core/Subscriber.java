/*
 * NIM  : 18225097
 * Nama : Fayza Kamilia
 */
package nangorblast.core;

/** Penerima event pada {@link EventBus} (Observer). */
@FunctionalInterface
public interface Subscriber<E> {

    void onEvent(E event);
}
