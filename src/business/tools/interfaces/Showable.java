package business.tools.interfaces;

public interface Showable {
    @SuppressWarnings("unused")
    default void show() {
        System.out.println(this);
    }
}
