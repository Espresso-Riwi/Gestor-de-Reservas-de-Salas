package view.Reserve;

import util.ViewMessages;

public class ReserveMenu {

    private ReserveView reserveView;

    public ReserveMenu(ReserveView reserveView) {
        this.reserveView = reserveView;
    }

    public void reserveMenu(){
        String[] options = {"Show all reserves", "Create a reserve"};
        String option = ViewMessages.showInputOptions("Choose an option", "Room menu", options);

        switch (option){
            case "Create a reserve":
                reserveView.createReserve();
                break;
            case "Show all reserves":
                reserveView.showAllReserves();
                break;
        }
    }
}
