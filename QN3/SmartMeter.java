public class SmartMeter {
    // i. Private fields
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    // ii. Constructor
    public SmartMeter(String meterId, double openingCreditBalance) {
        this.meterId = meterId;
        this.creditBalance = openingCreditBalance;
        // The valve opens if there is an opening balance, otherwise remains closed
        this.valveOpen = openingCreditBalance > 0;
    }

    // iii. Method to load a token
    public double loadToken(double amount) {
        if (amount > 0) {
            this.creditBalance += amount;
            this.valveOpen = true; // Re-opens the valve if it was closed
        }
        return this.creditBalance;
    }

    // iv. Method to record consumption (1 Litre = UGX 50)
    public boolean recordConsumption(double litres) {
        // If the valve is closed or bad input, no water is dispensed
        if (!this.valveOpen || litres <= 0) {
            return false;
        }

        double cost = litres * 50.0;

        if (this.creditBalance >= cost) {
            this.creditBalance -= cost;
            return true;
        } else {
            // Consumption beyond available credit or exact exhaustion
            this.creditBalance = 0;
            this.valveOpen = false; // Automatically closes the valve
            return false; 
        }
    }

    // Getters for testing and encapsulation verification purposes
    public String getMeterId() {
        return meterId;
    }

    public double getCreditBalance() {
        return creditBalance;
    }

    public boolean isValveOpen() {
        return valveOpen;
    }
}
