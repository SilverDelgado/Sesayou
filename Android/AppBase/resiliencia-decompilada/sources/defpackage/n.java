package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends m22 implements od0 {
    public byte j;
    public final /* synthetic */ f21 k;
    public final /* synthetic */ yi1 l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ ao n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(f21 f21Var, yi1 yi1Var, boolean z, ao aoVar, gv gvVar) {
        super(2, gvVar);
        this.k = f21Var;
        this.l = yi1Var;
        this.m = z;
        this.n = aoVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((n) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new n(this.k, this.l, this.m, this.n, gvVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (r7.k.a(r3, r7) == r4) goto L15;
     */
    @Override // defpackage.vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.Object r8) {
        /*
            r7 = this;
            byte r0 = r7.j
            r1 = 2
            r2 = 1
            yi1 r3 = r7.l
            sw r4 = defpackage.sw.f
            if (r0 == 0) goto L1d
            if (r0 == r2) goto L19
            if (r0 != r1) goto L12
            defpackage.oa1.s(r8)
            goto L36
        L12:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r7)
            r7 = 0
            return r7
        L19:
            defpackage.oa1.s(r8)
            goto L2b
        L1d:
            defpackage.oa1.s(r8)
            long r5 = defpackage.bo.a
            r7.j = r2
            java.lang.Object r8 = defpackage.d91.r(r5, r7)
            if (r8 != r4) goto L2b
            goto L35
        L2b:
            r7.j = r1
            f21 r8 = r7.k
            java.lang.Object r8 = r8.a(r3, r7)
            if (r8 != r4) goto L36
        L35:
            return r4
        L36:
            boolean r8 = r7.m
            ao r7 = r7.n
            if (r8 == 0) goto L3f
            r7.I = r3
            goto L41
        L3f:
            r7.E = r3
        L41:
            nc2 r7 = defpackage.nc2.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n.s(java.lang.Object):java.lang.Object");
    }
}
