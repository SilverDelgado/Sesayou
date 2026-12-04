package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yx0 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public byte k;
    public final /* synthetic */ o01 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yx0(o01 o01Var, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = o01Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        rw rwVar = (rw) obj;
        gv gvVar = (gv) obj2;
        switch (b) {
            case 0:
                ((yx0) p(gvVar, rwVar)).s(nc2Var);
                return sw.f;
            default:
                return ((yx0) p(gvVar, rwVar)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        o01 o01Var = this.l;
        switch (b) {
            case 0:
                return new yx0((zx0) o01Var, gvVar, (byte) 0);
            default:
                return new yx0((t22) o01Var, gvVar, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x005b -> B:24:0x004c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0077 -> B:35:0x007b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.vg
    public final java.lang.Object s(java.lang.Object r8) {
        /*
            r7 = this;
            byte r0 = r7.j
            r1 = 0
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            sw r3 = defpackage.sw.f
            r4 = 2
            o01 r5 = r7.l
            r6 = 1
            switch(r0) {
                case 0: goto L33;
                default: goto Le;
            }
        Le:
            t22 r5 = (defpackage.t22) r5
            byte r0 = r7.k
            if (r0 == 0) goto L21
            if (r0 == r6) goto L1d
            if (r0 != r4) goto L19
            goto L1d
        L19:
            defpackage.dk.t(r2)
            goto L32
        L1d:
            defpackage.oa1.s(r8)
            goto L30
        L21:
            defpackage.oa1.s(r8)
            androidx.compose.ui.input.pointer.PointerInputEventHandler r8 = r5.v
            r7.k = r4
            java.lang.Object r7 = r8.invoke(r5, r7)
            if (r7 != r3) goto L30
            r1 = r3
            goto L32
        L30:
            nc2 r1 = defpackage.nc2.a
        L32:
            return r1
        L33:
            zx0 r5 = (defpackage.zx0) r5
            byte r0 = r7.k
            if (r0 == 0) goto L49
            if (r0 == r6) goto L45
            if (r0 != r4) goto L41
            defpackage.oa1.s(r8)
            goto L7b
        L41:
            defpackage.dk.t(r2)
            goto L7a
        L45:
            defpackage.oa1.s(r8)
            goto L59
        L49:
            defpackage.oa1.s(r8)
        L4c:
            ik r8 = r5.J
            if (r8 == 0) goto L59
            r7.k = r6
            java.lang.Object r8 = r8.l(r7)
            if (r8 != r3) goto L59
            goto L79
        L59:
            yf1 r8 = r5.E
            if (r8 == 0) goto L4c
            au0 r8 = new au0
            r0 = 3
            r8.<init>(r0)
            r7.k = r4
            iw r0 = r7.g
            r0.getClass()
            ca r0 = defpackage.vy0.x(r0)
            te0 r1 = new te0
            r1.<init>(r8, r6)
            java.lang.Object r8 = r0.a(r7, r1)
            if (r8 != r3) goto L7b
        L79:
            r1 = r3
        L7a:
            return r1
        L7b:
            yf1 r8 = r5.E
            if (r8 == 0) goto L4c
            ag1 r8 = (defpackage.ag1) r8
            r8.d()
            goto L4c
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yx0.s(java.lang.Object):java.lang.Object");
    }
}
