package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s70 implements nv1 {
    public final /* synthetic */ byte a;
    public final Object b;
    public final kd0 c;

    public /* synthetic */ s70(Object obj, kd0 kd0Var, byte b) {
        this.a = b;
        this.b = obj;
        this.c = kd0Var;
    }

    @Override // defpackage.nv1
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return new r70(this);
            default:
                return new oe0(this);
        }
    }
}
