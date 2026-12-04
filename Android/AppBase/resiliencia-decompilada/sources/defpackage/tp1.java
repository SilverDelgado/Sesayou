package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tp1 extends up1 implements Iterator {
    public sp1 f;
    public boolean g = true;
    public final /* synthetic */ vp1 h;

    public tp1(vp1 vp1Var) {
        this.h = vp1Var;
    }

    @Override // defpackage.up1
    public final void a(sp1 sp1Var) {
        sp1 sp1Var2 = this.f;
        if (sp1Var == sp1Var2) {
            sp1 sp1Var3 = sp1Var2.i;
            this.f = sp1Var3;
            this.g = sp1Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.g) {
            return this.h.f != null;
        }
        sp1 sp1Var = this.f;
        return (sp1Var == null || sp1Var.h == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.g) {
            this.g = false;
            sp1 sp1Var = this.h.f;
            this.f = sp1Var;
            return sp1Var;
        }
        sp1 sp1Var2 = this.f;
        sp1 sp1Var3 = sp1Var2 != null ? sp1Var2.h : null;
        this.f = sp1Var3;
        return sp1Var3;
    }
}
