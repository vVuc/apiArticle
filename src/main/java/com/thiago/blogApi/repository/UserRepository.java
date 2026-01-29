package com.thiago.blogApi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.thiago.blogApi.entity.UserEntity;

//FIca minha conexções como banco de dados que podem ter sido geradas automaticamente pelo JPAREPOSITORY pois o UserRepsitory herda
//muitos metodos do JPAREPOSITORY mais tambem posso criar os meus proprios definindo uma query ou apenas utilizando o nome do metodo
//o proprios orm ja consegue criar uma query para este serviço


// @Repository diz ao Spring que essa classe:

// ✔ É um componente de acesso a dados
// ✔ Deve ser gerenciada pelo Spring (Bean)
// ✔ Deve ter tratamento automático de exceções
@Repository
public interface UserRepository extends JpaRepository<UserEntity,Long> {

    //Criei uma query no banco que busca usuarios pelo email
    //Optional = O findByEmail pode encontrar um usuario pelo o email ou não
    Optional<UserEntity> findByEmail(String email);

    Boolean existsByEmail(String name);
}

