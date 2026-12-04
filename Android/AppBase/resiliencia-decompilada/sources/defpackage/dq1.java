package defpackage;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dq1 implements aq1, nq1 {
    public final /* synthetic */ bq1 f;
    public su0 g;
    public c81 h;

    public dq1(bq1 bq1Var) {
        this.f = bq1Var;
        Object objE = bq1Var.e("androidx.savedstate.SavedStateRegistry");
        Bundle bundle = objE instanceof Bundle ? (Bundle) objE : null;
        if (bundle != null && this.h == null) {
            c81 c81Var = new c81(new mq1(this, new v8(this, (byte) 28)), (byte) 7);
            this.h = c81Var;
            c81Var.p(bundle);
        }
        bq1Var.a("androidx.savedstate.SavedStateRegistry", new v8(this, (byte) 26));
    }

    @Override // defpackage.aq1
    public final ke a(String str, zc0 zc0Var) {
        return this.f.a(str, zc0Var);
    }

    @Override // defpackage.nq1
    public final c81 b() {
        c81 c81Var = this.h;
        if (c81Var == null) {
            c81 c81Var2 = new c81(new mq1(this, new v8(this, (byte) 28)), (byte) 7);
            this.h = c81Var2;
            c81Var2.p(null);
            c81Var = c81Var2;
        }
        return (c81) c81Var.h;
    }

    @Override // defpackage.aq1
    public final boolean c(Object obj) {
        return this.f.c(obj);
    }

    @Override // defpackage.aq1
    public final Map d() {
        return this.f.d();
    }

    @Override // defpackage.aq1
    public final Object e(String str) {
        return this.f.e(str);
    }

    @Override // defpackage.pu0
    public final su0 g() {
        su0 su0Var = this.g;
        if (su0Var != null) {
            return su0Var;
        }
        su0 su0Var2 = new su0(this, false);
        this.g = su0Var2;
        return su0Var2;
    }
}
