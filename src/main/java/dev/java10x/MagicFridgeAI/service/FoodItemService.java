package dev.java10x.MagicFridgeAI.service;

import dev.java10x.MagicFridgeAI.model.FoodItem;
import dev.java10x.MagicFridgeAI.repository.FoodItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FoodItemService {

    private FoodItemRepository repository;

    public FoodItemService(FoodItemRepository repository) {
        this.repository = repository;
    }

    public FoodItem salvar(FoodItem foodItem) {
        return repository.save(foodItem);
    }

    public List<FoodItem> listar() {
        return repository.findAll();
    }

    public FoodItem listarPorId(Long id) {
        Optional<FoodItem> listarId = repository.findById(id);
        return listarId.orElse(null);
    }

    public FoodItem alterar(Long id, FoodItem foodItem) {
        Optional<FoodItem> foodExistente = repository.findById(id);
        if (foodExistente.isPresent()) {
            FoodItem atualizado = new FoodItem();
            atualizado.setId(id);
            FoodItem salvo = repository.save(atualizado);
            return salvo;
        }
        return null;
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

}
