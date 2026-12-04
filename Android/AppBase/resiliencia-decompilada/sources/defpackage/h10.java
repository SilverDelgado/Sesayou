package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class h10 extends lr1 {
    public static final /* synthetic */ long j = lf.a.objectFieldOffset(h10.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // defpackage.lr1, defpackage.tn0
    public final void n(Object obj) {
        o(obj);
    }

    @Override // defpackage.lr1, defpackage.tn0
    public final void o(Object obj) {
        while (true) {
            Unsafe unsafe = lf.a;
            long j2 = j;
            int intVolatile = unsafe.getIntVolatile(this, j2);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    wa2.B(p5.E(this.i), tx.m0(obj));
                    return;
                } else {
                    dk.t("Already resumed");
                    return;
                }
            }
            h10 h10Var = this;
            if (unsafe.compareAndSwapInt(h10Var, j2, 0, 2)) {
                return;
            } else {
                this = h10Var;
            }
        }
    }
}
