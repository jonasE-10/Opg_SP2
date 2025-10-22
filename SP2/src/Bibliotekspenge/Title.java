package Bibliotekspenge;

public abstract class Title {
    private String title;
    private String literatureType;
    private static final double RATE = 0.067574;

    public Title(String title, String literatureType) {
        this.title = title;
        this.literatureType = literatureType;
    }
    public double calculateRoyalty(){
        return calculatePoints()*RATE;
    }
    protected double calculatePoints(){
        return 0;
    }
    protected double convertLiteratureType(){
        try {
            if (literatureType == "BI"){
                return 3;
            } else if (literatureType == "TE") {
                return 3;
            } else if (literatureType == "LYRIK") {
                return 6;
            } else if (literatureType == "SKØN") {
                return 1.7;
            } else if (literatureType == "FAG") {
                return 1;
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return 0;
    }
}
