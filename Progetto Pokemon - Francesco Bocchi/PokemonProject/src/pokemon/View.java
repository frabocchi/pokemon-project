package pokemon;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.Observable;
import java.util.Observer;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.border.Border;

/**
 * La View
 * @author Francesco Bocchi
 */
@SuppressWarnings("deprecation")
public class View implements Observer{
	//campi
	private Border borderInfo = BorderFactory.createLineBorder(Color.BLACK, 5);
	private Border borderTxt = BorderFactory.createLineBorder(Color.ORANGE, 5);
	private final int LARGHEZZA = 512, ALTEZZA = 600;
	private CardLayout managerCardLayout;
	private JComboBox<EnumPokemon> selettoreSlot0, selettoreSlot1, selettoreSlot2,
								   selettoreSlot3, selettoreSlot4, selettoreSlot5;
	private ImageIcon imgPokeUser, imgPokeNPC;
	private JPanel manager, pnlVitaUser, pnlVitaNPC;
	private JLabel lblPokemonUser, lblPokemonNPC, lblVitaUser, lblVitaNPC, lblTxtFinale;
	private JTextArea txtArea, txtNomeGiocatore, txtRecord;
	private JButton btnConfermaModificaSquadra, btnAnnullaModificaSquadra,
					btnMossa1, btnMossa2, btnMossa3, btnMossa4,
					btnImparaMossa, btnDimenticaMossa,btnEvoluzione,
					btnCambiaPokemon, btnNuovaPartita,
					btnSlot0, btnSlot1, btnSlot2, btnSlot3, btnSlot4, btnSlot5,
					btnDim1, btnDim2, btnDim3, btnDim4, btnStart, btnRecord;

	/**
	 * Costruttore
	 */
	public View() {
		JFrame frame = new JFrame();
		managerCardLayout = new CardLayout();
		manager = new JPanel(managerCardLayout);
		frame.setTitle("Pokemon - Francesco Bocchi");
		frame.setSize(LARGHEZZA, ALTEZZA);
		
		pnlMenuPrincipale();
		pnlModificaSquadra();
		pnlCampoBattaglia();
		pnlCambiaPokemon();
		pnlEndGame();
		pnlDimenticaMossa();
		pnlRecord();
		
		frame.add(manager);
		frame.setLocationRelativeTo(null);
		Image icon = new ImageIcon(JPokeBattle.class.getResource("pokeball.png")).getImage();
		frame.setIconImage(icon);
		//volendo si puo' impedire il ridimensionamento della finestra di gioco senza creare nessun problema.
		//frame.setResizable(false); 
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}

	/**pannello menu principale*/
	public void pnlMenuPrincipale() {
		JPanel pnlMenu= new JPanel();
		pnlMenu.setLayout(new BoxLayout(pnlMenu, BoxLayout.Y_AXIS));
		//icona
		ImageIcon imgIcona = new ImageIcon(getClass().getClassLoader().getResource("logo.png"));
		JLabel lblLogo = new JLabel(imgIcona);
		lblLogo.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlMenu.add(lblLogo);
		//txt Area
		JPanel pnlTxtNome = new JPanel();
		JLabel lblInsNomeGiocatore = new JLabel("inserisci nome giocatore:");
		lblInsNomeGiocatore.setFont(new Font("Arial", Font.BOLD, 13));
		pnlTxtNome.add(lblInsNomeGiocatore);
		pnlTxtNome.setLayout(new FlowLayout());
		pnlTxtNome.setMaximumSize(new Dimension(LARGHEZZA/2, 60));
		pnlTxtNome.setBorder(borderTxt);
		txtNomeGiocatore = new JTextArea("sconosciuto");
		txtNomeGiocatore.addMouseListener(new MouseListener() {
			@Override
			public void mouseClicked(MouseEvent e) {
		        if (e.getButton() == MouseEvent.BUTTON1 && e.getSource() == txtNomeGiocatore) {
		        	txtNomeGiocatore.setText("");
		        }
			}
			@Override
			public void mousePressed(MouseEvent e) {}
			@Override
			public void mouseReleased(MouseEvent e) {}
			@Override
			public void mouseEntered(MouseEvent e) {}
			@Override
			public void mouseExited(MouseEvent e) {}
		});		
		txtNomeGiocatore.setFont(new Font("Arial", Font.BOLD, 13));
		pnlTxtNome.add(txtNomeGiocatore);
		pnlMenu.add(pnlTxtNome);
		//bottone start
		btnStart = new JButton("START");
		btnStart.setFont(new Font("Arial", Font.BOLD, 15));
		btnStart.setBackground(Color.ORANGE);
		btnStart.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlMenu.add(Box.createRigidArea(new Dimension(0, 25)));
		pnlMenu.add(btnStart);
		//bottone record
		btnRecord = new JButton("RECORD");
		btnRecord.setFont(new Font("Arial", Font.BOLD, 13));
		btnRecord.setBackground(Color.ORANGE);
		btnRecord.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlMenu.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlMenu.add(btnRecord);
		
		manager.add(pnlMenu, EnumSchermate.MENU.toString());
	}
	
