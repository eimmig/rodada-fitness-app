package br.edu.utfpr.rodada

import android.app.Application
import android.content.Context
import br.edu.utfpr.rodada.data.AuthRepository
import br.edu.utfpr.rodada.data.ChallengeRepository
import br.edu.utfpr.rodada.data.FirebaseAuthRepository
import br.edu.utfpr.rodada.data.FirestoreChallengeRepository
import br.edu.utfpr.rodada.data.PhotoStore
import br.edu.utfpr.rodada.data.Preferences

/** App dependencies, created once in RodadaApplication. */
class AppContainer(context: Context) {
    val auth: AuthRepository = FirebaseAuthRepository(context)
    val repository: ChallengeRepository = FirestoreChallengeRepository()
    val preferences = Preferences(context)
    val photos = PhotoStore(context)
}

class RodadaApplication : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}

val Context.container: AppContainer get() = (applicationContext as RodadaApplication).container
