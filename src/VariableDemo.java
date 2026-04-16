public class VariableDemo {

    public static void main(String[] args) {

       //DECLARATION DE variable primitive
        int age = 25;
        double salaire = 25000.35;
        char genre= 'F';
        boolean estMineure = false;
        long follower = 10000000;
        byte petiteEntier = 100;
        short entierMoyen = 20000;

        // DECLARATION DE variable non primitive
        String nom="kadi";
        String[] amis = new String[5] ;
        amis[0]="jerry";
        amis[1]= "tom";

        //afficher
        System.out.println("votre nom est :" + nom);
        System.out.println("votre age est :"+ age);
        System.out.println("votre salaire est :"+ salaire);
        System.out.println("votre genre est :"+ genre);
        System.out.println("votre etes Mineure :"+ estMineure);
        System.out.println("votre follower est :"+ follower);
        System.out.println("votre petiteEntir est :"+ petiteEntier);
        System.out.println("votre entierMoyen est :"+ entierMoyen);
        System.out.println("votre amis[1] est :"+ amis[1]);
        System.out.println("votre amis[0] est :"+ amis[0]);
    }
}