	/**pannello modifica squadra*/
	public void pnlModificaSquadra() {
		JPanel pnlModificaSquadra = new JPanel();
		pnlModificaSquadra.setLayout(new BoxLayout(pnlModificaSquadra, BoxLayout.Y_AXIS));
		JLabel txtSquadra = new JLabel("MODIFICA SQUADRA");
		txtSquadra.setFont(new Font("Arial", Font.BOLD, 16));
		txtSquadra.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlModificaSquadra.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlModificaSquadra.add(txtSquadra);
		pnlModificaSquadra.add(Box.createRigidArea(new Dimension(0, 20)));
		//selettori
		JPanel pnlSelettori = new JPanel();
		selettoreSlot0 = new JComboBox<EnumPokemon>();
		for(int i=0; i<EnumPokemon.values().length; i++){
			selettoreSlot0.addItem(EnumPokemon.values()[i]);
		}
		selettoreSlot0.setBackground(Color.WHITE);
		pnlSelettori.add(selettoreSlot0);
		
		selettoreSlot1 = new JComboBox<EnumPokemon>();
		selettoreSlot1.addItem(null);
		for(int i=0; i<EnumPokemon.values().length; i++){
			selettoreSlot1.addItem(EnumPokemon.values()[i]);
		}
		selettoreSlot1.setBackground(Color.WHITE);
		pnlSelettori.add(selettoreSlot1);
		
		selettoreSlot2 = new JComboBox<EnumPokemon>();
		selettoreSlot2.addItem(null);
		for(int i=0; i<EnumPokemon.values().length; i++){
			selettoreSlot2.addItem(EnumPokemon.values()[i]);
		}
		selettoreSlot2.setBackground(Color.WHITE);
		pnlSelettori.add(selettoreSlot2);
		
		selettoreSlot3 = new JComboBox<EnumPokemon>();
		selettoreSlot3.addItem(null);
		for(int i=0; i<EnumPokemon.values().length; i++){
			selettoreSlot3.addItem(EnumPokemon.values()[i]);
		}
		selettoreSlot3.setBackground(Color.WHITE);
		pnlSelettori.add(selettoreSlot3);
		
		selettoreSlot4 = new JComboBox<EnumPokemon>();
		selettoreSlot4.addItem(null);
		for(int i=0; i<EnumPokemon.values().length; i++){
			selettoreSlot4.addItem(EnumPokemon.values()[i]);
		}
		selettoreSlot4.setBackground(Color.WHITE);
		pnlSelettori.add(selettoreSlot4);
		
		selettoreSlot5 = new JComboBox<EnumPokemon>();
		selettoreSlot5.addItem(null);
		for(int i=0; i<EnumPokemon.values().length; i++){
			selettoreSlot5.addItem(EnumPokemon.values()[i]);
		}
		selettoreSlot5.setBackground(Color.WHITE);
		pnlSelettori.add(selettoreSlot5);
		pnlModificaSquadra.add(pnlSelettori);
		
		//bottoni annulla e conferma
		JPanel pnlConfermaAnnulla = new JPanel();
		btnAnnullaModificaSquadra = new JButton("ANNULLA");
		btnAnnullaModificaSquadra.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		btnAnnullaModificaSquadra.setFont(new Font("Arial", Font.BOLD, 13));
		btnAnnullaModificaSquadra.setBackground(Color.ORANGE);
		pnlConfermaAnnulla.add(btnAnnullaModificaSquadra);
		btnConfermaModificaSquadra = new JButton("CONFERMA");
		btnConfermaModificaSquadra.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		btnConfermaModificaSquadra.setFont(new Font("Arial", Font.BOLD, 13));
		btnConfermaModificaSquadra.setBackground(Color.ORANGE);
		pnlConfermaAnnulla.add(btnConfermaModificaSquadra);
		pnlModificaSquadra.add(pnlConfermaAnnulla);
		
		manager.add(pnlModificaSquadra, EnumSchermate.MODIFICA_SQUADRA.toString());
	}
	
