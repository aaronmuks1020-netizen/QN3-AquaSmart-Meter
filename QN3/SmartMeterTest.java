public class SmartMeterTest {

   
    public void testLoadingTokenReopensClosedValve() {
        // Start with 0 balance, so valve is closed
        SmartMeter meter = new SmartMeter("KIS-001", 0.0);
        assertFalse(meter.isValveOpen(), "Valve should initially be closed with 0 balance.");

        // Act: Load a token
        meter.loadToken(5000.0);

        // Assert
        assertTrue(meter.isValveOpen(), "Loading a token must re-open a closed valve.");
        assertEquals(5000.0, meter.getCreditBalance(), 0.001);
    }

    
    public void testConsumptionBeyondAvailableCreditClosesValve() {
        // Start with UGX 100 balance (enough for exactly 2 Litres)
        SmartMeter meter = new SmartMeter("KIS-002", 100.0);
        assertTrue(meter.isValveOpen());

        // Act: Try to consume 3 Litres (Costs UGX 150, which exceeds UGX 100)
        boolean status = meter.recordConsumption(3.0);

        // Assert
        assertFalse(status, "Consumption request should be blocked/returned false.");
        assertEquals(0.0, meter.getCreditBalance(), 0.001, "Credit balance should drop to 0.");
        assertFalse(meter.isValveOpen(), "Valve must automatically close when credit is exhausted.");
    }
}
