package tec.buildrun.agregadorinvestimentos.interfaces;

import tec.buildrun.agregadorinvestimentos.domain.dtos.UserUpdateDtoRequest;
import tec.buildrun.agregadorinvestimentos.entity.User;

public interface UserUpdater {

    void update(User user, UserUpdateDtoRequest dtoRequest);
}