	/**pannello campo di battaglia*/
	public void pnlCampoBattaglia(){	
		JPanel pnlGame= new JPanel();
		pnlGame.setLayout(new BoxLayout(pnlGame, BoxLayout.Y_AXIS));
		
		//PANNELLO CAMPO DI BATTAGLIA
		JPanel pnlCampoBattaglia= new JPanel();
		pnlCampoBattaglia.setLayout(new BoxLayout(pnlCampoBattaglia, BoxLayout.X_AXIS));
		JLabel lblCampoBattaglia = new JLabel();
		ImageIcon imageCampo = new ImageIcon(getClass().getClassLoader().getResource("campo.png"));
		lblCampoBattaglia.setIcon(imageCampo);
		//pannello pokemonUser
		JPanel pnlPokemonUser = new JPanel();
		pnlPokemonUser.setLayout(new BorderLayout());
		pnlPokemonUser.setOpaque(false);
		pnlPokemonUser.setBounds(65, 100, 200, 200);
		lblPokemonUser = new JLabel(imgPokeUser);
		pnlPokemonUser.add(lblPokemonUser, BorderLayout.CENTER);
		lblCampoBattaglia.add(pnlPokemonUser);
		//pannello pokemonNPC
		JPanel pnlPokemonNPC = new JPanel();
		pnlPokemonNPC.setLayout(new BorderLayout());
		pnlPokemonNPC.setOpaque(false);
		pnlPokemonNPC.setBounds(250, 10, 200, 200);
		lblPokemonNPC = new JLabel(imgPokeNPC);
		pnlPokemonNPC.add(lblPokemonNPC, BorderLayout.CENTER);
		lblCampoBattaglia.add(pnlPokemonNPC);
		//pannello vitaUser
		pnlVitaUser = new JPanel();
		pnlVitaUser.setLayout(new BoxLayout(pnlVitaUser, BoxLayout.Y_AXIS));
		pnlVitaUser.setOpaque(true);
		pnlVitaUser.setBounds(280, 200, 170, 50);
		pnlVitaUser.setBorder(borderInfo);
		lblVitaUser = new JLabel(" L."+" ("+"/"+")");
		lblVitaUser.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlVitaUser.add(Box.createRigidArea(new Dimension(0, 10)));
		pnlVitaUser.add(lblVitaUser);
		lblCampoBattaglia.add(pnlVitaUser);
		//pannello vitaNPC
		pnlVitaNPC = new JPanel();
		pnlVitaNPC.setLayout(new BoxLayout(pnlVitaNPC, BoxLayout.Y_AXIS));
		pnlVitaNPC.setOpaque(true);
		pnlVitaNPC.setBounds(80, 10, 170, 50);
		pnlVitaNPC.setBorder(borderInfo);
		lblVitaNPC = new JLabel(" L."+" ("+"/"+")");
		lblVitaNPC.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlVitaNPC.add(Box.createRigidArea(new Dimension(0, 10)));
		pnlVitaNPC.add(lblVitaNPC);
		lblCampoBattaglia.add(pnlVitaNPC);
		//aggiungo tutto al campo di battaglia
		pnlCampoBattaglia.add(lblCampoBattaglia);
		
		//PANNELLO AREA DI TESTO
		JPanel pnlTxt = new JPanel();
		pnlTxt.setLayout(new FlowLayout());
		pnlTxt.setMaximumSize(new Dimension(LARGHEZZA, 50));
		pnlTxt.setBorder(borderTxt);
		txtArea = new JTextArea();
		txtArea.setEditable(false);
		txtArea.setBackground(null);
		txtArea.setFont(new Font("Arial", Font.BOLD, 13));
		pnlTxt.add(txtArea);
		
		//PANELLO BOTTONI
		//bottoni mosse
		JPanel pnlMosse = new JPanel();
		btnMossa1 = new JButton();
		btnMossa1.setFont(new Font("Arial", Font.BOLD, 13));
		pnlMosse.add(btnMossa1);
		btnMossa2 = new JButton();
		btnMossa2.setFont(new Font("Arial", Font.BOLD, 13));
		pnlMosse.add(btnMossa2);
		btnMossa3 = new JButton();
		btnMossa3.setFont(new Font("Arial", Font.BOLD, 13));
		pnlMosse.add(btnMossa3);
		btnMossa4 = new JButton();
		btnMossa4.setFont(new Font("Arial", Font.BOLD, 13));
		pnlMosse.add(btnMossa4);
		//bottone impara mossa
		btnImparaMossa = new JButton("impara mossa");
		btnImparaMossa.setFont(new Font("Arial", Font.BOLD, 13));
		pnlMosse.add(btnImparaMossa);
		//bottone dimentica mossa
		btnDimenticaMossa = new JButton("Dimentica Mossa");
		btnDimenticaMossa.setFont(new Font("Arial", Font.BOLD, 13));
		btnDimenticaMossa.setBackground(Color.WHITE);
		pnlMosse.add(btnDimenticaMossa);
		//bottone evoluzione
		btnEvoluzione = new JButton("Evoluzione");
		btnEvoluzione.setFont(new Font("Arial", Font.BOLD, 13));
		pnlMosse.add(btnEvoluzione);
		//bottone cambia pokemon
		btnCambiaPokemon = new JButton("Cambia Pokemon");
		btnCambiaPokemon.setFont(new Font("Arial", Font.BOLD, 13));
		btnCambiaPokemon.setBackground(Color.WHITE);
		pnlMosse.add(btnCambiaPokemon);
		
		//AGGIUNTA DI TUTTI I PANELLI
		pnlGame.add(pnlCampoBattaglia);
		pnlGame.add(pnlTxt);
		pnlGame.add(pnlMosse);
		
		manager.add(pnlGame, EnumSchermate.GAME.toString());
	}
	
	/**pannello cambia pokemon*/
	public void pnlCambiaPokemon() {
		JPanel pnlCambiaPokemon = new JPanel();
		pnlCambiaPokemon.setLayout(new BoxLayout(pnlCambiaPokemon, BoxLayout.Y_AXIS));
		JLabel lblInfo = new JLabel("CAMBIA POKEMON");
		lblInfo.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		lblInfo.setFont(new Font("Arial", Font.BOLD, 16));
		pnlCambiaPokemon.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlCambiaPokemon.add(lblInfo);
		
		btnSlot0 = new JButton();
		btnSlot0.setFont(new Font("Arial", Font.BOLD, 13));
		btnSlot0.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlCambiaPokemon.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlCambiaPokemon.add(btnSlot0);
		
		btnSlot1 = new JButton();
		btnSlot1.setFont(new Font("Arial", Font.BOLD, 13));
		btnSlot1.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlCambiaPokemon.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlCambiaPokemon.add(btnSlot1);
		
		btnSlot2 = new JButton();
		btnSlot2.setFont(new Font("Arial", Font.BOLD, 13));
		btnSlot2.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlCambiaPokemon.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlCambiaPokemon.add(btnSlot2);
		
		btnSlot3 = new JButton();
		btnSlot3.setFont(new Font("Arial", Font.BOLD, 13));
		btnSlot3.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlCambiaPokemon.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlCambiaPokemon.add(btnSlot3);
		
		btnSlot4 = new JButton();
		btnSlot4.setFont(new Font("Arial", Font.BOLD, 13));
		btnSlot4.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlCambiaPokemon.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlCambiaPokemon.add(btnSlot4);
		
		btnSlot5 = new JButton();
		btnSlot5.setFont(new Font("Arial", Font.BOLD, 13));
		btnSlot5.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlCambiaPokemon.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlCambiaPokemon.add(btnSlot5);
		
		//bottone annulla
		JButton annulla2 = new JButton("ANNULLA");
		annulla2.addActionListener(e -> managerCardLayout.show(manager, EnumSchermate.GAME.toString()));
		annulla2.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		annulla2.setFont(new Font("Arial", Font.BOLD, 13));
		annulla2.setBackground(Color.WHITE);
		pnlCambiaPokemon.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlCambiaPokemon.add(annulla2);
		manager.add(pnlCambiaPokemon, EnumSchermate.CAMBIA_POKEMON.toString());
	}
	
