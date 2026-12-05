public abstract class PastaDecorator implements PastaItem {
    private final PastaItem base;
    private final String toppingName;
    private final int toppingPriceInCents;

    protected PastaDecorator(PastaItem base, String toppingName, int toppingPriceInCents) {
        this.base = base;
        this.toppingName = toppingName;
        this.toppingPriceInCents = toppingPriceInCents;
    }

    @Override
    public String getName() {
        return base.getName() + " with " + toppingName;
    }

    @Override
    public int getPriceInCents() {
        return base.getPriceInCents() + toppingPriceInCents;
    }
}