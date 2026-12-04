package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class te1 implements jm1 {
    public final Set f;
    public final f31 g = new f31(new le0[16]);

    public te1(Set set) {
        this.f = set;
    }

    @Override // defpackage.jm1
    public final void a() {
        f31 f31Var = this.g;
        Object[] objArr = f31Var.f;
        int i = f31Var.h;
        for (int i2 = 0; i2 < i; i2++) {
            jm1 jm1Var = ((le0) objArr[i2]).a;
            this.f.remove(jm1Var);
            jm1Var.a();
        }
    }

    @Override // defpackage.jm1
    public final void c() {
    }

    @Override // defpackage.jm1
    public final void e() {
    }
}
