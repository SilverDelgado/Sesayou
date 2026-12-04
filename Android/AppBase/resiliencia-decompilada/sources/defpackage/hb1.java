package defpackage;

import android.content.Context;
import es.uma.seguridad.appbase.R;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hb1 implements od0 {
    public final /* synthetic */ p01 f;
    public final /* synthetic */ od0 g;
    public final /* synthetic */ w42 h;
    public final /* synthetic */ String i;
    public final /* synthetic */ kd0 j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ k72 l;
    public final /* synthetic */ vp0 m;
    public final /* synthetic */ up0 n;
    public final /* synthetic */ boolean o;
    public final /* synthetic */ int p;
    public final /* synthetic */ boolean q;
    public final /* synthetic */ cg2 r;
    public final /* synthetic */ f21 s;
    public final /* synthetic */ jw1 t;

    /* JADX WARN: Multi-variable type inference failed */
    public hb1(p01 p01Var, od0 od0Var, w42 w42Var, String str, kd0 kd0Var, boolean z, k72 k72Var, vp0 vp0Var, up0 up0Var, boolean z2, int i, int i2, cg2 cg2Var, f21 f21Var, jw1 jw1Var) {
        this.f = p01Var;
        this.g = od0Var;
        this.h = w42Var;
        this.i = str;
        this.j = kd0Var;
        this.k = z;
        this.l = k72Var;
        this.m = vp0Var;
        this.n = up0Var;
        this.o = z2;
        this.p = i;
        this.q = i2;
        this.r = cg2Var;
        this.s = f21Var;
        this.t = jw1Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        p01 p01VarM;
        he0 he0Var = (he0) obj;
        int iIntValue = ((Number) obj2).intValue();
        if (he0Var.O(iIntValue & 1, (iIntValue & 3) != 2)) {
            if (this.g != null) {
                he0Var.W(-903490605);
                Object objL = he0Var.L();
                if (objL == fs.a) {
                    objL = new au0((byte) 19);
                    he0Var.g0(objL);
                }
                AtomicInteger atomicInteger = qu1.a;
                me meVar = new me((kd0) objL, true);
                long j = ((jb2) he0Var.j(lb2.a)).l.b.c;
                long j2 = ya2.l;
                if ((1095216660480L & j) != 4294967296L) {
                    j = j2;
                }
                p01VarM = qk.M(meVar, 0.0f, ((yz) he0Var.j(xs.h)).I(j) / 2.0f, 0.0f, 13);
                he0Var.p(false);
            } else {
                he0Var.W(-903106918);
                he0Var.p(false);
                p01VarM = m01.a;
            }
            p01 p01VarC = this.f.c(p01VarM);
            he0Var.j(r5.a);
            ((Context) he0Var.j(r5.b)).getResources().getString(R.string.default_error_message);
            p01 p01VarA = jx1.a(p01VarC, 280.0f, 56.0f);
            w42 w42Var = this.h;
            xy1 xy1Var = new xy1(w42Var.i);
            od0 od0Var = this.g;
            jw1 jw1Var = this.t;
            String str = this.i;
            boolean z = this.k;
            boolean z2 = this.o;
            cg2 cg2Var = this.r;
            f21 f21Var = this.s;
            gh.a(str, this.j, p01VarA, z, this.l, this.m, this.n, z2, this.p, this.q ? 1 : 0, cg2Var, null, f21Var, xy1Var, tm0.R(-1189274459, new gb1(str, z, z2, cg2Var, f21Var, od0Var, w42Var, jw1Var), he0Var), he0Var, 0);
        } else {
            he0Var.R();
        }
        return nc2.a;
    }
}
