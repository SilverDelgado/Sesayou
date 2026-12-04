package defpackage;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qt0 extends pz1 {
    public final gv i;

    public qt0(iw iwVar, od0 od0Var) {
        super(iwVar, false);
        this.i = p5.t(this, this, od0Var);
    }

    @Override // defpackage.tn0
    public final void Y() throws IllegalAccessException, InvocationTargetException {
        try {
            wa2.B(p5.E(this.i), nc2.a);
        } catch (Throwable th) {
            h(new rn1(th));
            throw th;
        }
    }
}
