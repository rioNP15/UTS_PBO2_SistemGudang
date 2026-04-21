package uts;
public class ActionFactory {
    public static InventoryAction createAction(int command) {
        switch (command) {
            case 1:
                return new RestockAction();
            case 2:
                return new DispatchAction();
            case 3:
                return new CekStokAction();
            default:
                return null;
        }
    }
}
