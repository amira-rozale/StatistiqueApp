package strategie;

public class StrategieFactory {

    public static MethodeStatistique creerStrategie(TypeStatistique type) {

        switch (type) {
            case MOYENNE: return new Moyenne();
            case MEDIANE: return new Mediane();
            case ECART_TYPE: return new EcartType();
            case CORRELATION: return new Correlation();
            case REGRESSION: return new RegressionLineaire();
            default:
                throw new IllegalArgumentException("Type inconnu");
        }
    }
}
