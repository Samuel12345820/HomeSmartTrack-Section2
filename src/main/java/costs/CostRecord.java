package costs;

/**
 * Parent class. One electricity reading.
 *
 * @author Samuel Sharpe
 */
public class CostRecord implements CostCalculable {

    private String recordId;
    private String date;
    private double kWhUsed;
    private double ratePerKWh;

    public CostRecord(String recordId, String date, double kWhUsed, double ratePerKWh) {
        this.recordId = recordId;
        this.date = date;
        this.kWhUsed = kWhUsed;
        this.ratePerKWh = ratePerKWh;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getDate() {
        return date;
    }

    public double getKWhUsed() {
        return kWhUsed;
    }

    public double getRatePerKWh() {
        return ratePerKWh;
    }

    @Override
    public double calculateCost() {
        return kWhUsed * ratePerKWh;
    }

    // overridden in DailyCost and MonthlyCost
    public String getType() {
        return "General";
    }

    // overridden in DailyCost and MonthlyCost
    public String getCostSummary() {
        return "Cost on " + date + ": €" + String.format("%.2f", calculateCost());
    }

    // e.g. Daily,R1,12/11/2026,12.5,0.4
    public String toFileString() {
        return getType() + "," + recordId + "," + date + "," + kWhUsed + "," + ratePerKWh;
    }
}
