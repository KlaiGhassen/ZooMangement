package tn.esprit.gestionzoo.entities;

public class Terrestrial extends Animal implements Omnivore<Food>{
   private int nbrLegs;
   public Terrestrial() {
   }

   public Terrestrial(String family, String name, int age, boolean isMammal, int nbrLegs) {
      super(family, name, age, isMammal);
      this.nbrLegs = nbrLegs;
   }

   public int getNbrLegs() {
      return nbrLegs;
   }

   public void setNbrLegs(int nbrLegs) {
      this.nbrLegs = nbrLegs;
   }

   @Override
   public String toString() {
      return "Terrestrial{" +
              "nbrLegs=" + nbrLegs +
              ", family='" + family + '\'' +
              ", name='" + name + '\'' +
              ", age=" + age +
              ", isMammal=" + isMammal +
              '}';
   }

   @Override
   public void eatPlantAndMeet(Food food) {
      System.out.println("This terrestrial animal is eating plant and meat");
   }
}

