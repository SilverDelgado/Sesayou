package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mq1 {
    public final nq1 a;
    public final v8 b;
    public final v22 c = new v22((byte) 0);
    public final x21 d;
    public boolean e;
    public Bundle f;
    public boolean g;
    public boolean h;

    public mq1(nq1 nq1Var, v8 v8Var) {
        this.a = nq1Var;
        this.b = v8Var;
        long[] jArr = ir1.a;
        this.d = new x21();
        this.h = true;
    }

    public final void a() {
        nq1 nq1Var = this.a;
        if (nq1Var.g().h != iu0.g) {
            dk.t("Restarter must be created only during owner's initialization stage");
        } else {
            if (this.e) {
                dk.t("SavedStateRegistry was already attached.");
                return;
            }
            this.b.a();
            nq1Var.g().a(new c41(this, (byte) 1));
            this.e = true;
        }
    }
}
