package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class my1 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public byte k;
    public Object l;
    public Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ my1(Object obj, Object obj2, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.m = obj;
        this.n = obj2;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                return ((my1) p((gv) obj2, (nj1) obj)).s(nc2Var);
            case 1:
                return ((my1) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 2:
                return ((my1) p((gv) obj2, (rw) obj)).s(nc2Var);
            default:
                return ((my1) p((gv) obj2, (e92) obj)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                my1 my1Var = new my1((iw) this.m, (r80) obj2, gvVar, (byte) 0);
                my1Var.l = obj;
                return my1Var;
            case 1:
                my1 my1Var2 = new my1((mn0) this.m, (od0) obj2, gvVar, (byte) 1);
                my1Var2.l = obj;
                return my1Var2;
            case 2:
                return new my1((q42) this.m, (k42) obj2, gvVar, (byte) 2);
            default:
                my1 my1Var3 = new my1((oa2) obj2, gvVar);
                my1Var3.l = obj;
                return my1Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:97:0x013a  */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0194, code lost:
    
        if (r3.g(r2, r20) == r0) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01d4, code lost:
    
        if (r0.c(r2, r20) == r4) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01e5, code lost:
    
        if (defpackage.wi2.G(r2, r5, r20) == r4) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x013f, code lost:
    
        if (r2 == r5) goto L105;
     */
    @Override // defpackage.vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.Object r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.my1.s(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my1(oa2 oa2Var, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 3;
        this.n = oa2Var;
    }
}
