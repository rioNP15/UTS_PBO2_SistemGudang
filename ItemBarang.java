package uts;
public class ItemBarang {
    private String itemCode;
    private String itemName;
    private int stockQty;

    public ItemBarang(String itemCode, String itemName, int initialStock) {
        this.itemCode = itemCode;
        this.itemName = itemName;
        this.stockQty = initialStock;
    }

    public String getItemName() { 
        return itemName; 
    }
    
    public int getStockQty() { 
        return stockQty; 
    }
    
    public void setStockQty(int stockQty) { 
        this.stockQty = stockQty; 
    }

    public void printStatus() {
        System.out.println("[INFO] " + itemCode + " - " + itemName + " | Current Stock: " + stockQty);
    }
}
