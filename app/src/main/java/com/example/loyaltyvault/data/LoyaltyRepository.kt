package com.example.loyaltyvault.data

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LoyaltyRepository @Inject constructor(private val loyaltyDao: LoyaltyDao) {

    val allCategories: Flow<List<Category>> = loyaltyDao.getAllCategories()
    val favoriteCards: Flow<List<Card>> = loyaltyDao.getFavoriteCards()
    val allCards: Flow<List<Card>> = loyaltyDao.getAllCards()

    fun getCardsByCategory(categoryId: String): Flow<List<Card>> = loyaltyDao.getCardsByCategory(categoryId)
    
    fun getCardById(cardId: String): Flow<Card> = loyaltyDao.getCardById(cardId)

    suspend fun addCategory(category: Category) {
        loyaltyDao.insertCategory(category)
    }

    suspend fun deleteCategory(category: Category) {
        loyaltyDao.deleteCategory(category)
    }

    suspend fun addCard(card: Card) {
        loyaltyDao.insertCard(card)
    }

    suspend fun deleteCard(card: Card) {
        loyaltyDao.deleteCard(card)
    }
    
    suspend fun toggleFavorite(card: Card) {
        loyaltyDao.updateCard(card.copy(isFavorite = !card.isFavorite))
    }
}
