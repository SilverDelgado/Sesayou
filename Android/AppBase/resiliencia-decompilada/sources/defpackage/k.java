package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public Object l;
    public Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Object obj, Object obj2, Object obj3, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                return ((k) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 1:
                return ((k) p((gv) obj2, (nj1) obj)).s(nc2Var);
            case 2:
                return ((k) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 3:
                return ((k) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 4:
                return ((k) p((gv) obj2, (wr1) obj)).s(nc2Var);
            case 5:
                return ((k) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 6:
                return ((k) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 7:
                return ((k) p((gv) obj2, (rw) obj)).s(nc2Var);
            case EstadoUi.Error.$stable /* 8 */:
                return ((k) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 9:
                return ((k) p((gv) obj2, (rw) obj)).s(nc2Var);
            case 10:
                return ((k) p((gv) obj2, (ss1) obj)).s(nc2Var);
            case 11:
                return ((k) p((gv) obj2, (wr1) obj)).s(nc2Var);
            case 12:
                return ((k) p((gv) obj2, (rw) obj)).s(nc2Var);
            default:
                return ((k) p((gv) obj2, (rw) obj)).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        Object obj2 = this.n;
        switch (b) {
            case 0:
                return new k((f21) this.l, (xi1) this.m, (t10) obj2, gvVar, (byte) 0);
            case 1:
                k kVar = new k((r92) this.m, (d31) obj2, gvVar, (byte) 1);
                kVar.l = obj;
                return kVar;
            case 2:
                return new k((sj) this.l, (s61) this.m, (s4) obj2, gvVar, (byte) 2);
            case 3:
                k kVar2 = new k((s80) this.m, (ym) obj2, gvVar, (byte) 3);
                kVar2.l = obj;
                return kVar2;
            case 4:
                k kVar3 = new k((wy) this.m, (od0) obj2, gvVar, (byte) 4);
                kVar3.l = obj;
                return kVar3;
            case 5:
                return new k((wy) this.l, (i31) this.m, (od0) obj2, gvVar, (byte) 5);
            case 6:
                return new k((f21) this.l, (im0) this.m, (t10) obj2, gvVar, (byte) 6);
            case 7:
                return new k((ik) obj2, gvVar, (byte) 7);
            case EstadoUi.Error.$stable /* 8 */:
                return new k((yl1) this.m, (rh1) obj2, gvVar, (byte) 8);
            case 9:
                k kVar4 = new k((kl1) this.m, (ca) obj2, gvVar, (byte) 9);
                kVar4.l = obj;
                return kVar4;
            case 10:
                k kVar5 = new k((m7) this.m, (us1) obj2, gvVar, (byte) 10);
                kVar5.l = obj;
                return kVar5;
            case 11:
                k kVar6 = new k((us1) this.m, (od0) obj2, gvVar, (byte) 11);
                kVar6.l = obj;
                return kVar6;
            case 12:
                k kVar7 = new k((wz1) this.m, (la) obj2, gvVar, (byte) 12);
                kVar7.l = obj;
                return kVar7;
            default:
                return new k((rt1) obj2, gvVar, (byte) 13);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x018c */
    /* JADX WARN: Code duplicated, block: B:210:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:243:0x01c6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b8 A[Catch: all -> 0x018c, TryCatch #4 {, blocks: (B:75:0x0187, B:85:0x01b0, B:87:0x01b8, B:88:0x01c5, B:95:0x01d5, B:82:0x01a2, B:97:0x01d8, B:100:0x01de, B:101:0x01df, B:81:0x019d, B:89:0x01c6, B:91:0x01cc), top: B:245:0x017b, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01cc A[Catch: all -> 0x01dc, TRY_LEAVE, TryCatch #3 {all -> 0x01dc, blocks: (B:89:0x01c6, B:91:0x01cc), top: B:243:0x01c6, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01d8 A[Catch: all -> 0x018c, TryCatch #4 {, blocks: (B:75:0x0187, B:85:0x01b0, B:87:0x01b8, B:88:0x01c5, B:95:0x01d5, B:82:0x01a2, B:97:0x01d8, B:100:0x01de, B:101:0x01df, B:81:0x019d, B:89:0x01c6, B:91:0x01cc), top: B:245:0x017b, inners: #3 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:91:0x01cc, B:94:0x01d4], limit reached: 274 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v13, types: [um] */
    /* JADX WARN: Type inference failed for: r3v15, types: [ik] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17, types: [um] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r5v12, types: [oj1, w] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x01ac -> B:85:0x01b0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at java.base/java.util.HashMap.hash(Unknown Source)
        	at java.base/java.util.HashMap.put(Unknown Source)
        	at java.base/java.util.HashSet.add(Unknown Source)
        	at jadx.core.dex.visitors.regions.maker.SynchronizedRegionMaker.traverseMonitorExits(SynchronizedRegionMaker.java:97)
        	at jadx.core.dex.visitors.regions.maker.SynchronizedRegionMaker.traverseMonitorExits(SynchronizedRegionMaker.java:109)
        */
    @Override // defpackage.vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 1164
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k.s(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Object obj, Object obj2, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.m = obj;
        this.n = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Object obj, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.n = obj;
    }
}
