package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j11 extends qn1 implements od0 {
    public Object h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ v8 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j11(v8 v8Var, gv gvVar) {
        super(2, gvVar);
        this.k = v8Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((j11) p((gv) obj2, (ov1) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        j11 j11Var = new j11(this.k, gvVar);
        j11Var.j = obj;
        return j11Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028  */
    /* JADX WARN: Code duplicated, block: B:13:0x0034  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0034 -> B:14:0x0035). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:13:0x0034
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.vg
    public final java.lang.Object s(java.lang.Object r5) {
        /*
            r4 = this;
            boolean r0 = r4.i
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L18
            if (r0 != r2) goto L12
            java.lang.Object r0 = r4.h
            java.lang.Object r3 = r4.j
            ov1 r3 = (defpackage.ov1) r3
            defpackage.oa1.s(r5)
            goto L35
        L12:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r4)
            return r1
        L18:
            defpackage.oa1.s(r5)
            java.lang.Object r5 = r4.j
            ov1 r5 = (defpackage.ov1) r5
            r3 = r5
        L20:
            v8 r5 = r4.k
            java.lang.Object r5 = r5.a()
            if (r5 == 0) goto L34
            r4.j = r3
            r4.h = r5
            r4.i = r2
            r3.b(r5, r4)
            sw r4 = defpackage.sw.f
            return r4
        L34:
            r0 = r1
        L35:
            if (r0 != 0) goto L20
            nc2 r4 = defpackage.nc2.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j11.s(java.lang.Object):java.lang.Object");
    }
}