	/**pannello end game*/
	public void pnlEndGame() {
		JPanel pnlEndGame = new JPanel();
		pnlEndGame.setLayout(new BoxLayout(pnlEndGame, BoxLayout.Y_AXIS));
		
		lblTxtFinale = new JLabel(" HAI SCONFITTO L'AVVERSARIO NUMERO: ");
		lblTxtFinale.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		lblTxtFinale.setFont(new Font("Arial", Font.BOLD, 16));
		pnlEndGame.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlEndGame.add(lblTxtFinale);

		btnNuovaPartita = new JButton("SFIDA UN NUOVO AVVERSARIO");
		btnNuovaPartita.setFont(new Font("Arial", Font.BOLD, 13));
		btnNuovaPartita.setBackground(Color.ORANGE);

		btnNuovaPartita.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlEndGame.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlEndGame.add(btnNuovaPartita);
		
		manager.add(pnlEndGame, EnumSchermate.END_GAME.toString());
	}
	
	/**pannello dimentica mossa*/
	public void pnlDimenticaMossa() {
		JPanel pnlDimenticaMossa = new JPanel();
		pnlDimenticaMossa.setLayout(new BoxLayout(pnlDimenticaMossa, BoxLayout.Y_AXIS));
		JLabel lblInfoDimentica = new JLabel("SELEZIONA UNA MOSSA DA DIMENTICARE");
		lblInfoDimentica.setFont(new Font("Arial", Font.BOLD, 16));
		lblInfoDimentica.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlDimenticaMossa.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlDimenticaMossa.add(lblInfoDimentica);
		
		btnDim1 = new JButton();
		btnDim1.setFont(new Font("Arial", Font.BOLD, 13));
		btnDim1.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlDimenticaMossa.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlDimenticaMossa.add(btnDim1);
		
		btnDim2 = new JButton();
		btnDim2.setFont(new Font("Arial", Font.BOLD, 13));
		btnDim2.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlDimenticaMossa.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlDimenticaMossa.add(btnDim2);
		
		btnDim3 = new JButton();
		btnDim3.setFont(new Font("Arial", Font.BOLD, 13));
		btnDim3.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlDimenticaMossa.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlDimenticaMossa.add(btnDim3);
		
		btnDim4 = new JButton();
		btnDim4.setFont(new Font("Arial", Font.BOLD, 13));
		btnDim4.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlDimenticaMossa.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlDimenticaMossa.add(btnDim4);
		
		//bottone annulla
		JButton annulla4 = new JButton("ANNULLA");
		annulla4.setFont(new Font("Arial", Font.BOLD, 13));
		annulla4.setBackground(Color.WHITE);
		annulla4.addActionListener(e -> managerCardLayout.show(manager, EnumSchermate.GAME.toString()));
		annulla4.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		pnlDimenticaMossa.add(Box.createRigidArea(new Dimension(0, 20)));
		pnlDimenticaMossa.add(annulla4);
		
		manager.add(pnlDimenticaMossa, EnumSchermate.DIMENTICA_MOSSA.toString());
	}
	
	/**pannello record*/
	public void pnlRecord() {
		JPanel pnlRecord = new JPanel();
		pnlRecord.setLayout(new BoxLayout(pnlRecord, BoxLayout.Y_AXIS));
		pnlRecord.add(Box.createRigidArea(new Dimension(0, 20)));
		JLabel lblRecord = new JLabel("RECORD");
		lblRecord.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		lblRecord.setFont(new Font("Arial", Font.BOLD, 16));
		pnlRecord.add(lblRecord);
		pnlRecord.add(Box.createRigidArea(new Dimension(0, 20)));
		JPanel pnlTxtRecord = new JPanel();
		txtRecord = new JTextArea();
		txtRecord.setEditable(false);
		txtRecord.setBackground(null);
		txtRecord.setFont(new Font("Arial", Font.BOLD, 13));
		pnlTxtRecord.add(txtRecord);
		pnlRecord.add(pnlTxtRecord);
		JButton btnIndietro = new JButton("INDIETRO");
		btnIndietro.setAlignmentX(JFrame.CENTER_ALIGNMENT);
		btnIndietro.setBackground(Color.ORANGE);
		btnIndietro.addActionListener(e -> managerCardLayout.show(manager, EnumSchermate.MENU.toString()));
		pnlRecord.add(btnIndietro);
		pnlRecord.add(Box.createRigidArea(new Dimension(0, 80)));
		manager.add(pnlRecord, EnumSchermate.RECORD.toString());
	}
	
