import controller.CalculaController;
import model.Calculo;
import view.CalculaView;

public class App {

    public static void main(String[] args) {
        Calculo model = new Calculo();
        CalculaView view = new CalculaView();
        new CalculaController(model, view);
        view.setVisible(true);
    }
}
