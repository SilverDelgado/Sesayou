package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rp1 extends up1 implements Iterator {
    public sp1 f;
    public sp1 g;

    @Override // defpackage.up1
    public final void a(sp1 sp1Var) {
        sp1 sp1Var2 = this.f;
        sp1 sp1Var3 = null;
        if (sp1Var2 == sp1Var && sp1Var == this.g) {
            this.g = null;
            this.f = null;
            sp1Var2 = null;
        }
        sp1 sp1Var4 = sp1Var2;
        if (sp1Var2 == sp1Var) {
            sp1Var4 = sp1Var2.i;
            this.f = sp1Var4;
        }
        sp1 sp1Var5 = this.g;
        if (sp1Var5 == sp1Var) {
            if (sp1Var5 != sp1Var4 && sp1Var4 != null) {
                sp1Var3 = sp1Var5.h;
            }
            this.g = sp1Var3;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.g != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        sp1 sp1Var = this.g;
        sp1 sp1Var2 = this.f;
        this.g = (sp1Var == sp1Var2 || sp1Var2 == null) ? null : sp1Var.h;
        return sp1Var;
    }
}
