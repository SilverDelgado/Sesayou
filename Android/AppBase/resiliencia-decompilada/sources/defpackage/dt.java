package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dt extends ik {
    public final gk u;

    public dt(int i, gk gkVar) {
        super(i);
        this.u = gkVar;
        if (gkVar == gk.f) {
            h81.f(bm1.a(ik.class).c(), " instead", "This implementation does not support suspension for senders, use ");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        dk.e(hz1.j(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    public final Object J(Object obj, boolean z) {
        gk gkVar = this.u;
        gk gkVar2 = gk.h;
        nc2 nc2Var = nc2.a;
        if (gkVar == gkVar2) {
            Object objC = super.c(obj);
            return (!(objC instanceof an) || (objC instanceof zm)) ? objC : nc2Var;
        }
        Object obj2 = kk.d;
        bn bnVar = (bn) lf.a.getObjectVolatile(this, ik.s);
        while (true) {
            long andIncrement = ik.g.getAndIncrement(this);
            long j = 1152921504606846975L & andIncrement;
            boolean zU = u(andIncrement, false);
            int i = kk.b;
            long j2 = i;
            long j3 = j / j2;
            int i2 = (int) (j % j2);
            if (bnVar.d != j3) {
                bn bnVarK = k(j3, bnVar);
                if (bnVarK != null) {
                    bnVar = bnVarK;
                } else if (zU) {
                    return new zm(q());
                }
            }
            int iG = G(bnVar, i2, obj, j, obj2, zU);
            if (iG == 0) {
                bnVar.a();
                return nc2Var;
            }
            if (iG != 1) {
                if (iG != 2) {
                    if (iG == 3) {
                        dk.t("unexpected");
                        return null;
                    }
                    if (iG == 4) {
                        if (j < p()) {
                            bnVar.a();
                        }
                        return new zm(q());
                    }
                    if (iG == 5) {
                        bnVar.a();
                    }
                } else {
                    if (zU) {
                        bnVar.h();
                        return new zm(q());
                    }
                    dg2 dg2Var = obj2 instanceof dg2 ? (dg2) obj2 : null;
                    if (dg2Var != null) {
                        dg2Var.a(bnVar, i2 + i);
                    }
                    h((bnVar.d * j2) + ((long) i2));
                }
            }
            return nc2Var;
        }
    }

    @Override // defpackage.ik, defpackage.lv1
    public final Object a(gv gvVar, Object obj) throws Throwable {
        if (J(obj, true) instanceof zm) {
            throw q();
        }
        return nc2.a;
    }

    @Override // defpackage.ik, defpackage.lv1
    public final Object c(Object obj) {
        return J(obj, false);
    }

    @Override // defpackage.ik
    public final boolean x() {
        return this.u == gk.g;
    }
}
