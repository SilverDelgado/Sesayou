package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class on0 extends tn0 {
    public final boolean h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public on0(mn0 mn0Var) {
        super(true);
        boolean z = true;
        O(mn0Var);
        Unsafe unsafe = lf.a;
        long j = tn0.f;
        ln lnVar = (ln) unsafe.getObjectVolatile(this, j);
        mn mnVar = lnVar instanceof mn ? (mn) lnVar : null;
        if (mnVar == null) {
            z = false;
            break;
        }
        tn0 tn0VarL = mnVar.l();
        while (!tn0VarL.I()) {
            ln lnVar2 = (ln) lf.a.getObjectVolatile(tn0VarL, j);
            mn mnVar2 = lnVar2 instanceof mn ? (mn) lnVar2 : null;
            if (mnVar2 == null) {
                z = false;
                break;
            }
            tn0VarL = mnVar2.l();
        }
        this.h = z;
    }

    @Override // defpackage.tn0
    public final boolean I() {
        return this.h;
    }

    @Override // defpackage.tn0
    public final boolean J() {
        return true;
    }
}
