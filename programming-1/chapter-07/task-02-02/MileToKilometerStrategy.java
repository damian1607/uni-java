class MileToKilometerStrategy extends ConversionStrategy {

    private static final double KILOMETERS_PER_MILE = 1.609344;

    @Override
    public double convert(double value) {
        return value * KILOMETERS_PER_MILE;
    }
}
