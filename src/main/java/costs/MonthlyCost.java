package costs;

/**
 * Cost for a whole month (one bill).
 *
 * @author Samuel Sharpe
 */
public class MonthlyCost extends CostRecord {

    public MonthlyCost(String recordId, String date, double kWhUsed, double ratePerKWh) {
        super(recordId, date, kWhUsed, ratePerKWh);
    }

    @Override
    public String getType() {
        return "Monthly";
    }

    // also shows roughly what it costs per day
    @Override
    public String getCostSummary() {
        double perDay = calculateCost() / 30;
        return "Monthly bill from " + getDate() + ": " + getKWhUsed() + " kWh x €" + getRatePerKWh()
                + " = €" + String.format("%.2f", calculateCost())
                + " (about €" + String.format("%.2f", perDay) + " a day)";
    }
}
