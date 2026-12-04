package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hk implements dg2 {
    public Object f = kk.p;
    public zl g;
    public final /* synthetic */ ik h;

    public hk(ik ikVar) {
        this.h = ikVar;
    }

    @Override // defpackage.dg2
    public final void a(tt1 tt1Var, int i) {
        zl zlVar = this.g;
        if (zlVar != null) {
            zlVar.a(tt1Var, i);
        }
    }

    public final Object b(hv hvVar) {
        bn bnVarJ;
        Object obj = this.f;
        boolean z = true;
        if (obj == kk.p || obj == kk.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = ik.k;
            ik ikVar = this.h;
            bn bnVar = (bn) atomicReferenceFieldUpdater.get(ikVar);
            while (!ikVar.v()) {
                long andIncrement = ik.h.getAndIncrement(ikVar);
                long j = kk.b;
                long j2 = andIncrement / j;
                int i = (int) (andIncrement % j);
                if (bnVar.d != j2) {
                    bnVarJ = ikVar.j(j2, bnVar);
                    if (bnVarJ == null) {
                        continue;
                    }
                } else {
                    bnVarJ = bnVar;
                }
                Object objF = ikVar.F(bnVarJ, i, andIncrement, null);
                l50 l50Var = kk.m;
                if (objF == l50Var) {
                    dk.t("unreachable");
                    return null;
                }
                l50 l50Var2 = kk.o;
                if (objF == l50Var2) {
                    if (andIncrement < ikVar.r()) {
                        bnVarJ.a();
                    }
                    bnVar = bnVarJ;
                } else {
                    if (objF == kk.n) {
                        ik ikVar2 = this.h;
                        zl zlVarS = sm.s(p5.E(hvVar));
                        try {
                            this.g = zlVarS;
                            Object objF2 = ikVar2.F(bnVarJ, i, andIncrement, this);
                            if (objF2 != l50Var) {
                                if (objF2 == l50Var2) {
                                    if (andIncrement < ikVar2.r()) {
                                        bnVarJ.a();
                                    }
                                    bn bnVar2 = (bn) ik.k.get(ikVar2);
                                    while (true) {
                                        if (ikVar2.v()) {
                                            zl zlVar = this.g;
                                            zlVar.getClass();
                                            this.g = null;
                                            this.f = kk.l;
                                            Throwable thN = ikVar.n();
                                            if (thN != null) {
                                                zlVar.h(new rn1(thN));
                                                break;
                                            }
                                            zlVar.h(Boolean.FALSE);
                                            break;
                                        }
                                        long andIncrement2 = ik.h.getAndIncrement(ikVar2);
                                        long j3 = kk.b;
                                        long j4 = andIncrement2 / j3;
                                        int i2 = (int) (andIncrement2 % j3);
                                        if (bnVar2.d != j4) {
                                            bn bnVarJ2 = ikVar2.j(j4, bnVar2);
                                            if (bnVarJ2 != null) {
                                                bnVar2 = bnVarJ2;
                                            }
                                        }
                                        Object objF3 = ikVar2.F(bnVar2, i2, andIncrement2, this);
                                        if (objF3 == kk.m) {
                                            a(bnVar2, i2);
                                            break;
                                        }
                                        if (objF3 == kk.o) {
                                            if (andIncrement2 < ikVar2.r()) {
                                                bnVar2.a();
                                            }
                                        } else {
                                            if (objF3 == kk.n) {
                                                throw new IllegalStateException("unexpected");
                                            }
                                            bnVar2.a();
                                            this.f = objF3;
                                            this.g = null;
                                        }
                                    }
                                } else {
                                    bnVarJ.a();
                                    this.f = objF2;
                                    this.g = null;
                                }
                                zlVarS.i(Boolean.TRUE, null);
                                break;
                            }
                            a(bnVarJ, i);
                            return zlVarS.u();
                        } catch (Throwable th) {
                            zlVarS.C();
                            throw th;
                        }
                    }
                    bnVarJ.a();
                    this.f = objF;
                }
            }
            this.f = kk.l;
            Throwable thN2 = ikVar.n();
            if (thN2 != null) {
                int i3 = nz1.a;
                throw thN2;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public final Object c() {
        Object obj = this.f;
        l50 l50Var = kk.p;
        if (obj == l50Var) {
            dk.t("`hasNext()` has not been invoked");
            return null;
        }
        this.f = l50Var;
        if (obj != kk.l) {
            return obj;
        }
        Throwable thO = this.h.o();
        int i = nz1.a;
        throw thO;
    }
}
