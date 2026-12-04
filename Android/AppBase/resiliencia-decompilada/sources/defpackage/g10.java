package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g10 extends i10 implements tw, gv {
    public static final /* synthetic */ long m = lf.a.objectFieldOffset(g10.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final kw i;
    public final hv j;
    public Object k;
    public final Object l;

    public g10(kw kwVar, hv hvVar) {
        super(-1);
        this.i = kwVar;
        this.j = hvVar;
        this.k = wa2.e;
        this.l = sm.K(hvVar.f());
    }

    @Override // defpackage.tw
    public final tw e() {
        return this.j;
    }

    @Override // defpackage.gv
    public final iw f() {
        return this.j.f();
    }

    @Override // defpackage.gv
    public final void h(Object obj) {
        Throwable thA = sn1.a(obj);
        Object zpVar = thA == null ? obj : new zp(thA, false);
        hv hvVar = this.j;
        iw iwVarF = hvVar.f();
        kw kwVar = this.i;
        if (kwVar.W(iwVarF)) {
            this.k = zpVar;
            this.h = 0;
            kwVar.V(hvVar.f(), this);
            return;
        }
        p60 p60VarA = v72.a();
        if (p60VarA.h >= 4294967296L) {
            this.k = zpVar;
            this.h = 0;
            p60VarA.Z(this);
            return;
        }
        p60VarA.a0(true);
        try {
            iw iwVarF2 = hvVar.f();
            Object objP = sm.P(iwVarF2, this.l);
            try {
                hvVar.h(obj);
                sm.G(iwVarF2, objP);
                while (p60VarA.c0()) {
                }
            } catch (Throwable th) {
                sm.G(iwVarF2, objP);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                k(th2);
            } finally {
                p60VarA.Y(true);
            }
        }
    }

    @Override // defpackage.i10
    public final Object l() {
        Object obj = this.k;
        this.k = wa2.e;
        return obj;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.i + ", " + tx.s0(this.j) + ']';
    }

    @Override // defpackage.i10
    public final gv c() {
        return this;
    }
}
