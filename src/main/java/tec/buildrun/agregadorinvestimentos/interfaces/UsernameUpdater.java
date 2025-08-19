package tec.buildrun.agregadorinvestimentos.interfaces;


import org.springframework.stereotype.Component;
import tec.buildrun.agregadorinvestimentos.domain.dtos.UserUpdateDtoRequest;
import tec.buildrun.agregadorinvestimentos.entity.User;

import java.util.Objects;

@Component
public class UsernameUpdater implements UserUpdater {

    @Override
    public void update(User user, UserUpdateDtoRequest dtoRequest) {
        if (Objects.nonNull(dtoRequest.username())) {
            user.setUsername(dtoRequest.username());
        }
    }
}
