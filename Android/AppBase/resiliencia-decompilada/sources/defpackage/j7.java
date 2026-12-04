package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j7 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public byte k;
    public /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j7(Object obj, Object obj2, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = obj;
        this.m = obj2;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) throws Throwable {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                return ((j7) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 1:
                ((j7) p((gv) obj2, (rw) obj)).s(nc2Var);
                return sw.f;
            case 2:
                return ((j7) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 3:
                return ((j7) p((gv) obj2, (rw) obj)).s(nc2Var);
            default:
                return ((j7) p((gv) obj2, (e92) obj)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new j7((n7) this.l, (sk0) obj2, gvVar, (byte) 0);
            case 1:
                return new j7((mn0) this.l, (ix) obj2, gvVar, (byte) 1);
            case 2:
                j7 j7Var = new j7((j00) obj2, gvVar, (byte) 2);
                j7Var.l = obj;
                return j7Var;
            case 3:
                return new j7((mn0) this.l, (wi1) obj2, gvVar, (byte) 3);
            default:
                j7 j7Var2 = new j7((oa2) obj2, gvVar, (byte) 4);
                j7Var2.l = obj;
                return j7Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0169  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x0100 -> B:53:0x00c4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:94:0x0175 -> B:96:0x0178). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:92:0x0169
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.vg
    public final java.lang.Object s(java.lang.Object r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j7.s(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j7(Object obj, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.m = obj;
    }
}
