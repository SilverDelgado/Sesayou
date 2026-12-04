package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n31 extends m22 implements od0 {
    public q31 j;
    public Object k;
    public vy l;
    public o31 m;
    public byte n;
    public /* synthetic */ Object o;
    public final /* synthetic */ i31 p;
    public final /* synthetic */ o31 q;
    public final /* synthetic */ od0 r;
    public final /* synthetic */ vy s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n31(i31 i31Var, o31 o31Var, od0 od0Var, vy vyVar, gv gvVar) {
        super(2, gvVar);
        this.p = i31Var;
        this.q = o31Var;
        this.r = od0Var;
        this.s = vyVar;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((n31) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        n31 n31Var = new n31(this.p, this.q, this.r, this.s, gvVar);
        n31Var.o = obj;
        return n31Var;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstInlineVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected instance arg in invoke
        	at jadx.core.dex.visitors.ConstInlineVisitor.addExplicitCast(ConstInlineVisitor.java:285)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceArg(ConstInlineVisitor.java:267)
        	at jadx.core.dex.visitors.ConstInlineVisitor.replaceConst(ConstInlineVisitor.java:177)
        	at jadx.core.dex.visitors.ConstInlineVisitor.checkInsn(ConstInlineVisitor.java:110)
        	at jadx.core.dex.visitors.ConstInlineVisitor.process(ConstInlineVisitor.java:55)
        	at jadx.core.dex.visitors.ConstInlineVisitor.visit(ConstInlineVisitor.java:47)
        */
    @Override // defpackage.vg
    public final java.lang.Object s(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.n
            r1 = 2
            r2 = 1
            r3 = 0
            sw r4 = defpackage.sw.f
            if (r0 == 0) goto L3c
            if (r0 == r2) goto L25
            if (r0 != r1) goto L1f
            java.lang.Object r0 = r8.k
            o31 r0 = (defpackage.o31) r0
            q31 r1 = r8.j
            java.lang.Object r8 = r8.o
            k31 r8 = (defpackage.k31) r8
            defpackage.oa1.s(r9)     // Catch: java.lang.Throwable -> L1c
            goto L90
        L1c:
            r9 = move-exception
            goto Lab
        L1f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r8)
            return r3
        L25:
            o31 r0 = r8.m
            vy r2 = r8.l
            java.lang.Object r5 = r8.k
            od0 r5 = (defpackage.od0) r5
            q31 r6 = r8.j
            java.lang.Object r7 = r8.o
            k31 r7 = (defpackage.k31) r7
            defpackage.oa1.s(r9)
            r9 = r6
            r6 = r5
            r5 = r9
            r9 = r0
            r0 = r7
            goto L78
        L3c:
            defpackage.oa1.s(r9)
            java.lang.Object r9 = r8.o
            rw r9 = (defpackage.rw) r9
            k31 r0 = new k31
            iw r9 = r9.k()
            o3 r5 = defpackage.o3.V
            gw r9 = r9.u(r5)
            r9.getClass()
            mn0 r9 = (defpackage.mn0) r9
            i31 r5 = r8.p
            r0.<init>(r5, r9)
            o31 r9 = r8.q
            r9.a(r0)
            s31 r5 = r9.b
            r8.o = r0
            r8.j = r5
            od0 r6 = r8.r
            r8.k = r6
            vy r7 = r8.s
            r8.l = r7
            r8.m = r9
            r8.n = r2
            java.lang.Object r2 = r5.d(r8)
            if (r2 != r4) goto L77
            goto L8a
        L77:
            r2 = r7
        L78:
            r8.o = r0     // Catch: java.lang.Throwable -> La5
            r8.j = r5     // Catch: java.lang.Throwable -> La5
            r8.k = r9     // Catch: java.lang.Throwable -> La5
            r8.l = r3     // Catch: java.lang.Throwable -> La5
            r8.m = r3     // Catch: java.lang.Throwable -> La5
            r8.n = r1     // Catch: java.lang.Throwable -> La5
            java.lang.Object r8 = r6.g(r2, r8)     // Catch: java.lang.Throwable -> La5
            if (r8 != r4) goto L8b
        L8a:
            return r4
        L8b:
            r1 = r9
            r9 = r8
            r8 = r0
            r0 = r1
            r1 = r5
        L90:
            java.util.concurrent.atomic.AtomicReference r0 = r0.a     // Catch: java.lang.Throwable -> La3
        L92:
            boolean r2 = r0.compareAndSet(r8, r3)     // Catch: java.lang.Throwable -> La3
            if (r2 == 0) goto L99
            goto L9f
        L99:
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> La3
            if (r2 == r8) goto L92
        L9f:
            r1.b(r3)
            return r9
        La3:
            r8 = move-exception
            goto Lbb
        La5:
            r8 = move-exception
            r1 = r9
            r9 = r8
            r8 = r0
            r0 = r1
            r1 = r5
        Lab:
            java.util.concurrent.atomic.AtomicReference r0 = r0.a     // Catch: java.lang.Throwable -> La3
        Lad:
            boolean r2 = r0.compareAndSet(r8, r3)     // Catch: java.lang.Throwable -> La3
            if (r2 != 0) goto Lba
            java.lang.Object r2 = r0.get()     // Catch: java.lang.Throwable -> La3
            if (r2 != r8) goto Lba
            goto Lad
        Lba:
            throw r9     // Catch: java.lang.Throwable -> La3
        Lbb:
            r1.b(r3)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n31.s(java.lang.Object):java.lang.Object");
    }
}
