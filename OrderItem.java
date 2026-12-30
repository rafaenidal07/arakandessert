// Satu baris dalam troli: item + kuantiti
public class OrderItem {
    private MenuItem item;
    private int quantity = 1;

    public OrderItem(MenuItem item) { this.item = item; }

    public MenuItem getItem() { return item; }
    public int getQuantity() { return quantity; }
    public void increase() { quantity++; }
    public void decrease() { quantity--; }

    // Kira dalam sen supaya tiada ralat perpuluhan
    public long getLineTotal() {
        return Math.round(item.getPrice() * 100) * quantity;
    }
}
