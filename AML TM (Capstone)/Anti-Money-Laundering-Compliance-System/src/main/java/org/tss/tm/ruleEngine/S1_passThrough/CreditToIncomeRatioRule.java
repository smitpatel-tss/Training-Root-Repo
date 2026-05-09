package org.tss.tm.ruleEngine.S1_passThrough;

import org.tss.tm.ruleEngine.AmlRule;

import java.util.Map;

public class CreditToIncomeRatioRule implements AmlRule {

    @Override
    public String getRuleCode() {
        return "S1_R1_CREDIT_VS_INCOME";
    }

    @Override
    public String getBooleanCondition(Map<String, Object> params) {
        Object minIncomePct=params.get("MIN_PCT_OF_INCOME");
        if (minIncomePct==null) {
            throw new IllegalArgumentException("Missing parameter: MIN_PCT_OF_INCOME");
        }
        Object minIncomeConstant=params.get("MIN_INCOME_CONSTANT");
        if (minIncomeConstant==null) {
            throw new IllegalArgumentException("Missing parameter: MIN_INCOME_CONSTANT");
        }

        return "(total_credits >= ((:" + getRuleCode() + "_MIN_PCT_OF_INCOME / 100.0) * GREATEST(COALESCE(customerIncome, 0), :" + getRuleCode() + "_MIN_INCOME_CONSTANT)))";
    }
}