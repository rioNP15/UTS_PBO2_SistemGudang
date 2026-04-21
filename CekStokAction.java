package uts;
public class CekStokAction implements InventoryAction {
    @Override
    public void execute(ItemBarang item, int qty) {
        System.out.println("[INFO] Menampilkan status barang saat ini:");
        item.printStatus();
    }
}