	/** @return il card layout */
	public CardLayout getManagerCardLayout() {return managerCardLayout;}
	/** @return il manager */
	public JPanel getManager() {return manager;}
	/** @return	il selettore0 */
	public JComboBox<EnumPokemon> getSelettoreSlot0() {return selettoreSlot0;}
	/** @return	il selettore1 */
	public JComboBox<EnumPokemon> getSelettoreSlot1() {return selettoreSlot1;}
	/** @return	il selettore2 */
	public JComboBox<EnumPokemon> getSelettoreSlot2() {return selettoreSlot2;}
	/** @return	il selettore3 */
	public JComboBox<EnumPokemon> getSelettoreSlot3() {return selettoreSlot3;}
	/** @return	il selettore4 */
	public JComboBox<EnumPokemon> getSelettoreSlot4() {return selettoreSlot4;}
	/** @return	il selettore5 */
	public JComboBox<EnumPokemon> getSelettoreSlot5() {return selettoreSlot5;}
	/** @return il bottone Conferma Modifica Squadra */
	public JButton getBtnConfermaModificaSquadra() {return btnConfermaModificaSquadra;}
	/** @return il bottone Modifica Squadra */
	public JButton getBtnAnnullaModificaSquadra() {return btnAnnullaModificaSquadra;}
	/** @return il panel Vita User */
	public JPanel getPnlVitaUser() {return pnlVitaUser;}
	/** @return il panel Vita NPC */
	public JPanel getPnlVitaNPC() {return pnlVitaNPC;}
	/** @return	la label pokemon User */
	public JLabel getLblPokemonUser() {return lblPokemonUser;}
	/** @return	la label pokemon NPC */
	public JLabel getLblPokemonNPC() {return lblPokemonNPC;}
	/** @return	la label vita User */
	public JLabel getLblVitaUser() {return lblVitaUser;}
	/** @return	la label vita NPC */
	public JLabel getLblVitaNPC() {return lblVitaNPC;}
	/** @return	il bottone Mossa1 */
	public JButton getBtnMossa1() {return btnMossa1;}
	/** @return	il bottone Mossa2 */
	public JButton getBtnMossa2() {return btnMossa2;}
	/** @return	il bottone Mossa3 */
	public JButton getBtnMossa3() {return btnMossa3;}
	/** @return	il bottone Mossa4 */
	public JButton getBtnMossa4() {return btnMossa4;}
	/** @return	il bottone Dimentica Mossa1 */
	public JButton getBtnDim1() {return btnDim1;}
	/** @return	il bottone Dimentica Mossa2 */
	public JButton getBtnDim2() {return btnDim2;}
	/** @return	il bottone Dimentica Mossa3 */
	public JButton getBtnDim3() {return btnDim3;}
	/** @return	il bottone Dimentica Mossa4 */
	public JButton getBtnDim4() {return btnDim4;}
	/** @return	il bottone Impara Mossa */
	public JButton getBtnImparaMossa() {return btnImparaMossa;}
	/** @return	il bottone Dimentica Mossa */
	public JButton getBtnDimenticaMossa() {return btnDimenticaMossa;}
	/** @return	il bottone Cambia Pokemon */
	public JButton getBtnCambiaPokemon() {return btnCambiaPokemon;}
	/** @return	il bottone Evoluzione */
	public JButton getBtnEvoluzione() {return btnEvoluzione;}
	/** @return la txt area */
	public JTextArea getTxtArea() {return txtArea;}
	/** @return la txt area di Nome Giocatore */
	public JTextArea getTxtNomeGiocatore() {return txtNomeGiocatore;}
	/** @return la txt area di Record */
	public JTextArea getTxtRecord() {return txtRecord;}
	/** @return il bottone Slot0 */
	public JButton getBtnSlot0() {return btnSlot0;}
	/** @return il bottone Slot1 */
	public JButton getBtnSlot1() {return btnSlot1;}
	/** @return il bottone Slot2 */
	public JButton getBtnSlot2() {return btnSlot2;}
	/** @return il bottone Slot3 */
	public JButton getBtnSlot3() {return btnSlot3;}
	/** @return il bottone Slot4 */
	public JButton getBtnSlot4() {return btnSlot4;}
	/** @return il bottone Slot5 */
	public JButton getBtnSlot5() {return btnSlot5;}
	/** @return il bottone Nuova Partita */
	public JButton getBtnNuovaPartita() {return btnNuovaPartita;}
	/** @return il bottone Start */
	public JButton getBtnStart() {return btnStart;}
	/** @return	il bottone Record */
	public JButton getBtnRecord() {return btnRecord;}
	
	
	@Override
	public void update(Observable o, Object arg) {
        if (o instanceof Model) {
            Model model = (Model) o;
            aggiornaPokemonInUso(model);
    		aggiornaMosse(model);
    		aggiornaDimenticaMossa(model);
    		aggiornaImparaMossa(model);
    		aggiornaEvoluzione(model);
    		aggiornaCambiaPokemon(model);
    		txtArea.setText(model.getTxt());
    		aggiornaEndGame(model);
        }
	}

