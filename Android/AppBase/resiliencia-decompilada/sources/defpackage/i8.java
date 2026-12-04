package defpackage;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i8 implements rw {
    public final View f;
    public final n62 g;
    public final rw h;
    public final AtomicReference i = new AtomicReference(null);

    public i8(View view, n62 n62Var, rw rwVar) {
        this.f = view;
        this.g = n62Var;
        this.h = rwVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void a(cu0 cu0Var, hv hvVar) {
        f8 f8Var;
        if (hvVar instanceof f8) {
            f8Var = (f8) hvVar;
            int i = f8Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                f8Var.k = i - Integer.MIN_VALUE;
            } else {
                f8Var = new f8(this, hvVar);
            }
        } else {
            f8Var = new f8(this, hvVar);
        }
        Object obj = f8Var.i;
        int i2 = f8Var.k;
        if (i2 == 0) {
            oa1.s(obj);
            h8 h8Var = new h8(cu0Var, this, (byte) 0);
            gv gvVar = null;
            i iVar = new i(this, gvVar, (byte) 2);
            f8Var.k = 1;
            if (p5.r(new k30((Object) h8Var, (Object) this.i, (Object) iVar, gvVar, (byte) 5), f8Var) == sw.f) {
                return;
            }
        } else {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            oa1.s(obj);
        }
        dk.d();
    }

    @Override // defpackage.rw
    public final iw k() {
        return this.h.k();
    }
}
