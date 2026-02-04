package az.huseyn.userservicedemo.repository;

import az.huseyn.userservicedemo.model.UserModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends MongoRepository<UserModel, String> {


}
