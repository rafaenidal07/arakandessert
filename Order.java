import java.util.ArrayList;

// Order menyimpan item dan buat semua pengiraan (dalam sen)
public class Order {
    public static final int SST_PERCENT = 6; // tukar ke 0 jika kedai tidak kena SST

    private ArrayList<OrderItem> items = new ArrayList<>();

    // Item sama akan tambah kuantiti, bukan baris baru
    public void add(MenuItem item) {
        for (OrderItem line : items) {
            if (line.getItem() == item) {
                line.increase();
                return;
            }
        }
        items.add(new OrderItem(item));
    }

    public void decrease(int index) {
        OrderItem line = items.get(index);
        line.decrease();
        if (line.getQuantity() == 0) items.remove(index);
    }

    public void remove(int index) { items.remove(index); }
    public void clear() { items.clear(); }
    public boolean isEmpty() { return items.isEmpty(); }
    public ArrayList<OrderItem> getItems() { return items; }

    public long getSubtotal() {
        long subtotal = 0;
        for (OrderItem line : items) subtotal += line.getLineTotal();
        return subtotal;
    }

    public long getTax() {
        return Math.round(getSubtotal() * SST_PERCENT / 100.0);
    }

    // Bayaran tunai digenapkan ke 5 sen terdekat
    public long getTotal() {
        return Math.round((getSubtotal() + getTax()) / 5.0) * 5;
    }

    public long getRounding() {
        return getTotal() - getSubtotal() - getTax();
    }

    public static String rm(long sen) {
        return String.format("%sRM%d.%02d", sen < 0 ? "-" : "",
                Math.abs(sen) / 100, Math.abs(sen) % 100);
    }

    // Ringkasan untuk pengesahan dan resit
    public String getSummary() {
        StringBuilder s = new StringBuilder();
        for (OrderItem line : items) {
            s.append(String.format("%-18s x%-3d %10s%n", line.getItem().getName(),
                    line.getQuantity(), rm(line.getLineTotal())));
        }
        s.append("----------------------------------\n");
        s.append(String.format("%-23s %10s%n", "Subtotal", rm(getSubtotal())));
        s.append(String.format("%-23s %10s%n", "SST " + SST_PERCENT + "%", rm(getTax())));
        s.append(String.format("%-23s %10s%n", "Pelarasan", rm(getRounding())));
        s.append(String.format("%-23s %10s%n", "JUMLAH", rm(getTotal())));
        return s.toString();
    }
}
