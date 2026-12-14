package datamining;

import java.util.Set;

import modelling.BooleanVariable;

/**
 * Représente une règle d'association X -> Y avec sa fréquence et sa confiance.
 * 
 * @author Moali & Talamalek
 */
public class AssociationRule {
    private final Set<BooleanVariable> premise;
    private final Set<BooleanVariable> conclusion;
    private final float frequency;
    private final float confidence;

    /**
     * Construit une nouvelle règle d'association.
     *
     * @param premise L'ensemble d'items (variables booléennes) formant la prémisse.
     * @param conclusion L'ensemble d'items (variables booléennes) formant la conclusion.
     * @param frequency La fréquence (support) de la règle (prémisse U conclusion).
     * @param confidence La confidence de la règle.
     */
    public AssociationRule(Set<BooleanVariable> premise, Set<BooleanVariable> conclusion, float frequency, float confidence) {
        this.premise = premise;
        this.conclusion = conclusion;
        this.frequency = frequency;
        this.confidence = confidence;
    }

    /**
     * Obtient la prémisse (partie "si") de la règle.
     *
     * @return Un ensemble d'items (BooleanVariable) représentant la prémisse.
     */
    public Set<BooleanVariable> getPremise() {
        return premise;
    }

    /**
     * Obtient la conclusion (partie "alors") de la règle.
     *
     * @return Un ensemble d'items (BooleanVariable) représentant la conclusion.
     */
    public Set<BooleanVariable> getConclusion() {
        return conclusion;
    }

    /**
     * Obtient la fréquence (support) de la règle.
     *
     * @return La fréquence sous forme de float.
     */
    public float getFrequency() {
        return frequency;
    }

    /**
     * Obtient la confidence de la règle.
     *
     * @return La confidence sous forme de float.
     */
    public float getConfidence() {
        return confidence;
    }

    /**
     * Retourne une représentation textuelle de la règle d'association.
     * 
     * @return une chaîne représentant la règle (prémisse, conclusion, fréquence, confiance)
     * 
     */
    @Override
    public String toString() {
        return "AssociationRule{premise=" + premise + ", conclusion=" + conclusion + ", frequency=" + frequency + ", confidence=" + confidence + "}";
    }
}