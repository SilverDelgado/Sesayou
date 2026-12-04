package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class q22 extends m22 implements od0 {
    public byte j;
    public final /* synthetic */ long k;
    public final /* synthetic */ s22 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q22(long j, s22 s22Var, gv gvVar) {
        super(2, gvVar);
        this.k = j;
        this.l = s22Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((q22) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new q22(this.k, this.l, gvVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0033, code lost:
    
        if (defpackage.d91.r(8, r10) == r7) goto L15;
     */
    @Override // defpackage.vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.Object r11) {
        /*
            r10 = this;
            byte r0 = r10.j
            r1 = 8
            long r3 = r10.k
            r5 = 2
            r6 = 1
            sw r7 = defpackage.sw.f
            if (r0 == 0) goto L1f
            if (r0 == r6) goto L1b
            if (r0 != r5) goto L14
            defpackage.oa1.s(r11)
            goto L36
        L14:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r10)
            r10 = 0
            return r10
        L1b:
            defpackage.oa1.s(r11)
            goto L2d
        L1f:
            defpackage.oa1.s(r11)
            long r8 = r3 - r1
            r10.j = r6
            java.lang.Object r11 = defpackage.d91.r(r8, r10)
            if (r11 != r7) goto L2d
            goto L35
        L2d:
            r10.j = r5
            java.lang.Object r11 = defpackage.d91.r(r1, r10)
            if (r11 != r7) goto L36
        L35:
            return r7
        L36:
            s22 r10 = r10.l
            zl r10 = r10.h
            if (r10 == 0) goto L49
            zg1 r11 = new zg1
            r11.<init>(r3)
            rn1 r0 = new rn1
            r0.<init>(r11)
            r10.h(r0)
        L49:
            nc2 r10 = defpackage.nc2.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q22.s(java.lang.Object):java.lang.Object");
    }
}
