public class Pasta implements PastaItem {
    private final String name;
    private final int priceInCents;

    public Pasta(String name, int priceInCents) {
        this.name = name;
        this.priceInCents = priceInCents;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getPriceInCents() {
        return priceInCents;
    }
}