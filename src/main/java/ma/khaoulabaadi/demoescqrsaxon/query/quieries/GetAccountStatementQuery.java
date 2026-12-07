package ma.khaoulabaadi.demoescqrsaxon.query.quieries;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter @AllArgsConstructor
public class GetAccountStatementQuery {
    private String accountId;

}
