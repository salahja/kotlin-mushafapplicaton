package org.sj.nounConjugation;

import org.sj.verbConjugation.trilateral.unaugmented.UnaugmentedTrilateralRoot;

/**
 * <p>Title: Sarf Program</p>
 *
 * <p>Description: </p>
 *
 * <p>Copyright: Copyright (c) 2006</p>
 *
 * <p>Company: ALEXO</p>
 *
 * @author Haytham Mohtasseb Billah
 * @version 1.0
 */
public abstract class NounFormula {
    protected UnaugmentedTrilateralRoot root;
    protected int suffixNo;
    protected String suffix;

    //to be used in refection getting the formula name
    public NounFormula() {
    }

    public NounFormula(UnaugmentedTrilateralRoot root, String suffixNo) {
        this.root = root;
        int parsedSuffix = 0;
        if (suffixNo != null) {
            try {
                parsedSuffix = Integer.parseInt(suffixNo);
            } catch (NumberFormatException ignored) {
            }
        }
        this.suffixNo = parsedSuffix + 1;
        try {
            suffix = GenericNounSuffixContainer.getInstance().get(this.suffixNo - 1);
        } catch (Exception e) {
            suffix = "";
        }
    }

    public abstract String form();

    public abstract String getFormulaName();

    public String toString() {
        String result = form();
        if (result != null && result != "")
            return getNounSuffixContainer().getPrefix() + result;
        return "";
    }

    //it is needed to add the prefix
    protected INounSuffixContainer getNounSuffixContainer() {
        return GenericNounSuffixContainer.getInstance();
    }
}
