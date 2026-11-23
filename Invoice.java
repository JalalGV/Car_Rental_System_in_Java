
public class Invoice {
	private int invoiceId;
	private Reservation reservation;
	private double totalAmount;
	private boolean paid;
	private static final double TAX_RATE  = 0.10;
	
	
	public Invoice(int invoiceId, Reservation reservation) {
		
		this.invoiceId = invoiceId;
		this.reservation = reservation;
		this.paid = false;
        this.totalAmount = 0;
	}


	public int getInvoiceId() {
		return invoiceId;
	}


	public Reservation getReservation() {
		return reservation;
	}


	public double getTotalAmount() {
		return totalAmount;
	}


	public boolean isPaid() {
		return paid;
	}
	
	
	public double calculateFinalAmount() {
		totalAmount = reservation.calculateTotal() * (1 + TAX_RATE);
        return totalAmount;
	}
	
	public void markAsPaid () {
		paid = true;
	}
	
	public String printInvoice() {
        return "Invoice #" + invoiceId + "\n"
                + reservation.getReservationDetails() + "\n"
                + "Total (incl. tax): " + calculateFinalAmount() + "\n"
                + "Paid: " + (paid ? "Yes" : "No");
    }

    @Override
    public String toString() {
        return "Invoice #" + invoiceId + " - " + totalAmount + (paid ? " (paid)" : " (unpaid)");
    }
	
	
}
