package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yc2 {
    public static final ob f = new ob(0.0f);
    public final vd2 a;
    public long b = Long.MIN_VALUE;
    public ob c = f;
    public boolean d;
    public float e;

    public yc2(mb mbVar) {
        this.a = mbVar.a(d91.s);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007e A[Catch: all -> 0x003a, PHI: r0 r2 r3 r13
  0x007e: PHI (r0v16 kd0) = (r0v9 kd0), (r0v17 kd0) binds: [B:29:0x0076, B:37:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r2v5 zc0) = (r2v3 zc0), (r2v6 zc0) binds: [B:29:0x0076, B:37:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r3v4 xc2) = (r3v2 xc2), (r3v5 xc2) binds: [B:29:0x0076, B:37:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r13v1 float) = (r13v0 float), (r13v2 float) binds: [B:29:0x0076, B:37:0x00ae] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d6, B:20:0x004b, B:36:0x00a9, B:30:0x007e, B:33:0x008c, B:38:0x00b0, B:41:0x00bb), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:33:0x008c A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d6, B:20:0x004b, B:36:0x00a9, B:30:0x007e, B:33:0x008c, B:38:0x00b0, B:41:0x00bb), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9 A[Catch: all -> 0x003a, PHI: r0 r2 r3 r13
  0x00a9: PHI (r0v17 kd0) = (r0v16 kd0), (r0v20 kd0) binds: [B:34:0x00a6, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r2v6 zc0) = (r2v5 zc0), (r2v8 zc0) binds: [B:34:0x00a6, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r3v5 xc2) = (r3v4 xc2), (r3v7 xc2) binds: [B:34:0x00a6, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
  0x00a9: PHI (r13v2 float) = (r13v1 float), (r13v4 float) binds: [B:34:0x00a6, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d6, B:20:0x004b, B:36:0x00a9, B:30:0x007e, B:33:0x008c, B:38:0x00b0, B:41:0x00bb), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0 A[Catch: all -> 0x003a, PHI: r0 r2 r3
  0x00b0: PHI (r0v12 kd0) = (r0v16 kd0), (r0v17 kd0) binds: [B:32:0x008b, B:37:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r2v4 zc0) = (r2v5 zc0), (r2v6 zc0) binds: [B:32:0x008b, B:37:0x00ae] A[DONT_GENERATE, DONT_INLINE]
  0x00b0: PHI (r3v3 xc2) = (r3v4 xc2), (r3v5 xc2) binds: [B:32:0x008b, B:37:0x00ae] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d6, B:20:0x004b, B:36:0x00a9, B:30:0x007e, B:33:0x008c, B:38:0x00b0, B:41:0x00bb), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bb A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:13:0x0035, B:44:0x00d6, B:20:0x004b, B:36:0x00a9, B:30:0x007e, B:33:0x008c, B:38:0x00b0, B:41:0x00bb), top: B:49:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a6 -> B:36:0x00a9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.ia r17, defpackage.kg r18, defpackage.hv r19) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc2.a(ia, kg, hv):java.lang.Object");
    }
}
