package pokemon;

import java.io.IOException;

/**
 * Il Controller
 * @author Francesco Bocchi
 */
public class Controller {
	//campi
	private Model model;
	private View view;
	
    /**
     * Costruttore
     * @param model	il model
     * @param view	la view
     */
    @SuppressWarnings("deprecation")
	public Controller(Model model, View view) {
        this.model = model;
        this.view = view;
        
        model.addObserver(view);
        
        actionPnlMenuPrincipale();
        actionPnlModificaSquadra();
        actionPnlCampoBattaglia();
        actionPnlCambiaPokemon();
        actionPnlDimenticaMossa();
        actionPnlEndGame();
    }
    
    /**action listener menu princiapale*/
    public void actionPnlMenuPrincipale() {
    	this.view.getBtnStart().addActionListener(e -> {
    		this.model.setNomeGiocatore(this.view.getTxtNomeGiocatore().getText());
    		this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.MODIFICA_SQUADRA.toString());
    	});
    	
    	this.view.getBtnRecord().addActionListener(e -> {
    		String s = null;
    		try {
    			s = this.model.leggiRecord();
    		} catch (IOException e1) {
    			e1.printStackTrace();
    		}
    		String[] s2 =s.split("\n");
    		String sf = "";
    		for(int pos=0; pos<s2.length; pos++)
    		{
    			int p= pos+1;
    			String[] s3 = s2[pos].split(",");
    			sf = sf + p+") "+s3[0]+"  avversari sconfitti:"+s3[1]+"\n\n";
    		}
    		this.view.getTxtRecord().setText(sf);
    		this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.RECORD.toString());
    	});
    }
    /**action listener end game*/
    public void actionPnlEndGame() {
		this.view.getBtnNuovaPartita().addActionListener( e -> {
			this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.GAME.toString());
		});
    }
    /**action listener modifica squadra*/
    public void actionPnlModificaSquadra() {
        this.view.getSelettoreSlot0().addActionListener(e -> {
        	int index = this.view.getSelettoreSlot0().getSelectedIndex();
        	this.model.setSquadraUser(0, new Pokemon(EnumPokemon.values()[index]));
        	this.model.setPInUsoUser(this.model.getSquadraUser()[0]);
        });
        
        this.view.getSelettoreSlot1().addActionListener( e -> {
        	int index = this.view.getSelettoreSlot1().getSelectedIndex();
        	if (index != -1)
        	{
        		index--;
        		this.model.setSquadraUser(1, new Pokemon(EnumPokemon.values()[index]));
        	}
        	else
        	{
        		this.model.setSquadraUser(1, null);
        	}
        });
        
        this.view.getSelettoreSlot2().addActionListener(e -> {
        	int index = this.view.getSelettoreSlot2().getSelectedIndex();
			if(index != -1)
			{
				index--;
				this.model.setSquadraUser(2, new Pokemon(EnumPokemon.values()[index]));
			}
			if(index == -1)
			{
				this.model.setSquadraUser(2, null);
			}
        });
        
        this.view.getSelettoreSlot2().addActionListener( e -> {
        	int index = this.view.getSelettoreSlot2().getSelectedIndex();
        	if (index != -1)
        	{
        		index--;
        		this.model.setSquadraUser(2, new Pokemon(EnumPokemon.values()[index]));
        	}
        	else
        	{
        		this.model.setSquadraUser(2, null);
        	}
        });
        
        this.view.getSelettoreSlot3().addActionListener( e -> {
        	int index = this.view.getSelettoreSlot3().getSelectedIndex();
        	if (index != -1)
        	{
        		index--;
        		this.model.setSquadraUser(3, new Pokemon(EnumPokemon.values()[index]));
        	}
        	else
        	{
        		this.model.setSquadraUser(3, null);
        	}
        });
        
        this.view.getSelettoreSlot4().addActionListener( e -> {
        	int index = this.view.getSelettoreSlot4().getSelectedIndex();
        	if (index != -1)
        	{
        		index--;
        		this.model.setSquadraUser(4, new Pokemon(EnumPokemon.values()[index]));
        	}
        	else
        	{
        		this.model.setSquadraUser(4, null);
        	}
        });
        
        this.view.getSelettoreSlot5().addActionListener( e -> {
        	int index = this.view.getSelettoreSlot5().getSelectedIndex();
        	if (index != -1)
        	{
        		index--;
        		this.model.setSquadraUser(5, new Pokemon(EnumPokemon.values()[index]));
        	}
        	else
        	{
        		this.model.setSquadraUser(5, null);
        	}
        });
        
        this.view.getBtnAnnullaModificaSquadra().addActionListener(e -> this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.MENU.toString()));                      
     
        this.view.getBtnConfermaModificaSquadra().addActionListener(e -> {
        	this.view.update(model, null);
        	this.view.getTxtArea().setText(this.model.getPInUsoUser().getNome()+" vai tocca a te!!");  //va messo qui??????????
        	this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.GAME.toString());
        });
    }
    /**action listener campo battaglia*/
	public void actionPnlCampoBattaglia() {
		this.view.getBtnCambiaPokemon().addActionListener(e -> this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.CAMBIA_POKEMON.toString()));                            
		
		this.view.getBtnMossa1().addActionListener(e -> {
			boolean continua = this.model.scontro(this.model.getPInUsoUser().getMosseImparate()[0]);
			if(continua == false)
			{
				this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.END_GAME.toString());
			}
		});
		
		this.view.getBtnMossa2().addActionListener(e -> {
			boolean continua = this.model.scontro(this.model.getPInUsoUser().getMosseImparate()[1]);
			if(continua == false)
			{
				this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.END_GAME.toString());
			}
		});
		
		this.view.getBtnMossa3().addActionListener(e -> {
			boolean continua = this.model.scontro(this.model.getPInUsoUser().getMosseImparate()[2]);
			if(continua == false)
			{
				this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.END_GAME.toString());
			}
		});
		
		this.view.getBtnMossa4().addActionListener(e -> {
			boolean continua = this.model.scontro(this.model.getPInUsoUser().getMosseImparate()[3]);
			if(continua == false)
			{
				this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.END_GAME.toString());
			}
		});
		
		this.view.getBtnImparaMossa().addActionListener(e -> this.model.imparaMossaUser());
		
		this.view.getBtnDimenticaMossa().addActionListener(e -> this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.DIMENTICA_MOSSA.toString()));
	
		this.view.getBtnEvoluzione().addActionListener(e -> this.model.evoluzione());
	}
	/**action listener cambia pokemon*/
	public void actionPnlCambiaPokemon() {
		this.view.getBtnSlot0().addActionListener(e -> {
			this.model.cambiaPokemonUser(0);
			this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.GAME.toString());
		});
		
		this.view.getBtnSlot1().addActionListener(e -> {
			this.model.cambiaPokemonUser(1);
			this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.GAME.toString());
		});
		
		this.view.getBtnSlot2().addActionListener(e -> {
			this.model.cambiaPokemonUser(2);
			this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.GAME.toString());
		});
		this.view.getBtnSlot3().addActionListener(e -> {
			this.model.cambiaPokemonUser(3);
			this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.GAME.toString());
		});
		this.view.getBtnSlot4().addActionListener(e -> {
			this.model.cambiaPokemonUser(4);
			this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.GAME.toString());
		});
		this.view.getBtnSlot5().addActionListener(e -> {
			this.model.cambiaPokemonUser(5);
			this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.GAME.toString());
		});
	}
	/**action listener dimentica*/
	public void actionPnlDimenticaMossa() {
		this.view.getBtnDim1().addActionListener( e ->{
			this.model.dimenticaMossa(0);
			this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.GAME.toString());
		});
		this.view.getBtnDim2().addActionListener( e ->{
			this.model.dimenticaMossa(1);
			this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.GAME.toString());
		});
		this.view.getBtnDim3().addActionListener( e ->{
			this.model.dimenticaMossa(2);
			this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.GAME.toString());
		});
		this.view.getBtnDim4().addActionListener( e ->{
			this.model.dimenticaMossa(3);
			this.view.getManagerCardLayout().show(this.view.getManager(), EnumSchermate.GAME.toString());
		});
	}
	
}
