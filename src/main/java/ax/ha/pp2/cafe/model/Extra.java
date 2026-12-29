package ax.ha.pp2.cafe.model;

/** Tilläggen till drycker. Ett tillägg är bara data: ett namn och ett pris i cent. */
public enum Extra {
    EXTRA_SHOT("extra shot", 60),
    OAT_MILK("havremjölk", 40),
    SYRUP("sirap", 50);

    private final String label;
    private final long priceCents;

    Extra(String label, long priceCents) {
        this.label = label;
        this.priceCents = priceCents;
    }

    public String label() {
        return label;
    }

    public long priceCents() {
        return priceCents;
    }
}
