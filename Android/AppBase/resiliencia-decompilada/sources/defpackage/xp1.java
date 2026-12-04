package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xp1 implements jm1 {
    public rq1 f;
    public aq1 g;
    public String h;
    public Object i;
    public Object[] j;
    public ke k;
    public final v8 l = new v8((Object) this, (byte) 25);

    public xp1(rq1 rq1Var, aq1 aq1Var, String str, Object obj, Object[] objArr) {
        this.f = rq1Var;
        this.g = aq1Var;
        this.h = str;
        this.i = obj;
        this.j = objArr;
    }

    @Override // defpackage.jm1
    public final void a() {
        b();
    }

    public final void b() {
        String strE;
        aq1 aq1Var = this.g;
        if (this.k != null) {
            h81.f(this.k, ") is not null", "entry(");
            return;
        }
        if (aq1Var != null) {
            v8 v8Var = this.l;
            Object objA = v8Var.a();
            if (objA == null || aq1Var.c(objA)) {
                this.k = aq1Var.a(this.h, v8Var);
                return;
            }
            if (objA instanceof hy1) {
                hy1 hy1Var = (hy1) objA;
                if (hy1Var.d() == v01.i || hy1Var.d() == v01.w || hy1Var.d() == v01.o) {
                    strE = "MutableState containing " + hy1Var.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    strE = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                strE = na1.e(objA);
            }
            throw new IllegalArgumentException(strE);
        }
    }

    @Override // defpackage.jm1
    public final void c() {
        ke keVar = this.k;
        if (keVar != null) {
            keVar.F();
        }
    }

    @Override // defpackage.jm1
    public final void e() {
        ke keVar = this.k;
        if (keVar != null) {
            keVar.F();
        }
    }
}
