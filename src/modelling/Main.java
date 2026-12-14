package modelling;

import modellingtests.VariableTests;
import modellingtests.BooleanVariableTests;
import modellingtests.DifferenceConstraintTests;
import modellingtests.ImplicationTests;    
import modellingtests.UnaryConstraintTests; 


/**
 * Classe exécutable pour lancer les tests unitaires du package modelling.
 * 
 * Chaque test est appelé via les méthodes statiques des classes de test
 * fournies dans la bibliothèque modellingtests.
 * 
 * @author Moali & Talamalek
 */
public class Main {

    public static void main(String[] args) { 
        //true si tous les tests passent 
        boolean ok = true;
        
        //Tests de Variable
        ok = ok && VariableTests.testGetName();
        ok = ok && VariableTests.testGetDomain();
        ok = ok && VariableTests.testEquals();
        ok = ok && VariableTests.testHashCode();

        //Tests de BooleanVariable 
        ok = ok && BooleanVariableTests.testConstructor();
        ok = ok && BooleanVariableTests.testEquals();
        ok = ok && BooleanVariableTests.testHashCode();

        //Tests de DifferenceConstraint
        ok = ok && DifferenceConstraintTests.testGetScope();
        ok = ok && DifferenceConstraintTests.testIsSatisfiedBy();

        //Tests de Implication
        ok = ok && ImplicationTests.testGetScope();
        ok = ok && ImplicationTests.testIsSatisfiedBy();

        //Tests de UnaryConstraint
        ok = ok && UnaryConstraintTests.testGetScope();
        ok = ok && UnaryConstraintTests.testIsSatisfiedBy();

        // Affichage du résultat global
        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }
}




