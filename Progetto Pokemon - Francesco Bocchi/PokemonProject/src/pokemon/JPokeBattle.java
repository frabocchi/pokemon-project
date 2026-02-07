package pokemon;

/**
 * La classe che contiene il main.
 * @author Francesco Bocchi
 */
public class JPokeBattle {
	
	/**
	 * main
	 * @param args args
	 */
	public static void main(String[] args) {

        // Inizializza il modello con un nome iniziale
        Model model = new Model();

        // Inizializza la vista
        View view = new View();

        // Inizializza il controller
        @SuppressWarnings("unused")
		Controller controller = new Controller(model, view);
	}
}
