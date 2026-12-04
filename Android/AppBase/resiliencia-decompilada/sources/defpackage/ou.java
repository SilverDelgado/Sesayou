package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ou extends m22 implements od0 {
    public boolean j;
    public /* synthetic */ Object k;
    public final /* synthetic */ pu l;
    public final /* synthetic */ yc2 m;
    public final /* synthetic */ vj n;
    public final /* synthetic */ long o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou(pu puVar, yc2 yc2Var, vj vjVar, long j, gv gvVar) {
        super(2, gvVar);
        this.l = puVar;
        this.m = yc2Var;
        this.n = vjVar;
        this.o = j;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((ou) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        ou ouVar = new ou(this.l, this.m, this.n, this.o, gvVar);
        ouVar.k = obj;
        return ouVar;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        pu puVar = this.l;
        lj ljVar = puVar.x;
        boolean z = this.j;
        try {
            try {
                if (!z) {
                    oa1.s(obj);
                    mn0 mn0VarC = qk.C(((rw) this.k).k());
                    puVar.A = true;
                    us1 us1Var = puVar.u;
                    i31 i31Var = i31.f;
                    nu nuVar = new nu(this.m, puVar, this.n, this.o, mn0VarC, null);
                    this.j = true;
                    Object objF = us1Var.f(i31Var, nuVar, this);
                    sw swVar = sw.f;
                    if (objF == swVar) {
                        return swVar;
                    }
                } else {
                    if (!z) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj);
                }
                ljVar.b();
                puVar.A = false;
                ljVar.a(null);
                puVar.y = false;
                return nc2.a;
            } catch (CancellationException e) {
                throw e;
            }
        } catch (Throwable th) {
            puVar.A = false;
            ljVar.a(null);
            puVar.y = false;
            throw th;
        }
    }
}
