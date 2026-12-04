package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import defpackage.dk;
import defpackage.dk0;
import defpackage.hu0;
import defpackage.ij1;
import defpackage.jj1;
import defpackage.ju0;
import defpackage.ke;
import defpackage.ku0;
import defpackage.t50;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements dk0 {
    @Override // defpackage.dk0
    public final List a() {
        return t50.f;
    }

    @Override // defpackage.dk0
    public final Object b(Context context) {
        context.getClass();
        ke keVarN = ke.n(context);
        keVarN.getClass();
        if (!((HashSet) keVarN.h).contains(ProcessLifecycleInitializer.class)) {
            dk.t("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
            return null;
        }
        if (!ku0.a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new ju0());
        }
        jj1 jj1Var = jj1.n;
        jj1Var.getClass();
        jj1Var.j = new Handler();
        jj1Var.k.d(hu0.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        applicationContext2.getClass();
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new ij1(jj1Var));
        return jj1Var;
    }
}
