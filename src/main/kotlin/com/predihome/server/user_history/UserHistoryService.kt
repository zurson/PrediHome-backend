package com.predihome.server.user_history

import com.google.cloud.firestore.Firestore
import com.google.cloud.firestore.Query
import com.google.firebase.auth.FirebaseToken
import com.google.firebase.cloud.FirestoreClient
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Service;

@Service
class UserHistoryService {

    fun getUserQueryHistory(page: Int, pageSize: Int): ResponseEntity<List<UserHistoryResponse>> {
        val db: Firestore = FirestoreClient.getFirestore()
        val authentication = SecurityContextHolder.getContext().authentication

        if (authentication == null || !authentication.isAuthenticated) {
            println("getUserQueryHistory: invalid authentication")
            return ResponseEntity(HttpStatus.UNAUTHORIZED)
        }

        val firebaseToken = authentication.principal as FirebaseToken
        val uid = firebaseToken.uid

        return try {
            val offset = (page-1) * pageSize

            val query = db.collection("prediction_history")
                .whereEqualTo("uid", uid)
                .orderBy("predictionDate", Query.Direction.DESCENDING)
                .offset(offset)
                .limit(pageSize)

            val querySnapshot = query.get().get()

            val userHistoryList = querySnapshot.documents.mapNotNull { document ->
                document.toObject(UserHistoryResponse::class.java)
            }

            ResponseEntity(userHistoryList, HttpStatus.OK)
        } catch (e: Exception) {
            println("getUserQueryHistory: error fetching data - ${e.message}")
            ResponseEntity(HttpStatus.INTERNAL_SERVER_ERROR)
        }
    }
}