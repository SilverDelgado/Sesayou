package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class oz extends o01 {
    public final int t = u61.e(this);
    public o01 u;

    @Override // defpackage.o01
    public final void A0() {
        for (o01 o01Var = this.u; o01Var != null; o01Var = o01Var.k) {
            o01Var.A0();
        }
        super.A0();
    }

    @Override // defpackage.o01
    public final void B0() {
        super.B0();
        for (o01 o01Var = this.u; o01Var != null; o01Var = o01Var.k) {
            o01Var.B0();
        }
    }

    @Override // defpackage.o01
    public final void C0(o01 o01Var) {
        this.f = o01Var;
        for (o01 o01Var2 = this.u; o01Var2 != null; o01Var2 = o01Var2.k) {
            o01Var2.C0(o01Var);
        }
    }

    @Override // defpackage.o01
    public final void D0(s61 s61Var) {
        this.m = s61Var;
        for (o01 o01Var = this.u; o01Var != null; o01Var = o01Var.k) {
            o01Var.D0(s61Var);
        }
    }

    public final nz E0(nz nzVar) {
        o01 o01Var = ((o01) nzVar).f;
        if (o01Var != nzVar) {
            o01 o01Var2 = nzVar instanceof o01 ? (o01) nzVar : null;
            o01 o01Var3 = o01Var2 != null ? o01Var2.j : null;
            if (o01Var != this.f || !sm.d(o01Var3, this)) {
                dk.t("Cannot delegate to an already delegated node");
                return null;
            }
        } else {
            if (o01Var.s) {
                kk0.b("Cannot delegate to an already attached node");
            }
            o01Var.C0(this.f);
            int i = this.h;
            int iF = u61.f(o01Var);
            o01Var.h = iF;
            int i2 = this.h;
            int i3 = iF & 2;
            if (i3 != 0 && (i2 & 2) != 0 && !(this instanceof uq0)) {
                kk0.b("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + o01Var);
            }
            o01Var.k = this.u;
            this.u = o01Var;
            o01Var.j = this;
            G0(iF | this.h, false);
            if (this.s) {
                if (i3 == 0 || (i & 2) != 0) {
                    D0(this.m);
                } else {
                    o61 o61Var = to1.Q(this).J;
                    this.f.D0(null);
                    o61Var.h();
                }
                o01Var.u0();
                o01Var.A0();
                if (!o01Var.s) {
                    kk0.b("autoInvalidateInsertedNode called on unattached node");
                }
                u61.a(o01Var, -1, 1);
            }
        }
        return nzVar;
    }

    public final void F0(nz nzVar) {
        o01 o01Var = null;
        for (o01 o01Var2 = this.u; o01Var2 != null; o01Var2 = o01Var2.k) {
            if (o01Var2 == nzVar) {
                boolean z = o01Var2.s;
                if (z) {
                    m21 m21Var = u61.a;
                    if (!z) {
                        kk0.b("autoInvalidateRemovedNode called on unattached node");
                    }
                    u61.a(o01Var2, -1, 2);
                    o01Var2.B0();
                    o01Var2.v0();
                }
                o01Var2.C0(o01Var2);
                o01Var2.i = 0;
                o01 o01Var3 = o01Var2.k;
                if (o01Var == null) {
                    this.u = o01Var3;
                } else {
                    o01Var.k = o01Var3;
                }
                o01Var2.k = null;
                o01Var2.j = null;
                int i = this.h;
                int iF = u61.f(this);
                G0(iF, true);
                if (this.s && (i & 2) != 0 && (iF & 2) == 0) {
                    o61 o61Var = to1.Q(this).J;
                    this.f.D0(null);
                    o61Var.h();
                    return;
                }
                return;
            }
            o01Var = o01Var2;
        }
        dk.h(nzVar, "Could not find delegate: ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [o01] */
    /* JADX WARN: Type inference failed for: r2v2, types: [o01] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void G0(int i, boolean z) {
        o01 o01Var;
        int i2 = this.h;
        this.h = i;
        if (i2 != i) {
            o01 o01Var2 = this.f;
            if (o01Var2 == this) {
                this.i = i;
            }
            boolean z2 = this.s;
            ?? r2 = this;
            if (z2) {
                while (r2 != 0) {
                    i |= r2.h;
                    r2.h = i;
                    if (r2 == o01Var2) {
                        break;
                    } else {
                        r2 = r2.j;
                    }
                }
                if (z && r2 == o01Var2) {
                    i = u61.f(o01Var2);
                    o01Var2.h = i;
                }
                int i3 = i | ((r2 == 0 || (o01Var = r2.k) == null) ? 0 : o01Var.i);
                for (?? r3 = r2; r3 != 0; r3 = r3.j) {
                    i3 |= r3.h;
                    r3.i = i3;
                }
            }
        }
    }

    @Override // defpackage.o01
    public final void u0() {
        super.u0();
        for (o01 o01Var = this.u; o01Var != null; o01Var = o01Var.k) {
            o01Var.D0(this.m);
            if (!o01Var.s) {
                o01Var.u0();
            }
        }
    }

    @Override // defpackage.o01
    public final void v0() {
        for (o01 o01Var = this.u; o01Var != null; o01Var = o01Var.k) {
            o01Var.v0();
        }
        super.v0();
    }

    @Override // defpackage.o01
    public final void z0() {
        super.z0();
        for (o01 o01Var = this.u; o01Var != null; o01Var = o01Var.k) {
            o01Var.z0();
        }
    }
}
