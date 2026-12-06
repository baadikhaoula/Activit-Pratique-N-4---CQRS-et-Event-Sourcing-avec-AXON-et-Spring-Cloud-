package ma.khaoulabaadi.demoescqrsaxon.commands.dtos;

import stage.ifm.escqrsaxon.enums.AccountStatus;

public record UpdateStatusRequestDTO(String accountId, AccountStatus status) {
}
