package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class cb0 extends qn1 implements od0 {
    public final /* synthetic */ byte h = 0;
    public byte i;
    public /* synthetic */ Object j;
    public Object k;
    public final /* synthetic */ Object l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb0(iw iwVar, od0 od0Var, gv gvVar) {
        super(2, gvVar);
        this.k = iwVar;
        this.l = od0Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.h;
        nc2 nc2Var = nc2.a;
        s22 s22Var = (s22) obj;
        gv gvVar = (gv) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((cb0) p(gvVar, s22Var)).s(nc2Var);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.h;
        Object obj2 = this.l;
        switch (b) {
            case 0:
                cb0 cb0Var = new cb0((iw) this.k, (od0) obj2, gvVar);
                cb0Var.j = obj;
                return cb0Var;
            default:
                cb0 cb0Var2 = new cb0((v42) obj2, gvVar);
                cb0Var2.j = obj;
                return cb0Var2;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:64|46|(2:49|50)|59|73) */
    /* JADX WARN: Code duplicated, block: B:49:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0043, code lost:
    
        if (r15 == r4) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        if (r15 == r4) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00db, code lost:
    
        if (defpackage.vy0.c(r2, r9, r14) == r4) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00de, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00df, code lost:
    
        r2 = r15;
        r15 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f0, code lost:
    
        if (defpackage.vy0.c(r2, r9, r14) == r4) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005b -> B:18:0x005f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00db -> B:37:0x00ab). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x00f0 -> B:37:0x00ab). Please report as a decompilation issue!!! */
    @Override // defpackage.vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cb0.s(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb0(v42 v42Var, gv gvVar) {
        super(2, gvVar);
        this.l = v42Var;
    }
}
