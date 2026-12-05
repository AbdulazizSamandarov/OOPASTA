public class OrderDraft {
    private PastaItem item;

    public OrderDraft(PastaItem item) {
        this.item = item;
    }

    public PastaItem getItem() {
        return item;
    }

    public void addExtraCheese() {
        item = new ExtraCheese(item);
    }

    public void addExtraMushrooms() {
        item = new ExtraMushrooms(item);
    }

    public Memento save() {
        return new Memento(item);
    }

    public void restore(Memento snapshot) {
        item = snapshot.savedItem;
    }

    public static final class Memento {
        private final PastaItem savedItem;

        private Memento(PastaItem savedItem) {
            this.savedItem = savedItem;
        }
    }
}