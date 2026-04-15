package project.BankCard_ver2.core.mapping;

import org.mapstruct.Mapper;
import project.BankCard_ver2.core.dto.UserDTO;
import project.BankCard_ver2.core.dto.UserRequest;
import project.BankCard_ver2.core.entity.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    //из входных данных в бд
    User dtoToUser(UserRequest userRequest);
    //выходящие данные
    UserDTO userToDTO(User user);
}
