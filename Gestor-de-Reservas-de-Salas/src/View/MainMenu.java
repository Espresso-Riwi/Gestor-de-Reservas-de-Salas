package View;

import java.text.MessageFormat;

import javax.swing.JOptionPane;

public class MainMenu {
    
    public void showMenu(){
        ReserveView reserveView = new ReserveView();
        String[] options = {"Create reserve","Search reserve","list reserve","Delete reserve", "Exit"};
        String opt;
        do {
            
        
        opt = (String) JOptionPane.showInputDialog(null,"Choose an option", "Main Menu", -1, null, options, options[0]);
        switch (opt) {
            case "Create reserve":
                reserveView.createReserve();
                break;
            case "Search reserve":
                reserveView.searchReserve();
                break;
            
            case "list reserve":
                reserveView.listReserve();
                break;
            
            case "Delete reserve":
                reserveView.cancelReserve();
                break;
            
            case "Exit":
                break;

            default:
                JOptionPane.showMessageDialog(null,"Invalid input", "Error",0);

                break;
        }
        } while (!opt.equals("Exit"));
    }
}
