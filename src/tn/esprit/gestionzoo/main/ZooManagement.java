package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.*;
import tn.esprit.gestionzoo.exceptions.InvalidAgeException;
import tn.esprit.gestionzoo.exceptions.ZooFullException;

public class ZooManagement {
    public static void main(String[] args) {

            Aquatic aquatic = new Aquatic();
            Penguin penguin = new Penguin();
            System.out.println("--------------------------------");
            aquatic.eatMeat(Food.MEAT);
            Terrestrial terrestrial = new Terrestrial();
            terrestrial.eatPlantAndMeet(Food.BOTH);
            penguin.eatMeat(Food.MEAT);






    }

}
