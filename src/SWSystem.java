import java.util.ArrayList;

public class SWSystem {
    private String name;
    private String category;
    private String version;
    private ArrayList<QualityDimension> dimensions;

    public SWSystem(String name, String category, String version) {
        this.name = name;
        this.category = category;
        this.version = version;
        this.dimensions = new ArrayList<>();
    }

    public void addDimension(QualityDimension qd) {
        dimensions.add(qd);
    }


    public double calculateOverallScore() {
        double totalWeightedScore = 0.0;
        double totalWeight = 0.0;
        for (QualityDimension qd : dimensions) {
            totalWeightedScore += qd.calculateDimensionScore() * qd.getWeight();
            totalWeight += qd.getWeight();
        }
        return totalWeight == 0 ? 0 : totalWeightedScore / totalWeight;
    }

    public QualityDimension findWeakestDimension() {
        if (dimensions.isEmpty()) return null;
        QualityDimension weakest = dimensions.get(0);
        for (QualityDimension qd : dimensions) {
            if (qd.calculateDimensionScore() < weakest.calculateDimensionScore()) {
                weakest = qd;
            }
        }
        return weakest;
    }

    public void printReport() {
        System.out.println("========================================");
        System.out.println("SOFTWARE QUALITY EVALUATION REPORT (ISO/IEC 25010)");
        System.out.println("System: " + name + " v" + version + " (" + category + ")");
        System.out.println("========================================");

        for (QualityDimension qd : dimensions) {
            System.out.printf("--- %s [%s] (Weight: %.0f) ---\n", 
                qd.getName(), qd.getIsoCode(), qd.getWeight());
            for (Criterion c : qd.getCriteria()) {
                String dir = c.getDirection().equals("higher") ? "Higher" : "Lower";
                System.out.printf("%s: %.1f %s -> Score: %.1f (%s is better)\n",
                    c.getName(), c.getMeasuredValue(), c.getUnit(),
                    c.calculateScore(), dir);
            }
            System.out.printf(">> Dimension Score: %.1f/5 [%s]\n",
                qd.calculateDimensionScore(), qd.getQualityLabel());
        }

        double overall = calculateOverallScore();
        String overallLabel;
        if (overall >= 4.5) overallLabel = "Excellent Quality";
        else if (overall >= 3.5) overallLabel = "Good Quality";
        else if (overall >= 2.5) overallLabel = "Needs Improvement";
        else overallLabel = "Poor Quality";

        System.out.println("========================================");
        System.out.printf("OVERALL QUALITY SCORE: %.1f/5 [%s]\n", overall, overallLabel);
        System.out.println("========================================");

        QualityDimension weakest = findWeakestDimension();
        if (weakest != null) {
            System.out.println("GAP ANALYSIS (ISO/IEC 25010)");
            System.out.println("========================================");
            System.out.println("Weakest Characteristic : " + weakest.getName() + " [" + weakest.getIsoCode() + "]");
            System.out.printf("Score: %.1f/5 | Gap: %.1f\n",
                weakest.calculateDimensionScore(), weakest.calculateGap());
            System.out.println("Level: " + weakest.getQualityLabel());
            System.out.println(">> This characteristic requires the most improvement.");
            System.out.println("========================================");
        }
    }

    public String getName() { 
        return name;
     }
     
    public ArrayList<QualityDimension> getDimensions() { 
        return dimensions;
     }

}