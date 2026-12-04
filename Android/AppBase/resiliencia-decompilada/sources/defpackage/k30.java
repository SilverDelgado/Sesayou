package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k30 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public byte k;
    public Object l;
    public Object m;
    public /* synthetic */ Object n;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k30(vz1 vz1Var, r80 r80Var, zz1 zz1Var, Float f, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 1;
        this.l = vz1Var;
        this.m = r80Var;
        this.n = zz1Var;
        this.o = f;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) throws Throwable {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        rw rwVar = (rw) obj;
        gv gvVar = (gv) obj2;
        switch (b) {
            case 0:
                return ((k30) p(gvVar, rwVar)).s(nc2Var);
            case 1:
                return ((k30) p(gvVar, rwVar)).s(nc2Var);
            case 2:
                ((k30) p(gvVar, rwVar)).s(nc2Var);
                return sw.f;
            case 3:
                return ((k30) p(gvVar, rwVar)).s(nc2Var);
            case 4:
                return ((k30) p(gvVar, rwVar)).s(nc2Var);
            default:
                return ((k30) p(gvVar, rwVar)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.o;
        switch (b) {
            case 0:
                k30 k30Var = new k30((ms1) obj2, gvVar);
                k30Var.n = obj;
                return k30Var;
            case 1:
                return new k30((vz1) this.l, (r80) this.m, (zz1) this.n, (Float) obj2, gvVar);
            case 2:
                k30 k30Var2 = new k30((d31) this.m, (ak0) obj2, gvVar);
                k30Var2.n = obj;
                return k30Var2;
            case 3:
                k30 k30Var3 = new k30(this.l, this.m, obj2, gvVar, (byte) 3);
                k30Var3.n = obj;
                return k30Var3;
            case 4:
                return new k30((mg1) this.n, (od0) obj2, gvVar);
            default:
                k30 k30Var4 = new k30(this.l, this.m, obj2, gvVar, (byte) 5);
                k30Var4.n = obj;
                return k30Var4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:181:0x0388 A[PHI: r0 r2
  0x0388: PHI (r0v5 yl1) = (r0v13 yl1), (r0v30 yl1) binds: [B:206:0x0417, B:180:0x0385] A[DONT_GENERATE, DONT_INLINE]
  0x0388: PHI (r2v3 ??) = (r2v5 ??), (r2v20 ??) binds: [B:206:0x0417, B:180:0x0385] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:188:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:190:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:193:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:198:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:201:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:205:0x0416  */
    /* JADX WARN: Code duplicated, block: B:215:0x0433 A[Catch: CancellationException -> 0x0431, TryCatch #1 {CancellationException -> 0x0431, blocks: (B:208:0x041a, B:210:0x0420, B:215:0x0433, B:217:0x0437), top: B:228:0x041a }] */
    /* JADX WARN: Code duplicated, block: B:217:0x0437 A[Catch: CancellationException -> 0x0431, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x0431, blocks: (B:208:0x041a, B:210:0x0420, B:215:0x0433, B:217:0x0437), top: B:228:0x041a }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v114 */
    /* JADX WARN: Type inference failed for: r0v115 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v37, types: [rw] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v24, types: [q31] */
    /* JADX WARN: Type inference failed for: r1v27, types: [q31] */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v20, types: [rw] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object, rw] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0228 -> B:112:0x024d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x024a -> B:112:0x024d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:211:0x042c -> B:213:0x042f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:216:0x0435 -> B:213:0x042f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x0442 -> B:213:0x042f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:221:0x044f -> B:178:0x037a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:223:0x0453 -> B:186:0x03b7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.vg
    public final java.lang.Object s(java.lang.Object r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1144
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k30.s(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k30(mg1 mg1Var, od0 od0Var, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 4;
        this.n = mg1Var;
        this.o = od0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k30(ms1 ms1Var, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 0;
        this.o = ms1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k30(d31 d31Var, ak0 ak0Var, gv gvVar) {
        super(2, gvVar);
        this.j = (byte) 2;
        this.m = d31Var;
        this.o = ak0Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k30(Object obj, Object obj2, Object obj3, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = obj;
        this.m = obj2;
        this.o = obj3;
    }
}
