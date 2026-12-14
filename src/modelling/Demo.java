package modelling;

import java.util.Map;
import java.util.Set;
import java.util.HashMap;

/**
 * DEMO - Package modelling
 * 
 * Cette classe montre le fonctionnement du package modelling :
 * - Variables (Variable, BooleanVariable)
 * - Contraintes (DifferenceConstraint, Implication, UnaryConstraint)
 * - Instanciations
 * - Cas satisfaits et non satisfaits pour chaque contrainte
 * 
 * @author Moali & Talamalek
 */


public class Demo{

    public static void main(String[] args) { 

        System.out.println("========================");
        System.out.println("DEMO - Package modelling");
        System.out.println("========================");


        // Les variables 
        Variable v1 = new Variable("v1", Set.of(1,2,3));
        Variable v2 = new Variable("v2", Set.of(1,2,3));
        Variable v3 = new Variable("v3", Set.of(1,2,3));
        BooleanVariable b = new BooleanVariable("b");
        
        
        // Affichage des variables et leurs domaines
        System.out.println("\nVariables :");
        System.out.println("v1 : " + v1 + " (domaine : " + v1.getDomain() + ")");
        System.out.println("v2 : " + v2 + " (domaine : " + v2.getDomain() + ")");
        System.out.println("v3 : " + v3 + " (domaine : " + v3.getDomain() + ")");
        System.out.println("b  : " + b + " (domaine : " + b.getDomain() + ")");


        // Test equals et hashcode
        Variable v1b = new Variable("v1", Set.of(10, 20, 30));
        System.out.println("\nTest equals :");
        System.out.println("  v1.equals(v1b) : " + v1.equals(v1b) + " (meme nom 'v1')");
        System.out.println("  v1.equals(v2)  : " + v1.equals(v2) + " (noms differents)");
        System.out.println("  v1.hashCode() == v1b.hashCode() : " + (v1.hashCode() == v1b.hashCode()) + " (meme nom -> meme hashCode)");
        System.out.println("  v1.hashCode() == v2.hashCode()  : " + (v1.hashCode() == v2.hashCode()) + " (noms differents -> hashCode differents)");


        // Instanciations                    
        Map<Variable, Object> inst1 = new HashMap<>();
        inst1.put(v1, 1);
        inst1.put(v2, 2);
        inst1.put(v3, 1);

        Map<Variable, Object> inst2 = new HashMap<>();
        inst2.put(v1, 1);
        inst2.put(v2, 1);
        inst2.put(v3, 2);

        Map<Variable, Object> inst3 = new HashMap<>();
        inst3.put(v1, 3);
        inst3.put(v2, 2);
        inst3.put(v3, 2);


        //contraintes
        Constraint diff = new DifferenceConstraint(v1, v2);
        Constraint impl = new Implication(v1, Set.of(1, 2), v3, Set.of(1));
        Constraint unary = new UnaryConstraint(v2, Set.of(2, 3));


        // DIFFERENCE CONSTRAINT (v1 != v2)
        System.out.println("\nDifferenceConstraint:");
        System.out.println("inst1 (v1=1, v2=2) : " + diff.isSatisfiedBy(inst1)+ " (1 != 2)");
        System.out.println("inst2 (v1=1, v2=1) : " + diff.isSatisfiedBy(inst2)+ " (1 == 1)");
        System.out.println("inst3 (v1=3, v2=2) : " + diff.isSatisfiedBy(inst3)+ " (3 != 2)");
        System.out.println();

        //IMPLICATION 
        //A -> B est vrai si A est faux OU si B est vrai (!A || B)
        System.out.println("\nImplication:");
        System.out.println("inst1 (v1=1, v3=1) : " + impl.isSatisfiedBy(inst1) + " (v1 ∈ {1,2} et v3 ∈ {1})");
        System.out.println("inst2 (v1=1, v3=2) : " + impl.isSatisfiedBy(inst2) + " (v1 ∈ {1,2} mais v3 ∉ {1})");
        System.out.println("inst3 (v1=3, v3=2) : " + impl.isSatisfiedBy(inst3) + " (v1 ∉ {1,2} → vrai par défaut)");
        System.out.println();


        //UNARY CONSTRAINT (v2 ∈ {2,3})
        System.out.println("\nUnaryConstraint:");
        System.out.println("inst1 (v2=2) : " + unary.isSatisfiedBy(inst1) + " (2 ∈ {2,3})");
        System.out.println("inst2 (v2=1) : " + unary.isSatisfiedBy(inst2) + " (1 ∉ {2,3})");
        System.out.println("inst3 (v2=2) : " + unary.isSatisfiedBy(inst3) + " (2 ∈ {2,3})");

        
        //Demonstration de BooleanVariable
        
        System.out.println("\nBooleanVariable: ");

        Map<Variable, Object> instBool = new HashMap<>();
        instBool.put(b, true);
        instBool.put(v1, 1);

        // Contrainte : (b ∈ {true}) → (v1 ∈ {1})
        Constraint implBool = new Implication(b, Set.of(true), v1, Set.of(1));

        System.out.println("Implication ((b ∈ {true}) → (v1 ∈ {1})) :");
        System.out.println("  b=true, v1=1 : " + implBool.isSatisfiedBy(instBool));

        // Test avec b=false
        Map<Variable, Object> instBool2 = new HashMap<>();
        instBool2.put(b, false);
        instBool2.put(v1, 1);
        System.out.println("  b=false, v1=1 : " + implBool.isSatisfiedBy(instBool2));

        // Test avec b=true, v1=2 (cas faux)
        Map<Variable, Object> instBool3 = new HashMap<>();
        instBool3.put(b, true);
        instBool3.put(v1, 2);
        System.out.println("  b=true, v1=2 : " + implBool.isSatisfiedBy(instBool3));
     }

}
































