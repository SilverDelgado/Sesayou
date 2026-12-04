package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ja extends m22 implements kd0 {
    public nb j;
    public ul1 k;
    public boolean l;
    public final /* synthetic */ la m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ n32 o;
    public final /* synthetic */ long p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja(la laVar, Object obj, n32 n32Var, long j, gv gvVar) {
        super(1, gvVar);
        this.m = laVar;
        this.n = obj;
        this.o = n32Var;
        this.p = j;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        n32 n32Var = this.o;
        long j = this.p;
        return new ja(this.m, this.n, n32Var, j, (gv) obj).s(nc2.a);
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        nb nbVar;
        ul1 ul1Var;
        n32 n32Var = this.o;
        boolean z = this.l;
        la laVar = this.m;
        try {
            if (!z) {
                oa1.s(obj);
                laVar.c.h = (sb) laVar.a.a.k(this.n);
                laVar.e.setValue(n32Var.c);
                laVar.d.setValue(Boolean.TRUE);
                nb nbVar2 = laVar.c;
                nb nbVar3 = new nb(nbVar2.f, nbVar2.g.getValue(), tm0.o(nbVar2.h), nbVar2.i, Long.MIN_VALUE, nbVar2.k);
                ul1 ul1Var2 = new ul1();
                long j = this.p;
                ia iaVar = new ia((Object) laVar, (Object) nbVar3, (Object) ul1Var2, (byte) 0);
                this.j = nbVar3;
                this.k = ul1Var2;
                this.l = true;
                Object objC = dw1.c(nbVar3, n32Var, j, iaVar, this);
                sw swVar = sw.f;
                if (objC == swVar) {
                    return swVar;
                }
                nbVar = nbVar3;
                ul1Var = ul1Var2;
            } else {
                if (!z) {
                    dk.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ul1Var = this.k;
                nbVar = this.j;
                oa1.s(obj);
            }
            kb kbVar = ul1Var.f ? kb.f : kb.g;
            laVar.c();
            return new sk0(nbVar, kbVar, (byte) 3);
        } catch (CancellationException e) {
            laVar.c();
            throw e;
        }
    }
}
