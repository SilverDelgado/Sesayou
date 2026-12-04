package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class uz1 extends m22 implements pd0 {
    public byte j;
    public /* synthetic */ s80 k;
    public /* synthetic */ int l;
    public final /* synthetic */ vz1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz1(vz1 vz1Var, gv gvVar) {
        super(3, gvVar);
        this.m = vz1Var;
    }

    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        uz1 uz1Var = new uz1(this.m, (gv) obj3);
        uz1Var.k = (s80) obj;
        uz1Var.l = iIntValue;
        return uz1Var.s(nc2.a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0061 A[PHI: r0
  0x0061: PHI (r0v3 s80) = (r0v2 s80), (r0v6 s80) binds: [B:25:0x005e, B:13:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (r0.n(defpackage.tw1.f, r8) == r7) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
    
        if (r0.n(defpackage.tw1.h, r8) == r7) goto L32;
     */
    @Override // defpackage.vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.j
            r1 = 0
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            sw r7 = defpackage.sw.f
            if (r0 == 0) goto L33
            if (r0 == r6) goto L2f
            if (r0 == r5) goto L29
            if (r0 == r4) goto L23
            if (r0 == r3) goto L1d
            if (r0 != r2) goto L17
            goto L2f
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r8)
            return r1
        L1d:
            s80 r0 = r8.k
            defpackage.oa1.s(r9)
            goto L71
        L23:
            s80 r0 = r8.k
            defpackage.oa1.s(r9)
            goto L61
        L29:
            s80 r0 = r8.k
            defpackage.oa1.s(r9)
            goto L54
        L2f:
            defpackage.oa1.s(r9)
            goto L7e
        L33:
            defpackage.oa1.s(r9)
            s80 r0 = r8.k
            int r9 = r8.l
            if (r9 <= 0) goto L47
            r8.j = r6
            tw1 r9 = defpackage.tw1.f
            java.lang.Object r8 = r0.n(r9, r8)
            if (r8 != r7) goto L7e
            goto L7d
        L47:
            r8.k = r0
            r8.j = r5
            r5 = 0
            java.lang.Object r9 = defpackage.d91.r(r5, r8)
            if (r9 != r7) goto L54
            goto L7d
        L54:
            r8.k = r0
            r8.j = r4
            tw1 r9 = defpackage.tw1.g
            java.lang.Object r9 = r0.n(r9, r8)
            if (r9 != r7) goto L61
            goto L7d
        L61:
            r8.k = r0
            r8.j = r3
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r9 = defpackage.d91.r(r3, r8)
            if (r9 != r7) goto L71
            goto L7d
        L71:
            r8.k = r1
            r8.j = r2
            tw1 r9 = defpackage.tw1.h
            java.lang.Object r8 = r0.n(r9, r8)
            if (r8 != r7) goto L7e
        L7d:
            return r7
        L7e:
            nc2 r8 = defpackage.nc2.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uz1.s(java.lang.Object):java.lang.Object");
    }
}