	/**
	 * aggiorna grafica
	 * @param model il model
	 */
	public void aggiornaPokemonInUso(Model model) {
        //pokemon user
		lblPokemonUser.setIcon(new ImageIcon(getClass().getClassLoader().getResource(model.getPInUsoUser().getNome().getImageUser())));
		lblVitaUser.setText(model.getPInUsoUser().getNome()+" L."+model.getPInUsoUser().getLivello()+" ("+model.getPInUsoUser().getPS()+"/"+model.getPInUsoUser().getPSMax()+")");
		pnlVitaUser.setBackground(model.getPInUsoUser().getTipo1().getColoreTipo());
		
		//pokemon npc
		lblPokemonNPC.setIcon(new ImageIcon(getClass().getClassLoader().getResource(model.getPInUsoNPC().getNome().getImageNPC())));
		lblVitaNPC.setText(model.getPInUsoNPC().getNome()+" L."+model.getPInUsoNPC().getLivello()+" ("+model.getPInUsoNPC().getPS()+"/"+model.getPInUsoNPC().getPSMax()+")");
		pnlVitaNPC.setBackground(model.getPInUsoNPC().getTipo1().getColoreTipo());
	}
	
	/**
	 * aggiorna grafica
	 * @param model il model
	 */
	public void aggiornaMosse(Model model) {
		//mossa1
		if(model.getPInUsoUser().getMosseImparate()[0] != null) {
			btnMossa1.setText(model.getPInUsoUser().getMosseImparate()[0].getNomeMossa()+" ("+model.getPInUsoUser().getMosseImparate()[0].getTipoMossa().toString().toLowerCase()+" "+model.getPInUsoUser().getMosseImparate()[0].getPotenzaMossa()+")");
			btnMossa1.setBackground(model.getPInUsoUser().getMosseImparate()[0].getTipoMossa().getColoreTipo());
			btnMossa1.setEnabled(true);
		}
		else {
			btnMossa1.setText("VUOTA");
			btnMossa1.setBackground(null);
			btnMossa1.setEnabled(false);
		}
		//mossa2
		if(model.getPInUsoUser().getMosseImparate()[1] != null) {
			btnMossa2.setText(model.getPInUsoUser().getMosseImparate()[1].getNomeMossa()+" ("+model.getPInUsoUser().getMosseImparate()[1].getTipoMossa().toString().toLowerCase()+" "+model.getPInUsoUser().getMosseImparate()[1].getPotenzaMossa()+")");
			btnMossa2.setBackground(model.getPInUsoUser().getMosseImparate()[1].getTipoMossa().getColoreTipo());
			btnMossa2.setEnabled(true);
		}
		else { 
			btnMossa2.setText("VUOTA");
			btnMossa2.setBackground(null);
			btnMossa2.setEnabled(false);
		}
		//mossa3
		if(model.getPInUsoUser().getMosseImparate()[2] != null) {
			btnMossa3.setText(model.getPInUsoUser().getMosseImparate()[2].getNomeMossa()+" ("+model.getPInUsoUser().getMosseImparate()[2].getTipoMossa().toString().toLowerCase()+" "+model.getPInUsoUser().getMosseImparate()[2].getPotenzaMossa()+")");
			btnMossa3.setBackground(model.getPInUsoUser().getMosseImparate()[2].getTipoMossa().getColoreTipo());
			btnMossa3.setEnabled(true);
		} else {
			btnMossa3.setText("VUOTA");
			btnMossa3.setBackground(null);
			btnMossa3.setEnabled(false);
		}
		//mossa4
		if(model.getPInUsoUser().getMosseImparate()[3] != null) {
			btnMossa4.setText(model.getPInUsoUser().getMosseImparate()[3].getNomeMossa()+" ("+model.getPInUsoUser().getMosseImparate()[3].getTipoMossa().toString().toLowerCase()+" "+model.getPInUsoUser().getMosseImparate()[3].getPotenzaMossa()+")");
			btnMossa4.setBackground(model.getPInUsoUser().getMosseImparate()[3].getTipoMossa().getColoreTipo());
			btnMossa4.setEnabled(true);
		}
		else {
			btnMossa4.setText("VUOTA");
			btnMossa4.setBackground(null);
			btnMossa4.setEnabled(false);
		}
		
		//dimentica mossa1
		if(model.getPInUsoUser().getMosseImparate()[0] != null) {
			btnDim1.setText(model.getPInUsoUser().getMosseImparate()[0].getNomeMossa()+" ("+model.getPInUsoUser().getMosseImparate()[0].getTipoMossa().toString().toLowerCase()+" "+model.getPInUsoUser().getMosseImparate()[0].getPotenzaMossa()+")");
			btnDim1.setBackground(model.getPInUsoUser().getMosseImparate()[0].getTipoMossa().getColoreTipo());
			btnDim1.setEnabled(true);
		}
		else {
			btnDim1.setText("VUOTA");
			btnDim1.setBackground(null);
			btnDim1.setEnabled(false);
		}
		
		//dimentica mossa2
		if(model.getPInUsoUser().getMosseImparate()[1] != null) {
			btnDim2.setText(model.getPInUsoUser().getMosseImparate()[1].getNomeMossa()+" ("+model.getPInUsoUser().getMosseImparate()[1].getTipoMossa().toString().toLowerCase()+" "+model.getPInUsoUser().getMosseImparate()[1].getPotenzaMossa()+")");
			btnDim2.setBackground(model.getPInUsoUser().getMosseImparate()[1].getTipoMossa().getColoreTipo());
			btnDim2.setEnabled(true);
		}
		else {
			btnDim2.setText("VUOTA");
			btnDim2.setBackground(null);
			btnDim2.setEnabled(false);
		}
		//dimentica mossa3
		if(model.getPInUsoUser().getMosseImparate()[2] != null) {
			btnDim3.setText(model.getPInUsoUser().getMosseImparate()[2].getNomeMossa()+" ("+model.getPInUsoUser().getMosseImparate()[2].getTipoMossa().toString().toLowerCase()+" "+model.getPInUsoUser().getMosseImparate()[2].getPotenzaMossa()+")");
			btnDim3.setBackground(model.getPInUsoUser().getMosseImparate()[2].getTipoMossa().getColoreTipo());
			btnDim3.setEnabled(true);
		}
		else {
			btnDim3.setText("VUOTA");
			btnDim3.setBackground(null);
			btnDim3.setEnabled(false);
		}
		//dimentica mossa4
		if(model.getPInUsoUser().getMosseImparate()[3] != null) {
			btnDim4.setText(model.getPInUsoUser().getMosseImparate()[3].getNomeMossa()+" ("+model.getPInUsoUser().getMosseImparate()[3].getTipoMossa().toString().toLowerCase()+" "+model.getPInUsoUser().getMosseImparate()[3].getPotenzaMossa()+")");
			btnDim4.setBackground(model.getPInUsoUser().getMosseImparate()[3].getTipoMossa().getColoreTipo());
			btnDim4.setEnabled(true);
		}
		else {
			btnDim4.setText("VUOTA");
			btnDim4.setBackground(null);
			btnDim4.setEnabled(false);
		}
	}

