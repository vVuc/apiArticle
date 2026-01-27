//package com.thiago.blogApi.bootstrap;
//
//import com.thiago.blogApi.entity.CategoryEntity;
//import com.thiago.blogApi.repository.CategoryRepository;
//import jakarta.transaction.Transactional;
//import lombok.RequiredArgsConstructor;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.stereotype.Component;
//
//@Component
//@RequiredArgsConstructor
////Falhou ele da este erro
////Cannot invoke "com.thiago.blogApi.repository.CategoryRepository.existsByName(String)" because "this.categoryRepository" is null
////Como Meu objetivo é fazer algo mais simples para ganhar confiança na pratica de montar apis em java vou simplificar criando um endpoint onde
////vou adicionar manulamente as categorias
//public class DataInitializer implements CommandLineRunner {
//    private CategoryRepository categoryRepository;
//
//    @Override
//    @Transactional
//    public void run(String... args){
//        createdIfNotExists("Front-end");
//        createdIfNotExists("Back-end");
//        createdIfNotExists("DevOps");
//        createdIfNotExists("Cybersecurity");
//    }
//
//    private void createdIfNotExists(String name){
//        if (!categoryRepository.existsByName(name)) {
//            CategoryEntity category = new CategoryEntity();
//            category.setName(name);
//            categoryRepository.save(category);
//        }
//    }
//}
