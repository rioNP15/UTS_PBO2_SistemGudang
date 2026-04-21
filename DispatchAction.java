package uts;
public class DispatchAction implements InventoryAction {
    @Override
    public void execute(ItemBarang item, int qty) {
        if (item.getStockQty() >= qty) {
            System.out.println("[DISPATCH] Memproses pengiriman " + qty + " unit " + item.getItemName() + ".");
            item.setStockQty(item.getStockQty() - qty);
        } else {
            System.out.println("[FAILED] Insufficient stock. Sisa stok " + item.getItemName() + " saat ini: " + item.getStockQty());
        }
    }
}
