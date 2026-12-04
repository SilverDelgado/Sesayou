package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ma extends m22 implements od0 {
    public hk j;
    public boolean k;
    public /* synthetic */ Object l;
    public final /* synthetic */ um m;
    public final /* synthetic */ la n;
    public final /* synthetic */ d31 o;
    public final /* synthetic */ d31 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma(um umVar, la laVar, d31 d31Var, d31 d31Var2, gv gvVar) {
        super(2, gvVar);
        this.m = umVar;
        this.n = laVar;
        this.o = d31Var;
        this.p = d31Var2;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((ma) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        ma maVar = new ma(this.m, this.n, this.o, this.p, gvVar);
        maVar.l = obj;
        return maVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0034 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0032 -> B:12:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x003d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.vg
    public final java.lang.Object s(java.lang.Object r14) {
        /*
            r13 = this;
            boolean r0 = r13.k
            r1 = 0
            um r2 = r13.m
            r3 = 1
            if (r0 == 0) goto L1a
            if (r0 != r3) goto L14
            hk r0 = r13.j
            java.lang.Object r4 = r13.l
            rw r4 = (defpackage.rw) r4
            defpackage.oa1.s(r14)
            goto L35
        L14:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r13)
            return r1
        L1a:
            defpackage.oa1.s(r14)
            java.lang.Object r14 = r13.l
            rw r14 = (defpackage.rw) r14
            hk r0 = r2.iterator()
            r4 = r14
        L26:
            r13.l = r4
            r13.j = r0
            r13.k = r3
            java.lang.Object r14 = r0.b(r13)
            sw r5 = defpackage.sw.f
            if (r14 != r5) goto L35
            return r5
        L35:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto L62
            java.lang.Object r14 = r0.c()
            java.lang.Object r5 = r2.g()
            boolean r6 = r5 instanceof defpackage.an
            if (r6 != 0) goto L4a
            goto L4b
        L4a:
            r5 = r1
        L4b:
            if (r5 != 0) goto L4f
            r7 = r14
            goto L50
        L4f:
            r7 = r5
        L50:
            m7 r6 = new m7
            r11 = 0
            r12 = 1
            la r8 = r13.n
            d31 r9 = r13.o
            d31 r10 = r13.p
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r14 = 3
            defpackage.wi2.v(r4, r1, r6, r14)
            goto L26
        L62:
            nc2 r13 = defpackage.nc2.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma.s(java.lang.Object):java.lang.Object");
    }
}