	/**
	 * aggiorna grafica
	 * @param model il model
	 */
	public void aggiornaDimenticaMossa(Model model) {
		if(model.getPInUsoUser().slotMossePieni()) {
			btnDimenticaMossa.setEnabled(true);
			btnDimenticaMossa.setBackground(Color.WHITE);
		}
		else {
			btnDimenticaMossa.setEnabled(false);
			btnDimenticaMossa.setBackground(null);
		}
	}
	
	/**
	 * aggiorna grafica
	 * @param model il model
	 */
	public void aggiornaImparaMossa(Model model) {
		if(model.getPInUsoUser().getMossaDaImparare() == null)
		{
			btnImparaMossa.setText("non hai piu mosse da imparare");
			btnImparaMossa.setBackground(null);
			btnImparaMossa.setEnabled(false);
		}
		else
		{
			btnImparaMossa.setEnabled(false);
			btnImparaMossa.setBackground(null);
			btnImparaMossa.setText("impara  "+model.getPInUsoUser().getMossaDaImparare()+" ("+model.getPInUsoUser().getMossaDaImparare().getTipoMossa().toString().toLowerCase()+" "+model.getPInUsoUser().getMossaDaImparare().getPotenza()+")");
		}
		if (model.getPInUsoUser().getPossoImparare() && model.getPInUsoUser().getMossaDaImparare() != null) {
			btnImparaMossa.setBackground(model.getPInUsoUser().getMossaDaImparare().getTipoMossa().getColoreTipo());
			btnImparaMossa.setEnabled(true);
		}
	}
	
	/**
	 * aggiorna grafica
	 * @param model il model
	 */
	public void aggiornaEvoluzione(Model model) {
		btnEvoluzione.setText("Evolvi  in  "+model.getPInUsoUser().getEvoluzione());
		btnEvoluzione.setBackground(null);
		btnEvoluzione.setEnabled(false);
		if (model.getPInUsoUser().getPossoEvolvere() == true) {
			btnEvoluzione.setBackground(model.getPInUsoUser().getEvoluzione().getTipiEnum()[0].getColoreTipo());
			btnEvoluzione.setEnabled(true);
		}
		if (model.getPInUsoUser().getEvoluzione() != null && model.getPInUsoUser().getLivello()%5 == 0)
		{
			btnEvoluzione.setBackground(model.getPInUsoUser().getEvoluzione().getTipiEnum()[0].getColoreTipo());
			btnEvoluzione.setEnabled(true);
			model.getPInUsoUser().setPossoEvolvere(true);
		}
		if(model.getPInUsoUser().getEvoluzione() == null)
		{
			btnEvoluzione.setText("NON  PUO'  EVOLVERSI");
			btnEvoluzione.setBackground(null);
			btnEvoluzione.setEnabled(false);
		}
	}
	
