package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class np1 extends hv implements s80 {
    public final s80 i;
    public final iw j;
    public final int k;
    public iw l;
    public gv m;

    public np1(s80 s80Var, iw iwVar) {
        super(yp.h, r50.f);
        this.i = s80Var;
        this.j = iwVar;
        this.k = ((Number) iwVar.y(new re((byte) 19), 0)).intValue();
    }

    @Override // defpackage.vg, defpackage.tw
    public final tw e() {
        gv gvVar = this.m;
        if (gvVar instanceof tw) {
            return (tw) gvVar;
        }
        return null;
    }

    @Override // defpackage.hv, defpackage.gv
    public final iw f() {
        iw iwVar = this.l;
        return iwVar == null ? r50.f : iwVar;
    }

    @Override // defpackage.s80
    public final Object n(Object obj, gv gvVar) {
        try {
            Object objU = u(gvVar, obj);
            return objU == sw.f ? objU : nc2.a;
        } catch (Throwable th) {
            this.l = new g20(gvVar.f(), th);
            throw th;
        }
    }

    @Override // defpackage.vg
    public final StackTraceElement q() {
        return null;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        Throwable thA = sn1.a(obj);
        if (thA != null) {
            this.l = new g20(f(), thA);
        }
        gv gvVar = this.m;
        if (gvVar != null) {
            gvVar.h(obj);
        }
        return sw.f;
    }

    public final Object u(gv gvVar, Object obj) {
        iw iwVarF = gvVar.f();
        qk.z(iwVarF);
        iw iwVar = this.l;
        if (iwVar != iwVarF) {
            if (iwVar instanceof g20) {
                throw new IllegalStateException(q02.x("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((g20) iwVar).g + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) iwVarF.y(new u7(this, (byte) 14), 0)).intValue() != this.k) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.j + ",\n\t\tbut emission happened in " + iwVarF + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.l = iwVarF;
        }
        this.m = gvVar;
        pd0 pd0Var = pp1.a;
        s80 s80Var = this.i;
        s80Var.getClass();
        Object objD = pd0Var.d(s80Var, obj, this);
        if (!sm.d(objD, sw.f)) {
            this.m = null;
        }
        return objD;
    }
}
