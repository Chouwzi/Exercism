class SpaceAge {

    private final double seconds;
    private final double earthSeconds = 31557600;
    SpaceAge(double seconds) {
        this.seconds = seconds;
    }

    double getSeconds() {
        return seconds;
    }

    double onEarth() {
        return seconds / earthSeconds;
    }

    double onMercury() {
        return seconds / (earthSeconds * 0.2408467);
    }

    double onVenus() {
        return seconds / (earthSeconds * 0.61519726);
    }

    double onMars() {
        return seconds / (earthSeconds * 1.8808158);
    }

    double onJupiter() {
        return seconds / (earthSeconds * 11.862615);
    }

    double onSaturn() {
        return seconds / (earthSeconds * 29.447498);
    }

    double onUranus() {
        return seconds / (earthSeconds * 84.016846);
    }

    double onNeptune() {
        return seconds / (earthSeconds * 164.79132);
    }
}
