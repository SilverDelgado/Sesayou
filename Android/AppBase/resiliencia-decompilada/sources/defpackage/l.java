package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public byte k;
    public final /* synthetic */ long l;
    public Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f42 f42Var, long j, k42 k42Var, e42 e42Var, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 1;
        this.m = f42Var;
        this.l = j;
        this.n = k42Var;
        this.o = e42Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        rw rwVar = (rw) obj;
        gv gvVar = (gv) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((l) p(gvVar, rwVar)).s(nc2Var);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.o;
        Object obj3 = this.n;
        switch (b) {
            case 0:
                return new l(obj3, this.l, (f21) obj2, gvVar, (byte) 0);
            case 1:
                return new l((f42) this.m, this.l, (k42) obj3, (e42) obj2, gvVar);
            default:
                return new l(obj3, this.l, (f21) obj2, gvVar, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004f, code lost:
    
        if (r9.a(r0, r12) == r5) goto L24;
     */
    @Override // defpackage.vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l.s(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(Object obj, long j, f21 f21Var, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.n = obj;
        this.l = j;
        this.o = f21Var;
    }
}
