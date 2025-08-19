package tec.buildrun.agregadorinvestimentos.processors;

import org.springframework.stereotype.Component;
import tec.buildrun.agregadorinvestimentos.domain.dtos.UserUpdateDtoRequest;
import tec.buildrun.agregadorinvestimentos.entity.User;
import tec.buildrun.agregadorinvestimentos.interfaces.UserUpdater;

import java.util.List;

@Component
public class UserUpdateProcessor {

    private final List<UserUpdater> updaters;

    public UserUpdateProcessor(List<UserUpdater> updaters) {
        this.updaters = updaters;
    }

    public void applyUpdates(User user, UserUpdateDtoRequest dtoRequest) {
        for (UserUpdater updater : updaters) {
            updater.update(user, dtoRequest);
        }
    }

}
