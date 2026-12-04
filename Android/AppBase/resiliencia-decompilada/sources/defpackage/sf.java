package defpackage;

import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.security.identity.IdentityCredential;
import java.lang.ref.WeakReference;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sf extends BiometricPrompt$AuthenticationCallback {
    public final /* synthetic */ vf a;

    public sf(vf vfVar) {
        this.a = vfVar;
    }

    public void onAuthenticationError(int i, CharSequence charSequence) {
        WeakReference weakReference = ((ei) this.a).a;
        if (weakReference.get() == null || ((gi) weakReference.get()).m || !((gi) weakReference.get()).l) {
            return;
        }
        gi giVar = (gi) weakReference.get();
        qh qhVar = new qh(i, charSequence);
        g21 g21Var = giVar.q;
        if (g21Var == null) {
            g21Var = new g21();
            giVar.q = g21Var;
        }
        gi.h(g21Var, qhVar);
    }

    public void onAuthenticationFailed() {
        WeakReference weakReference = ((ei) this.a).a;
        if (weakReference.get() == null || !((gi) weakReference.get()).l) {
            return;
        }
        gi giVar = (gi) weakReference.get();
        g21 g21Var = giVar.s;
        if (g21Var == null) {
            g21Var = new g21();
            giVar.s = g21Var;
        }
        gi.h(g21Var, Boolean.TRUE);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006a  */
    public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult authenticationResult) {
        int iA;
        BiometricPrompt.CryptoObject cryptoObject;
        IdentityCredential identityCredentialB;
        a4 a4Var;
        a4 a4Var2 = null;
        if (authenticationResult != null && (cryptoObject = authenticationResult.getCryptoObject()) != null) {
            Cipher cipherD = ax.d(cryptoObject);
            if (cipherD != null) {
                a4Var2 = new a4(cipherD);
            } else {
                Signature signatureF = ax.f(cryptoObject);
                if (signatureF != null) {
                    a4Var = new a4();
                    a4Var.f = signatureF;
                    a4Var.g = null;
                    a4Var.h = null;
                    a4Var.i = null;
                } else {
                    Mac macE = ax.e(cryptoObject);
                    if (macE != null) {
                        a4Var = new a4();
                        a4Var.f = null;
                        a4Var.g = null;
                        a4Var.h = macE;
                        a4Var.i = null;
                    } else if (Build.VERSION.SDK_INT >= 30 && (identityCredentialB = bx.b(cryptoObject)) != null) {
                        a4 a4Var3 = new a4();
                        a4Var3.f = null;
                        a4Var3.g = null;
                        a4Var3.h = null;
                        a4Var3.i = identityCredentialB;
                        a4Var2 = a4Var3;
                    }
                }
                a4Var2 = a4Var;
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            if (authenticationResult != null) {
                iA = uf.a(authenticationResult);
            } else {
                iA = -1;
            }
        } else if (i == 29) {
            iA = -1;
        } else {
            iA = 2;
        }
        bi biVar = new bi(a4Var2, iA);
        WeakReference weakReference = ((ei) this.a).a;
        if (weakReference.get() == null || !((gi) weakReference.get()).l) {
            return;
        }
        if (iA == -1) {
            int iE = ((gi) weakReference.get()).e();
            biVar = new bi(a4Var2, ((iE & 32767) == 0 || wa2.u(iE)) ? -1 : 2);
        }
        gi giVar = (gi) weakReference.get();
        g21 g21Var = giVar.p;
        if (g21Var == null) {
            g21Var = new g21();
            giVar.p = g21Var;
        }
        gi.h(g21Var, biVar);
    }

    public void onAuthenticationHelp(int i, CharSequence charSequence) {
    }
}
