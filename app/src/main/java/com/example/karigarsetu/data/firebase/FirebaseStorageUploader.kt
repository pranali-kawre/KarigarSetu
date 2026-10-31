////Accept the file and its category. The caller says what the file is (post, avatar or product), and the uploader picks the folder from that.
////Build a unique path. Use the owner's uid plus a unique name (such as a timestamp or random id). This stops two files from overwriting each other, and it matches your storage.rules, which only let users write into their own folder.
////Upload it and report progress as a percentage, so AddPostScreen can show a progress bar.
////Return the download link when the upload finishes.
////Report failure clearly (no network, file too large, no permission) through your Result wrapper rather than crashing.
////Delete a file by its link or path, for when an artisan removes a post or product.
//
//package com.example.karigarsetu.data.firebase
//
//import android.net.Uri
//import com.google.firebase.storage.FirebaseStorage
//import kotlinx.coroutines.tasks.await
//import java.util.UUID
//import javax.inject.Inject
//import javax.inject.Singleton
//
//
//
//@Singleton
//class FirebaseStorageUploader @Inject constructor(
//    private val storage: FirebaseStorage
//) {
//    suspend fun upload(folder: String, uid: String, uri:Uri, ext: String = "jpg"): String
//    { try {
//        val storageRef = storage.reference
//
//        val ref = storageRef.child("$folder/$uid/${UUID.randomUUID()}.$ext")
//        ref.putFile(uri).addOnProgressListener{}.await()
//        return ref.downloadUrl.await().toString()
//    } catch (e : Exception){
//        return "Error occured while uploading"
//    }
//
//
//    }
//}