package defpackage;

import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z40 extends tm0 {
    public final /* synthetic */ a50 x;

    public z40(a50 a50Var) {
        this.x = a50Var;
    }

    @Override // defpackage.tm0
    public final void J(Throwable th) {
        this.x.a.f(th);
    }

    @Override // defpackage.tm0
    public final void K(a4 a4Var) {
        a50 a50Var = this.x;
        a50Var.c = a4Var;
        a4 a4Var2 = a50Var.c;
        d50 d50Var = a50Var.a;
        a50Var.b = new ke(a4Var2, d50Var.g, d50Var.i, Build.VERSION.SDK_INT >= 34 ? i50.a() : sm.p());
        d50 d50Var2 = a50Var.a;
        ArrayList arrayList = new ArrayList();
        d50Var2.a.writeLock().lock();
        try {
            d50Var2.c = (byte) 1;
            arrayList.addAll(d50Var2.b);
            d50Var2.b.clear();
            d50Var2.a.writeLock().unlock();
            d50Var2.d.post(new b50(arrayList, d50Var2.c, null));
        } catch (Throwable th) {
            d50Var2.a.writeLock().unlock();
            throw th;
        }
    }
}
