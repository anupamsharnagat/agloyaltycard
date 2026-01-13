package com.example.loyaltyvault.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.loyaltyvault.data.Card
import com.example.loyaltyvault.data.Category
import com.example.loyaltyvault.data.LoyaltyRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoyaltyViewModel @Inject constructor(
    private val repository: LoyaltyRepository
) : ViewModel() {

    val allCategories: Flow<List<Category>> = repository.allCategories
    val favoriteCards: Flow<List<Card>> = repository.favoriteCards
    val allCards: Flow<List<Card>> = repository.allCards

    fun getCardsByCategory(categoryId: String): Flow<List<Card>> {
        return repository.getCardsByCategory(categoryId)
    }

    fun getCardById(cardId: String): Flow<Card> {
        return repository.getCardById(cardId)
    }

    fun addCard(name: String, categoryId: String, imagePath: String, barcode: String?) {
        viewModelScope.launch {
            repository.addCard(
                Card(
                    name = name,
                    categoryId = categoryId,
                    imagePath = imagePath,
                    barCodeValue = barcode
                )
            )
        }
    }

    fun toggleFavorite(card: Card) {
        viewModelScope.launch {
            repository.toggleFavorite(card)
        }
    }
    
    fun deleteCard(card: Card) {
        viewModelScope.launch {
            repository.deleteCard(card)
        }
    }

    fun addCategory(name: String, iconName: String, colorHex: String) {
        viewModelScope.launch {
            repository.addCategory(
                Category(
                    name = name,
                    iconName = iconName,
                    colorHex = colorHex
                )
            )
        }
    }
}
