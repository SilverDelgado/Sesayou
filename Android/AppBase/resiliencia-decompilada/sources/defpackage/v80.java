package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v80 extends m22 implements pd0 {
    public byte j;
    public /* synthetic */ s80 k;
    public /* synthetic */ Object l;
    public final /* synthetic */ od0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v80(od0 od0Var, gv gvVar) {
        super(3, gvVar);
        this.m = od0Var;
    }

    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        v80 v80Var = new v80(this.m, (gv) obj3);
        v80Var.k = (s80) obj;
        v80Var.l = obj2;
        return v80Var.s(nc2.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        if (r0.n(r6, r5) == r4) goto L15;
     */
    @Override // defpackage.vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.Object r6) {
        /*
            r5 = this;
            byte r0 = r5.j
            r1 = 0
            r2 = 2
            r3 = 1
            sw r4 = defpackage.sw.f
            if (r0 == 0) goto L1d
            if (r0 == r3) goto L17
            if (r0 != r2) goto L11
            defpackage.oa1.s(r6)
            goto L3c
        L11:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r5)
            return r1
        L17:
            s80 r0 = r5.k
            defpackage.oa1.s(r6)
            goto L31
        L1d:
            defpackage.oa1.s(r6)
            s80 r0 = r5.k
            java.lang.Object r6 = r5.l
            r5.k = r0
            r5.j = r3
            od0 r3 = r5.m
            java.lang.Object r6 = r3.g(r6, r5)
            if (r6 != r4) goto L31
            goto L3b
        L31:
            r5.k = r1
            r5.j = r2
            java.lang.Object r5 = r0.n(r6, r5)
            if (r5 != r4) goto L3c
        L3b:
            return r4
        L3c:
            nc2 r5 = defpackage.nc2.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v80.s(java.lang.Object):java.lang.Object");
    }
}
