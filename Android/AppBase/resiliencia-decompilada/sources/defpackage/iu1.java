package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class iu1 extends qn1 implements od0 {
    public boolean h;
    public /* synthetic */ Object i;
    public final /* synthetic */ kd0 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iu1(gv gvVar, kd0 kd0Var) {
        super(2, gvVar);
        this.j = kd0Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        ((iu1) p((gv) obj2, (s22) obj)).s(nc2.a);
        return sw.f;
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        iu1 iu1Var = new iu1(gvVar, this.j);
        iu1Var.i = obj;
        return iu1Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:12:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.vg
    public final java.lang.Object s(java.lang.Object r4) {
        /*
            r3 = this;
            boolean r0 = r3.h
            r1 = 1
            if (r0 == 0) goto L16
            if (r0 != r1) goto Lf
            java.lang.Object r0 = r3.i
            s22 r0 = (defpackage.s22) r0
            defpackage.oa1.s(r4)
            goto L2d
        Lf:
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r3)
            r3 = 0
            return r3
        L16:
            defpackage.oa1.s(r4)
            java.lang.Object r4 = r3.i
            s22 r4 = (defpackage.s22) r4
            r0 = r4
        L1e:
            r3.i = r0
            r3.h = r1
            yg1 r4 = defpackage.yg1.f
            java.lang.Object r4 = r0.a(r4, r3)
            sw r2 = defpackage.sw.f
            if (r4 != r2) goto L2d
            return r2
        L2d:
            xg1 r4 = (defpackage.xg1) r4
            boolean r4 = defpackage.na1.m(r4)
            r4 = r4 ^ r1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            kd0 r2 = r3.j
            r2.k(r4)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.iu1.s(java.lang.Object):java.lang.Object");
    }
}
