package uts;
public class RestockAction implements InventoryAction {
    @Override
    public void execute(ItemBarang item, int qty) {
        System.out.println("[RESTOCK] Memasukkan " + qty + " unit " + item.getItemName() + " ke dalam sistem.");
        item.setStockQty(item.getStockQty() + qty);
    }
}
