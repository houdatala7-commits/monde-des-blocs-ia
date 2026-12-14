package datamining;

import dataminingtests.AbstractAssociationRuleMinerTests;
import dataminingtests.AbstractItemsetMinerTests;
import dataminingtests.AprioriTests;
import dataminingtests.BruteForceAssociationRuleMinerTests;

/**
 * Point d'entrée du programme de tests du TP Data Mining.
 * À la fin, le programme affiche "All tests OK"}si tous les
 * tests passent, ou "At least one test KO" sinon.
 * 
 * @author Moali & Talamalek
 */
public class Main {
    /**
     * Lance tous les tests du TP et affiche le résultat global.
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args) {
        boolean ok = true;

        //PARTIE 1 : ITEMSETS FRÉQUENTS
        ok = ok && AbstractItemsetMinerTests.testFrequency();
        ok = ok && AprioriTests.testFrequentSingletons();
        ok = ok && AprioriTests.testCombine();
        ok = ok && AprioriTests.testAllSubsetsFrequent();
        ok = ok && AprioriTests.testExtract();

        // PARTIE 2 : RÈGLES D'ASSOCIATION
        ok = ok && AbstractAssociationRuleMinerTests.testFrequency();
        ok = ok && AbstractAssociationRuleMinerTests.testConfidence();
        ok = ok && BruteForceAssociationRuleMinerTests.testAllCandidatePremises();
        ok = ok && BruteForceAssociationRuleMinerTests.testExtract();
        
        //RÉSULTAT GLOBAL
        System.out.println(ok ? "All tests OK" : "At least one test KO");
    }

}
