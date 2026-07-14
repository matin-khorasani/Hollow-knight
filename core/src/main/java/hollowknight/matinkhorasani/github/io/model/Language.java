package hollowknight.matinkhorasani.github.io.model;

public enum Language {
    ENGLISH("English"),
    GERMAN("Deutsch");

    private final String label;

    Language(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    public Language next() {
        Language[] values = values();
        return values[(this.ordinal() + 1) % values.length];
    }
}
