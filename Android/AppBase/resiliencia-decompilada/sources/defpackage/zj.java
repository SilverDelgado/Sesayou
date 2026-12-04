package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zj implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ zj(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                ((am) obj2).cancel();
                return nc2Var;
            case 1:
                ((List) obj2).get(((Number) obj).intValue());
                return null;
            default:
                float[] fArr = ((wy0) obj).a;
                lq0 lq0Var = (lq0) obj2;
                if (lq0Var.B()) {
                    qk.A(lq0Var).J(lq0Var, fArr);
                }
                return nc2Var;
        }
    }
}
