package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zc1 extends t61 {
    public final /* synthetic */ byte b;
    public final Method c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zc1(Method method, int i, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = method;
        this.d = i;
    }

    @Override // defpackage.t61
    public final void c(zm1 zm1Var, Object obj) {
        byte b = this.b;
        int i = this.d;
        Method method = this.c;
        switch (b) {
            case 0:
                gg0 gg0Var = (gg0) obj;
                if (gg0Var == null) {
                    throw vy0.K(method, i, "Headers parameter must not be null.", new Object[0]);
                }
                p1 p1Var = zm1Var.f;
                p1Var.getClass();
                int size = gg0Var.size();
                for (int i2 = 0; i2 < size; i2++) {
                    p1Var.j(gg0Var.b(i2), gg0Var.d(i2));
                }
                return;
            default:
                if (obj == null) {
                    throw vy0.K(method, i, "@Url parameter is null.", new Object[0]);
                }
                zm1Var.c = obj.toString();
                return;
        }
    }
}
