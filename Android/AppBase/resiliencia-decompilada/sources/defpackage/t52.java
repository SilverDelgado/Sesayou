package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class t52 extends m22 implements kd0 {
    public byte j;
    public final /* synthetic */ a62 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t52(a62 a62Var, gv gvVar) {
        super(1, gvVar);
        this.k = a62Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        return new t52(this.k, (gv) obj).s(nc2.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (r13 == r6) goto L28;
     */
    @Override // defpackage.vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.Object r14) {
        /*
            r13 = this;
            byte r0 = r13.j
            r1 = 0
            nc2 r2 = defpackage.nc2.a
            r3 = 2
            r4 = 1
            a62 r5 = r13.k
            sw r6 = defpackage.sw.f
            if (r0 == 0) goto L1f
            if (r0 == r4) goto L1b
            if (r0 != r3) goto L15
            defpackage.oa1.s(r14)
            goto L6c
        L15:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r13)
            return r1
        L1b:
            defpackage.oa1.s(r14)
            goto L2b
        L1f:
            defpackage.oa1.s(r14)
            r13.j = r4
            java.lang.Object r14 = r5.t(r13)
            if (r14 != r6) goto L2b
            goto L6b
        L2b:
            ic1 r14 = r5.f()
            if (r14 == 0) goto L6c
            java.lang.Object r0 = r14.f
            r12 = r0
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r14 = r14.g
            d72 r14 = (defpackage.d72) r14
            long r8 = r14.a
            ig1 r14 = r5.j
            if (r14 == 0) goto L6c
            r13.j = r3
            r11 = r14
            mg1 r11 = (defpackage.mg1) r11
            int r14 = r12.length()
            if (r14 != 0) goto L4c
            goto L52
        L4c:
            boolean r14 = defpackage.d72.c(r8)
            if (r14 == 0) goto L54
        L52:
            r13 = r2
            goto L65
        L54:
            kg1 r7 = new kg1
            r10 = 0
            r7.<init>(r8, r10, r11, r12)
            iw r14 = r11.a
            k30 r0 = new k30
            r0.<init>(r11, r7, r1)
            java.lang.Object r13 = defpackage.wi2.G(r14, r0, r13)
        L65:
            if (r13 != r6) goto L68
            goto L69
        L68:
            r13 = r2
        L69:
            if (r13 != r6) goto L6c
        L6b:
            return r6
        L6c:
            r5.B = r4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t52.s(java.lang.Object):java.lang.Object");
    }
}
