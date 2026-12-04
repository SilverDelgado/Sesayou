package defpackage;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.biometrics.BiometricPrompt$AuthenticationCallback;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import es.uma.seguridad.appbase.MainActivity;
import es.uma.seguridad.appbase.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class yh extends ob0 {
    public final Handler Z = new Handler(Looper.getMainLooper());
    public gi a0;

    @Override // defpackage.ob0
    public final void C() {
        this.J = true;
        if (Build.VERSION.SDK_INT == 29 && wa2.u(this.a0.e())) {
            gi giVar = this.a0;
            giVar.o = true;
            this.Z.postDelayed(new xh(giVar, (byte) 2), 250L);
        }
    }

    @Override // defpackage.ob0
    public final void D() {
        this.J = true;
        if (Build.VERSION.SDK_INT >= 29 || this.a0.m) {
            return;
        }
        MainActivity mainActivityH = h();
        if (mainActivityH == null || !mainActivityH.isChangingConfigurations()) {
            H(0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(int i) {
        if (i == 3 || !this.a0.o) {
            if (L()) {
                this.a0.j = i;
                if (i == 1) {
                    O(10, vy0.u(j(), 10));
                }
            }
            gi giVar = this.a0;
            p1 p1Var = giVar.g;
            if (p1Var == null) {
                p1Var = new p1((byte) 4, false);
                giVar.g = p1Var;
            }
            CancellationSignal cancellationSignal = (CancellationSignal) p1Var.g;
            if (cancellationSignal != null) {
                try {
                    cm.a(cancellationSignal);
                } catch (NullPointerException e) {
                    Log.e("CancelSignalProvider", "Got NPE while canceling biometric authentication.", e);
                }
                p1Var.g = null;
            }
        }
    }

    public final void I() {
        this.a0.k = false;
        J();
        if (!this.a0.m && p()) {
            pg pgVar = new pg(l());
            pgVar.h(this);
            pgVar.e(true, true);
        }
        Context contextJ = j();
        if (contextJ != null) {
            String str = Build.MODEL;
            if (Build.VERSION.SDK_INT == 29 && str != null) {
                for (String str2 : contextJ.getResources().getStringArray(R.array.delay_showing_prompt_models)) {
                    if (str.equals(str2)) {
                        gi giVar = this.a0;
                        giVar.n = true;
                        this.Z.postDelayed(new xh(giVar, (byte) 1), 600L);
                        return;
                    }
                }
            }
        }
    }

    public final void J() {
        this.a0.k = false;
        if (p()) {
            dc0 dc0VarL = l();
            w70 w70Var = (w70) dc0VarL.C("androidx.biometric.FingerprintDialogFragment");
            if (w70Var != null) {
                if (w70Var.p()) {
                    w70Var.H(false);
                    return;
                }
                pg pgVar = new pg(dc0VarL);
                pgVar.h(w70Var);
                pgVar.e(true, true);
            }
        }
    }

    public final boolean K() {
        return Build.VERSION.SDK_INT <= 28 && wa2.u(this.a0.e());
    }

    public final boolean L() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            MainActivity mainActivityH = h();
            if (mainActivityH != null && this.a0.e != null) {
                String str = Build.MANUFACTURER;
                String str2 = Build.MODEL;
                if (i == 28) {
                    if (str != null) {
                        for (String str3 : mainActivityH.getResources().getStringArray(R.array.crypto_fingerprint_fallback_vendors)) {
                            if (!str.equalsIgnoreCase(str3)) {
                            }
                        }
                    }
                    String str4 = Build.MODEL;
                    if (str4 != null) {
                        for (String str5 : mainActivityH.getResources().getStringArray(R.array.crypto_fingerprint_fallback_prefixes)) {
                            if (!str4.startsWith(str5)) {
                            }
                        }
                    }
                }
            }
            if (Build.VERSION.SDK_INT != 28) {
                return false;
            }
            Context contextJ = j();
            return contextJ == null || contextJ.getPackageManager() == null || !xb1.a(contextJ.getPackageManager());
        }
        return true;
    }

    public final void M() {
        MainActivity mainActivityH = h();
        if (mainActivityH == null) {
            Log.e("BiometricFragment", "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager keyguardManagerA = zp0.a(mainActivityH);
        if (keyguardManagerA == null) {
            N(12, m(R.string.generic_error_no_keyguard));
            return;
        }
        gi giVar = this.a0;
        ci ciVar = giVar.d;
        String str = ciVar != null ? ciVar.a : null;
        String str2 = ciVar != null ? ciVar.b : null;
        giVar.getClass();
        Intent intentA = th.a(keyguardManagerA, str, str2 != null ? str2 : null);
        if (intentA == null) {
            N(14, m(R.string.generic_error_no_device_credential));
            return;
        }
        this.a0.m = true;
        if (L()) {
            J();
        }
        intentA.setFlags(134742016);
        if (this.z == null) {
            dk.g(this, " not attached to Activity", "Fragment ");
            return;
        }
        dc0 dc0VarL = l();
        if (dc0VarL.C == null) {
            dc0VarL.w.getClass();
            dk.t("Starting activity with a requestCode requires a FragmentActivity host");
            return;
        }
        String str3 = this.j;
        zb0 zb0Var = new zb0();
        zb0Var.f = str3;
        zb0Var.g = 1;
        dc0VarL.F.addLast(zb0Var);
        ke keVar = dc0VarL.C;
        kq kqVar = (kq) keVar.g;
        LinkedHashMap linkedHashMap = kqVar.b;
        ArrayList arrayList = kqVar.d;
        String str4 = (String) keVar.h;
        Object obj = linkedHashMap.get(str4);
        to1 to1Var = (to1) keVar.i;
        if (obj == null) {
            dk.s("Attempting to launch an unregistered ActivityResultLauncher with contract ", to1Var, " and input ", intentA, ". You must ensure the ActivityResultLauncher is registered before calling launch().");
            return;
        }
        int iIntValue = ((Number) obj).intValue();
        arrayList.add(str4);
        try {
            kqVar.b(iIntValue, to1Var, intentA);
        } catch (Exception e) {
            arrayList.remove(str4);
            throw e;
        }
    }

    public final void N(int i, CharSequence charSequence) {
        O(i, charSequence);
        I();
    }

    public final void O(int i, CharSequence charSequence) {
        gi giVar = this.a0;
        if (giVar.m) {
            Log.v("BiometricFragment", "Error not sent to client. User is confirming their device credential.");
            return;
        }
        if (!giVar.l) {
            Log.w("BiometricFragment", "Error not sent to client. Client is not awaiting a result.");
            return;
        }
        giVar.l = false;
        Executor q7Var = giVar.b;
        if (q7Var == null) {
            q7Var = new q7((byte) 2);
        }
        q7Var.execute(new i2(this, i, charSequence));
    }

    public final void P(bi biVar) {
        gi giVar = this.a0;
        if (giVar.l) {
            giVar.l = false;
            Executor q7Var = giVar.b;
            if (q7Var == null) {
                q7Var = new q7((byte) 2);
            }
            q7Var.execute(new i2(this, biVar, (byte) 5));
        } else {
            Log.w("BiometricFragment", "Success not sent to client. Client is not awaiting a result.");
        }
        I();
    }

    public final void Q(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = m(R.string.default_error_msg);
        }
        this.a0.f(2);
        gi giVar = this.a0;
        g21 g21Var = giVar.y;
        if (g21Var == null) {
            g21Var = new g21();
            giVar.y = g21Var;
        }
        gi.h(g21Var, charSequence);
    }

    public final void R() {
        if (this.a0.k) {
            return;
        }
        if (j() == null) {
            Log.w("BiometricFragment", "Not showing biometric prompt. Context is null.");
            return;
        }
        gi giVar = this.a0;
        giVar.k = true;
        giVar.l = true;
        if (L()) {
            N(12, vy0.u(F().getApplicationContext(), 12));
            return;
        }
        BiometricPrompt.Builder builderD = uh.d(F().getApplicationContext());
        gi giVar2 = this.a0;
        ci ciVar = giVar2.d;
        String str = null;
        String str2 = ciVar != null ? ciVar.a : null;
        String str3 = ciVar != null ? ciVar.b : null;
        giVar2.getClass();
        if (str2 != null) {
            uh.g(builderD, str2);
        }
        if (str3 != null) {
            uh.f(builderD, str3);
        }
        gi giVar3 = this.a0;
        String str4 = giVar3.i;
        if (str4 != null) {
            str = str4;
        } else if (giVar3.d != null) {
            str = "Cancelar";
        }
        if (!TextUtils.isEmpty(str)) {
            Executor q7Var = this.a0.b;
            if (q7Var == null) {
                q7Var = new q7((byte) 2);
            }
            gi giVar4 = this.a0;
            fi fiVar = giVar4.h;
            if (fiVar == null) {
                fiVar = new fi(giVar4);
                giVar4.h = fiVar;
            }
            uh.e(builderD, str, q7Var, fiVar);
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            ci ciVar2 = this.a0.d;
            vh.a(builderD, true);
        }
        int iE = this.a0.e();
        if (i >= 30) {
            wh.a(builderD, iE);
        } else if (i >= 29) {
            vh.b(builderD, wa2.u(iE));
        }
        BiometricPrompt biometricPromptC = uh.c(builderD);
        Context contextJ = j();
        BiometricPrompt.CryptoObject cryptoObjectW = qk.W(this.a0.e);
        gi giVar5 = this.a0;
        p1 p1Var = giVar5.g;
        if (p1Var == null) {
            p1Var = new p1((byte) 4, false);
            giVar5.g = p1Var;
        }
        CancellationSignal cancellationSignalB = (CancellationSignal) p1Var.g;
        if (cancellationSignalB == null) {
            cancellationSignalB = cm.b();
            p1Var.g = cancellationSignalB;
        }
        q7 q7Var2 = new q7((byte) 1);
        gi giVar6 = this.a0;
        sk0 sk0Var = giVar6.f;
        if (sk0Var == null) {
            sk0Var = new sk0(new ei(giVar6));
            giVar6.f = sk0Var;
        }
        BiometricPrompt$AuthenticationCallback biometricPrompt$AuthenticationCallbackA = (BiometricPrompt$AuthenticationCallback) sk0Var.g;
        if (biometricPrompt$AuthenticationCallbackA == null) {
            biometricPrompt$AuthenticationCallbackA = tf.a((ei) sk0Var.h);
            sk0Var.g = biometricPrompt$AuthenticationCallbackA;
        }
        try {
            if (cryptoObjectW == null) {
                uh.b(biometricPromptC, cancellationSignalB, q7Var2, biometricPrompt$AuthenticationCallbackA);
            } else {
                uh.a(biometricPromptC, cryptoObjectW, cancellationSignalB, q7Var2, biometricPrompt$AuthenticationCallbackA);
            }
        } catch (NullPointerException e) {
            Log.e("BiometricFragment", "Got NPE while authenticating with biometric prompt.", e);
            N(1, contextJ != null ? contextJ.getString(R.string.default_error_msg) : "");
        }
    }

    @Override // defpackage.ob0
    public final void t(int i, int i2, Intent intent) {
        super.t(i, i2, intent);
        if (i == 1) {
            this.a0.m = false;
            if (i2 == -1) {
                P(new bi(null, 1));
            } else {
                N(10, m(R.string.generic_error_user_canceled));
            }
        }
    }

    @Override // defpackage.ob0
    public final void v(Bundle bundle) {
        Bundle bundle2;
        byte b = 1;
        this.J = true;
        Bundle bundle3 = this.g;
        byte b2 = 0;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.A.W(bundle2);
            dc0 dc0Var = this.A;
            dc0Var.H = false;
            dc0Var.I = false;
            dc0Var.O.g = false;
            dc0Var.u(1);
        }
        dc0 dc0Var2 = this.A;
        if (dc0Var2.v < 1) {
            dc0Var2.H = false;
            dc0Var2.I = false;
            dc0Var2.O.g = false;
            dc0Var2.u(1);
        }
        if (h() == null) {
            return;
        }
        MainActivity mainActivityH = h();
        mainActivityH.getClass();
        kf2 kf2VarF = mainActivityH.f();
        if2 if2VarJ = t61.j(mainActivityH);
        yw ywVarI = t61.i(mainActivityH);
        if2VarJ.getClass();
        ywVarI.getClass();
        a4 a4Var = new a4(kf2VarF, if2VarJ, ywVarI);
        tn tnVarA = bm1.a(gi.class);
        String strB = tnVarA.b();
        if (strB == null) {
            dk.i("Local and anonymous classes can not be ViewModels");
            return;
        }
        gi giVar = (gi) a4Var.w(tnVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        this.a0 = giVar;
        g21 g21Var = giVar.p;
        if (g21Var == null) {
            g21Var = new g21();
            giVar.p = g21Var;
        }
        g21Var.d(this, new rh(this, b2));
        gi giVar2 = this.a0;
        g21 g21Var2 = giVar2.q;
        if (g21Var2 == null) {
            g21Var2 = new g21();
            giVar2.q = g21Var2;
        }
        g21Var2.d(this, new rh(this, b));
        gi giVar3 = this.a0;
        g21 g21Var3 = giVar3.r;
        if (g21Var3 == null) {
            g21Var3 = new g21();
            giVar3.r = g21Var3;
        }
        g21Var3.d(this, new rh(this, (byte) 2));
        gi giVar4 = this.a0;
        g21 g21Var4 = giVar4.s;
        if (g21Var4 == null) {
            g21Var4 = new g21();
            giVar4.s = g21Var4;
        }
        g21Var4.d(this, new rh(this, (byte) 3));
        gi giVar5 = this.a0;
        g21 g21Var5 = giVar5.t;
        if (g21Var5 == null) {
            g21Var5 = new g21();
            giVar5.t = g21Var5;
        }
        g21Var5.d(this, new rh(this, (byte) 4));
        gi giVar6 = this.a0;
        g21 g21Var6 = giVar6.v;
        if (g21Var6 == null) {
            g21Var6 = new g21();
            giVar6.v = g21Var6;
        }
        g21Var6.d(this, new rh(this, (byte) 5));
    }
}
