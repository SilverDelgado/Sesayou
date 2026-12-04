package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import defpackage.d50;
import defpackage.dk0;
import defpackage.e50;
import defpackage.g50;
import defpackage.ka0;
import defpackage.ke;
import defpackage.pu0;
import defpackage.su0;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements dk0 {
    @Override // defpackage.dk0
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // defpackage.dk0
    public final Object b(Context context) {
        Object objE;
        ka0 ka0Var = new ka0(new g50(context, (byte) 0));
        ka0Var.b = true;
        if (d50.k == null) {
            synchronized (d50.j) {
                try {
                    if (d50.k == null) {
                        d50.k = new d50(ka0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ke keVarN = ke.n(context);
        keVarN.getClass();
        synchronized (ke.k) {
            try {
                objE = ((HashMap) keVarN.g).get(ProcessLifecycleInitializer.class);
                if (objE == null) {
                    objE = keVarN.e(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        su0 su0VarG = ((pu0) objE).g();
        su0VarG.a(new e50(this, su0VarG));
        return Boolean.TRUE;
    }
}
