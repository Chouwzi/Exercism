class Acronym {
    private final String phrase;
    Acronym(String phrase) {
        this.phrase = phrase;
    }

    String get() {
        String acronym = "";
        String[] chars = phrase.split("[ -]+");
        for (String c : chars) {
            acronym += c
                .replace("_", "")
                .substring(0, 1)
                .toUpperCase();
        }
        return acronym;
    }

}
