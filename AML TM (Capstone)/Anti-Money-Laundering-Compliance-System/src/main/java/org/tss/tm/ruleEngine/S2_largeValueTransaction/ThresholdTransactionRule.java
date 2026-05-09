package org.tss.tm.ruleEngine.S2_largeValueTransaction;

import org.tss.tm.ruleEngine.AmlRule;

import java.util.Map;

public class ThresholdTransactionRule implements AmlRule {

    @Override
    public String getRuleCode() {
        return "S2_R1_THRESHOLD_TXN";
    }

    @Override
    public String getBooleanCondition(Map<String, Object> params) {

        Object threshold = params.get("AMOUNT_THRESHOLD");

        if (threshold == null) {
            throw new IllegalArgumentException("Missing parameter: AMOUNT_THRESHOLD");
        }

        return "ft.amount >= :%s_AMOUNT_THRESHOLD";
    }
}
