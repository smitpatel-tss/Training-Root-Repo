package org.tss.tm.ruleEngine.S2_largeValueTransaction;

import org.springframework.stereotype.Component;
import org.tss.tm.ruleEngine.AmlRule;
import org.tss.tm.ruleEngine.AmlScenarioBlueprint;

import java.util.List;
import java.util.UUID;

@Component
public class LargeValueTransactionBlueprint implements AmlScenarioBlueprint {
    private UUID scenarioId;
    private final boolean isAggregate=false;
    private static final String scenarioCode = "S2_LARGE_VALUE_TXN";
    private final String logicalOperator=" AND ";

    @Override
    public String getScenarioCode() {
        return scenarioCode;
    }

    @Override
    public UUID getScenarioId() {
        return this.scenarioId;
    }

    @Override
    public String getLogicalOperator() {
        return logicalOperator;
    }

    @Override
    public List<AmlRule> getRules() {
        return List.of(
                new ThresholdTransactionRule()
        );
    }

    @Override
    public boolean isAggregateScenario() {
        return isAggregate;
    }

    @Override
    public void setScenarioId(UUID scenarioId) {
        this.scenarioId = scenarioId;
    }

    @Override
    public String getBaseSqlTemplate() {
        return """
            SELECT 
                ft.transaction_id,
                a.customer_id
            FROM financial_transaction ft
            JOIN account a ON ft.account_id = a.account_id
            WHERE ft.txn_timestamp >= :FROM_DATE::date 
              AND ft.txn_timestamp <  :TO_DATE::date + INTERVAL '1 day'
              AND (%s)
        """;
    }
}
