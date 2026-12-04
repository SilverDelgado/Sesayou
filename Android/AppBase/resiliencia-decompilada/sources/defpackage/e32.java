package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e32 implements nv1 {
    public final /* synthetic */ byte a;
    public final nv1 b;
    public final kd0 c;

    public /* synthetic */ e32(nv1 nv1Var, kd0 kd0Var, byte b) {
        this.a = b;
        this.b = nv1Var;
        this.c = kd0Var;
    }

    @Override // defpackage.nv1
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new r70(this);
            default:
                return new i92(this);
        }
    }
}