	/**
	 * aggiorna grafica
	 * @param model il model
	 */
	public void aggiornaCambiaPokemon(Model model) {
		//SLOT 0
		if(model.getSquadraUser()[0] == null) { 
			btnSlot0.setText("VUOTO");
			btnSlot0.setBackground(null);
			btnSlot0.setEnabled(false);
		}
		else
		{
			if(model.getSquadraUser()[0].getPS() < 1) {
				btnSlot0.setText(model.getSquadraUser()[0].getNome()+"  KO");
				btnSlot0.setBackground(null);
				btnSlot0.setEnabled(false);
			}
			else {
				btnSlot0.setText(model.getSquadraUser()[0].getNome()+"  L."+model.getSquadraUser()[0].getLivello()+"  ("+model.getSquadraUser()[0].getPS()+"/"+model.getSquadraUser()[0].getPSMax()+")");
				btnSlot0.setBackground(model.getSquadraUser()[0].getTipo1().getColoreTipo());
				btnSlot0.setEnabled(true);
			}
			
			if(0 == model.getIndexPokemonInUsoUser())
			{
				btnSlot0.setEnabled(false);
			}
		}
		//SLOT 1
		if(model.getSquadraUser()[1] == null) { 
			btnSlot1.setText("VUOTO");
			btnSlot1.setBackground(null);
			btnSlot1.setEnabled(false);
		}
		else
		{
			if(model.getSquadraUser()[1].getPS() < 1) {
				btnSlot1.setText(model.getSquadraUser()[1].getNome()+"  KO");
				btnSlot1.setBackground(null);
				btnSlot1.setEnabled(false);
			}
			else {
				btnSlot1.setText(model.getSquadraUser()[1].getNome()+"  L."+model.getSquadraUser()[1].getLivello()+"  ("+model.getSquadraUser()[1].getPS()+"/"+model.getSquadraUser()[1].getPSMax()+")");
				btnSlot1.setBackground(model.getSquadraUser()[1].getTipo1().getColoreTipo());
				btnSlot1.setEnabled(true);
			}
			
			if(1 == model.getIndexPokemonInUsoUser())
			{
				btnSlot1.setEnabled(false);
			}
		}
		//SLOT 2
		if(model.getSquadraUser()[2] == null) { 
			btnSlot2.setText("VUOTO");
			btnSlot2.setBackground(null);
			btnSlot2.setEnabled(false);
		}
		else
		{
			if(model.getSquadraUser()[2].getPS() < 1) {
				btnSlot2.setText(model.getSquadraUser()[2].getNome()+"  KO");
				btnSlot2.setBackground(null);
				btnSlot2.setEnabled(false);
			}
			else {
				btnSlot2.setText(model.getSquadraUser()[2].getNome()+"  L."+model.getSquadraUser()[2].getLivello()+"  ("+model.getSquadraUser()[2].getPS()+"/"+model.getSquadraUser()[2].getPSMax()+")");
				btnSlot2.setBackground(model.getSquadraUser()[2].getTipo1().getColoreTipo());
				btnSlot2.setEnabled(true);
			}
			
			if(2 == model.getIndexPokemonInUsoUser())
			{
				btnSlot2.setEnabled(false);
			}
		}
		//SLOT 3
		if(model.getSquadraUser()[3] == null) { 
			btnSlot3.setText("VUOTO");
			btnSlot3.setBackground(null);
			btnSlot3.setEnabled(false);
		}
		else
		{
			if(model.getSquadraUser()[3].getPS() < 1) {
				btnSlot3.setText(model.getSquadraUser()[3].getNome()+"  KO");
				btnSlot3.setBackground(null);
				btnSlot3.setEnabled(false);
			}
			else {
				btnSlot3.setText(model.getSquadraUser()[3].getNome()+"  L."+model.getSquadraUser()[3].getLivello()+"  ("+model.getSquadraUser()[3].getPS()+"/"+model.getSquadraUser()[3].getPSMax()+")");
				btnSlot3.setBackground(model.getSquadraUser()[3].getTipo1().getColoreTipo());
				btnSlot3.setEnabled(true);
			}
			
			if(3 == model.getIndexPokemonInUsoUser())
			{
				btnSlot3.setEnabled(false);
			}
		}
		//SLOT 4
		if(model.getSquadraUser()[4] == null) { 
			btnSlot4.setText("VUOTO");
			btnSlot4.setBackground(null);
			btnSlot4.setEnabled(false);
		}
		else
		{
			if(model.getSquadraUser()[4].getPS() < 1) {
				btnSlot4.setText(model.getSquadraUser()[4].getNome()+"  KO");
				btnSlot4.setBackground(null);
				btnSlot4.setEnabled(false);
			}
			else {
				btnSlot4.setText(model.getSquadraUser()[4].getNome()+"  L."+model.getSquadraUser()[4].getLivello()+"  ("+model.getSquadraUser()[4].getPS()+"/"+model.getSquadraUser()[4].getPSMax()+")");
				btnSlot4.setBackground(model.getSquadraUser()[4].getTipo1().getColoreTipo());
				btnSlot4.setEnabled(true);
			}
			
			if(4 == model.getIndexPokemonInUsoUser())
			{
				btnSlot4.setEnabled(false);
			}
		}
		//SLOT 5
		if(model.getSquadraUser()[5] == null) { 
			btnSlot5.setText("VUOTO");
			btnSlot5.setBackground(null);
			btnSlot5.setEnabled(false);
		}
		else
		{
			if(model.getSquadraUser()[5].getPS() < 1) {
				btnSlot5.setText(model.getSquadraUser()[5].getNome()+"  KO");
				btnSlot5.setBackground(null);
				btnSlot5.setEnabled(false);
			}
			else {
				btnSlot5.setText(model.getSquadraUser()[5].getNome()+"  L."+model.getSquadraUser()[5].getLivello()+"  ("+model.getSquadraUser()[5].getPS()+"/"+model.getSquadraUser()[5].getPSMax()+")");
				btnSlot5.setBackground(model.getSquadraUser()[5].getTipo1().getColoreTipo());
				btnSlot5.setEnabled(true);
			}
			
			if(5 == model.getIndexPokemonInUsoUser())
			{
				btnSlot5.setEnabled(false);
			}
		}
	}
	/**
	 * aggiorna grafica
	 * @param model il model
	 */
	public void aggiornaEndGame(Model model) {
		if(model.haPerso(model.getSquadraUser())) {
			lblTxtFinale.setText(model.getNomeGiocatore() +" HAI PERSO, CHIUDI IL GIOCO hai sconfitto: "+ model.getNumAvversario());
			btnNuovaPartita.setEnabled(false);
			btnNuovaPartita.setBackground(null);
		}
		if(model.haPerso(model.getSquadraNPC())) {
			lblTxtFinale.setText(model.getNomeGiocatore()+" HAI SCONFITTO L'AVVERSARIO NUMERO: "+ model.getNumAvversario());
			btnNuovaPartita.setEnabled(true);
			btnNuovaPartita.setBackground(Color.ORANGE);
		}
	}

}
