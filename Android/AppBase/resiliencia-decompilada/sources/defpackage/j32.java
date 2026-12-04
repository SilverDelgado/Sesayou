package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j32 extends qn1 implements od0 {
    public pz1 h;
    public byte i;
    public /* synthetic */ Object j;
    public final /* synthetic */ rw k;
    public final /* synthetic */ pd0 l;
    public final /* synthetic */ kd0 m;
    public final /* synthetic */ wi1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j32(rw rwVar, pd0 pd0Var, kd0 kd0Var, wi1 wi1Var, gv gvVar) {
        super(2, gvVar);
        this.k = rwVar;
        this.l = pd0Var;
        this.m = kd0Var;
        this.n = wi1Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((j32) p((gv) obj2, (s22) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        j32 j32Var = new j32(this.k, this.l, this.m, this.n, gvVar);
        j32Var.j = obj;
        return j32Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0072, code lost:
    
        if (r14 == r11) goto L20;
     */
    @Override // defpackage.vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.Object r14) {
        /*
            r13 = this;
            byte r0 = r13.i
            r1 = 0
            rw r2 = r13.k
            r3 = 2
            r4 = 1
            wi1 r7 = r13.n
            r9 = 0
            sw r11 = defpackage.sw.f
            if (r0 == 0) goto L2c
            if (r0 == r4) goto L21
            if (r0 != r3) goto L1a
            java.lang.Object r0 = r13.j
            mn0 r0 = (defpackage.mn0) r0
            defpackage.oa1.s(r14)
            goto L75
        L1a:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r13)
            r13 = 0
            return r13
        L21:
            pz1 r0 = r13.h
            java.lang.Object r5 = r13.j
            s22 r5 = (defpackage.s22) r5
            defpackage.oa1.s(r14)
        L2a:
            r12 = r5
            goto L51
        L2c:
            defpackage.oa1.s(r14)
            java.lang.Object r14 = r13.j
            r5 = r14
            s22 r5 = (defpackage.s22) r5
            o30 r14 = defpackage.m32.a
            i32 r14 = new i32
            r14.<init>(r7, r9, r1)
            pz1 r14 = defpackage.wi2.v(r2, r9, r14, r4)
            r13.j = r5
            r13.h = r14
            r13.i = r4
            r0 = 3
            java.lang.Object r0 = defpackage.m32.b(r5, r13, r0)
            if (r0 != r11) goto L4d
            goto L74
        L4d:
            r12 = r0
            r0 = r14
            r14 = r12
            goto L2a
        L51:
            r8 = r14
            eh1 r8 = (defpackage.eh1) r8
            r8.a()
            o30 r14 = defpackage.m32.a
            pd0 r6 = r13.l
            if (r6 == r14) goto L66
            g32 r5 = new g32
            r10 = 0
            r5.<init>(r6, r7, r8, r9, r10)
            defpackage.m32.d(r2, r0, r5)
        L66:
            r13.j = r0
            r13.h = r9
            r13.i = r3
            yg1 r14 = defpackage.yg1.g
            java.lang.Object r14 = defpackage.m32.e(r12, r14, r13)
            if (r14 != r11) goto L75
        L74:
            return r11
        L75:
            eh1 r14 = (defpackage.eh1) r14
            if (r14 != 0) goto L82
            h32 r13 = new h32
            r13.<init>(r7, r9, r1)
            defpackage.m32.d(r2, r0, r13)
            goto L99
        L82:
            r14.a()
            h32 r1 = new h32
            r1.<init>(r7, r9, r4)
            defpackage.m32.d(r2, r0, r1)
            long r0 = r14.c
            x71 r14 = new x71
            r14.<init>(r0)
            kd0 r13 = r13.m
            r13.k(r14)
        L99:
            nc2 r13 = defpackage.nc2.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j32.s(java.lang.Object):java.lang.Object");
    }
}
