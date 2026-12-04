package defpackage;

import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wc1 extends t61 {
    public final Method b;
    public final int c;
    public final jv d;

    public wc1(Method method, int i, jv jvVar) {
        super((byte) 1);
        this.b = method;
        this.c = i;
        this.d = jvVar;
    }

    @Override // defpackage.t61
    public final void c(zm1 zm1Var, Object obj) {
        int i = this.c;
        Method method = this.b;
        if (obj == null) {
            throw vy0.K(method, i, "Body parameter value must not be null.", new Object[0]);
        }
        try {
            zm1Var.k = (xm1) this.d.g(obj);
        } catch (IOException e) {
            throw vy0.L(method, e, i, "Unable to convert " + obj + " to RequestBody", new Object[0]);
        }
    }
}
