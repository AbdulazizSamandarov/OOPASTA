import java.util.List;

public final class PastaMenu {
    private static final PastaMenu INSTANCE = new PastaMenu();

    private final List<PastaItem> dishes;

    private PastaMenu() {
        dishes = List.of(
                new Pasta("Spaghetti Carbonara", 1250),
                new Pasta("Penne Pesto", 1100)
        );
    }

    public static PastaMenu getInstance() {
        return INSTANCE;
    }

    public List<PastaItem> getDishes() {
        return dishes;
    }
}