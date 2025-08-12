
package com.chefswar.domain.order;
public class BillBreakdown {
    public final double baseTotal;
    public final double addOnTotal;
    public final double discountedSubtotal;
    public final double gst;
    public final double grandTotal;
    public final String discountLabel;

    public BillBreakdown(double baseTotal, double addOnTotal,
                         double discountedSubtotal, double gst,
                         double grandTotal, String discountLabel) {
        this.baseTotal = baseTotal; this.addOnTotal = addOnTotal;
        this.discountedSubtotal = discountedSubtotal;
        this.gst = gst; this.grandTotal = grandTotal;
        this.discountLabel = discountLabel;
    }
}
