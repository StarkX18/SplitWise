package models;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@Builder
public class BalanceSheet {
    Map<User, Map<User, BigDecimal>> balances;

    public Map<User, Map<User, BigDecimal>> simplifyBalances() {
        Map<User, Map<User, BigDecimal>> simplifiedBalances = new HashMap<>();
        return simplifiedBalances;
    }
}
