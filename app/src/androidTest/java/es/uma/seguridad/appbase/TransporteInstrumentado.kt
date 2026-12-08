package es.uma.seguridad.appbase

import android.security.NetworkSecurityPolicy
import android.util.Log
import androidx.test.ext.junit.runners.AndroidJUnit4
import java.net.UnknownServiceException
import okhttp3.OkHttpClient
import okhttp3.Request
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TransporteInstrumentado {
    @Test
    fun elClienteRechazaHttpEnClaroAntesDeUsarElBackend() {
        val host = "172.16.165.206"
        assertFalse(NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(host))

        val request = Request.Builder().url("http://$host:8443/api/salud").build()
        val failure = runCatching {
            OkHttpClient().newCall(request).execute().close()
        }.exceptionOrNull()
        assertTrue("Se esperaba UnknownServiceException", failure is UnknownServiceException)
        val message = requireNotNull(failure?.message)
        assertTrue(message, message.contains("not permitted by network security policy"))
        Log.i("SEM_TRANSPORTE", message)
    }
}
