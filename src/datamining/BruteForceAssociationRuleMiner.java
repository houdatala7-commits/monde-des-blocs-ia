package datamining;

import java.util.HashSet;
import java.util.Set;

import modelling.BooleanVariable;

/**
 * Implémente un extracteur de règles d'association par force brute.
 * Hérite de AbstractAssociationRuleMiner.
 * 
 * @author Moali & Talamalek
 */
public class BruteForceAssociationRuleMiner extends AbstractAssociationRuleMiner {

    /**
     * Construit un extracteur avec la base donnée.
     * 
     * @param database la base de données
     */
    public BruteForceAssociationRuleMiner(BooleanDatabase database) {
        super(database);
    }

    /**
     * Génère tous les sous-ensembles d'un ensemble d'items,
     * à l'exception de l'ensemble vide et de l'ensemble lui-même.
     * 
     * @param items L'itemset ( ensemble d'items ) source.
     * @return Un ensemble de tous les premisses possibles sans {} et items .
     */
    public static Set<Set<BooleanVariable>> allCandidatePremises(Set<BooleanVariable> itemset) {
        Set<Set<BooleanVariable>> premises = new HashSet<>();
        premises.add(new HashSet<>());

        for (BooleanVariable item : itemset) {
            Set<Set<BooleanVariable>> newPremises = new HashSet<>();
            for (Set<BooleanVariable> premise : premises) {
                Set<BooleanVariable> premisesAll = new HashSet<>(premise);
                premisesAll.add(item);
                newPremises.add(premisesAll);
            }
            premises.addAll(newPremises);
        }
        premises.remove(new HashSet<BooleanVariable>());
        premises.remove(itemset);
        return premises;
    }

    /**
     * Extrait toutes les règles d'association de la base de données
     * qui satisfont les seuils minimaux de fréquence et de confiance.
     * 
     * @param minFrequency  le seuil minimal de fréquence
     * @param minConfidence le seuil minimal de confiance
     * @return l'ensemble des règles d'association satisfaisant les deux seuils
     */
    @Override
    public Set<AssociationRule> extract(float minFrequency, float minConfidence) {

        Set<AssociationRule> rules = new HashSet<>();
        ItemsetMiner itemsetMiner = new Apriori(this.getDatabase());
        Set<Itemset> frequentItemsets = itemsetMiner.extract(minFrequency);

        for (Itemset itemset : frequentItemsets) {
            Set<BooleanVariable> items = itemset.getItems();
            // Un itemset de taille 1 n'a pas de décomposition possible
            if (items.size() < 2) {
                continue;
            }

            Set<Set<BooleanVariable>> candidatePremises = allCandidatePremises(items);

            for (Set<BooleanVariable> premise : candidatePremises) {

                Set<BooleanVariable> conclusion = new HashSet<>(items);
                conclusion.removeAll(premise);

                float confidence = AbstractAssociationRuleMiner.confidence(premise, conclusion, frequentItemsets);

                if (confidence >= minConfidence) {
                    float frequency = AbstractAssociationRuleMiner.frequency(items, frequentItemsets);
                    AssociationRule rule = new AssociationRule(premise, conclusion, frequency, confidence);
                    rules.add(rule);
                }
            }
        }

        return rules;
    }

}
