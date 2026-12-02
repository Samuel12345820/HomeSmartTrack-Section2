package costs;

/**
 * Cost for one day.
 *
 * @author Samuel Sharpe
 */
public class DailyCost extends CostRecord {

    public DailyCost(String recordId, String date, double kWhUsed, double ratePerKWh) {
        super(recordId, date, kWhUsed, ratePerKWh);
    }

    @Override
    public String getType() {
        return "Daily";
    }

    @Override
    public String getCostSummary() {
        return "Daily cost on " + getDate() + ": " + getKWhUsed() + " kWh x €" + getRatePerKWh()
                + " = €" + String.format("%.2f", calculateCost());
    }
}
