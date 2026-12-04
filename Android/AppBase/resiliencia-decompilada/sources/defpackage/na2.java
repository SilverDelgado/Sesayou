package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class na2 extends m22 implements od0 {
    public q71[] j;
    public oa2 k;
    public e92 l;
    public int m;
    public int n;
    public int o;
    public byte p;
    public final /* synthetic */ q71[] q;
    public final /* synthetic */ oa2 r;
    public final /* synthetic */ e92 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na2(q71[] q71VarArr, oa2 oa2Var, e92 e92Var, gv gvVar) {
        super(2, gvVar);
        this.q = q71VarArr;
        this.r = oa2Var;
        this.s = e92Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((na2) p((gv) obj2, (nd1) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new na2(this.q, this.r, this.s, gvVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0031  */
    /* JADX WARN: Code duplicated, block: B:13:0x003b  */
    /* JADX WARN: Code duplicated, block: B:15:0x003f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:16:0x0041  */
    /* JADX WARN: Code duplicated, block: B:19:0x0056  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0072 -> B:27:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.vg
    public final java.lang.Object s(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.p
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L21
            if (r0 == r3) goto Lb
            if (r0 != r2) goto L1b
        Lb:
            int r0 = r11.o
            int r4 = r11.n
            int r5 = r11.m
            e92 r6 = r11.l
            oa2 r7 = r11.k
            q71[] r8 = r11.j
            defpackage.oa1.s(r12)
            goto L57
        L1b:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r11)
            return r1
        L21:
            defpackage.oa1.s(r12)
            q71[] r12 = r11.q
            int r0 = r12.length
            r4 = 0
            oa2 r5 = r11.r
            e92 r6 = r11.s
            r8 = r12
            r12 = r4
            r7 = r5
        L2f:
            if (r4 >= r0) goto L75
            r5 = r8[r4]
            int r9 = r12 + 1
            int r5 = r5.ordinal()
            if (r5 == 0) goto L72
            sw r10 = defpackage.sw.f
            if (r5 == r3) goto L5d
            if (r5 != r2) goto L59
            r11.j = r8
            r11.k = r7
            r11.l = r6
            r11.m = r9
            r11.n = r4
            r11.o = r0
            r11.p = r2
            java.lang.Object r12 = r7.d(r6, r12, r11)
            if (r12 != r10) goto L56
            goto L71
        L56:
            r5 = r9
        L57:
            r12 = r5
            goto L73
        L59:
            defpackage.dk.n()
            return r1
        L5d:
            r11.j = r8
            r11.k = r7
            r11.l = r6
            r11.m = r9
            r11.n = r4
            r11.o = r0
            r11.p = r3
            java.lang.Object r12 = r7.c(r6, r12, r11)
            if (r12 != r10) goto L56
        L71:
            return r10
        L72:
            r12 = r9
        L73:
            int r4 = r4 + r3
            goto L2f
        L75:
            nc2 r11 = defpackage.nc2.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.na2.s(java.lang.Object):java.lang.Object");
    }
}
