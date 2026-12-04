package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ji2 extends m22 implements od0 {
    public hk j;
    public byte k;
    public /* synthetic */ Object l;
    public final /* synthetic */ ContentResolver m;
    public final /* synthetic */ Uri n;
    public final /* synthetic */ dx o;
    public final /* synthetic */ ik p;
    public final /* synthetic */ Context q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ji2(ContentResolver contentResolver, Uri uri, dx dxVar, ik ikVar, Context context, gv gvVar) {
        super(2, gvVar);
        this.m = contentResolver;
        this.n = uri;
        this.o = dxVar;
        this.p = ikVar;
        this.q = context;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((ji2) p((gv) obj2, (s80) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        ji2 ji2Var = new ji2(this.m, this.n, this.o, this.p, this.q, gvVar);
        ji2Var.l = obj;
        return ji2Var;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0043, B:22:0x0054, B:24:0x005c, B:14:0x002b, B:17:0x003c), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0081  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
    
        if (r6.n(r7, r10) == r5) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // defpackage.vg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(java.lang.Object r11) {
        /*
            r10 = this;
            byte r0 = r10.k
            r1 = 2
            r2 = 1
            dx r3 = r10.o
            android.content.ContentResolver r4 = r10.m
            sw r5 = defpackage.sw.f
            if (r0 == 0) goto L2f
            if (r0 == r2) goto L25
            if (r0 != r1) goto L1e
            hk r0 = r10.j
            java.lang.Object r6 = r10.l
            s80 r6 = (defpackage.s80) r6
            defpackage.oa1.s(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r0
            goto L43
        L1c:
            r10 = move-exception
            goto L87
        L1e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.dk.t(r10)
            r10 = 0
            return r10
        L25:
            hk r0 = r10.j
            java.lang.Object r6 = r10.l
            s80 r6 = (defpackage.s80) r6
            defpackage.oa1.s(r11)     // Catch: java.lang.Throwable -> L1c
            goto L54
        L2f:
            defpackage.oa1.s(r11)
            java.lang.Object r11 = r10.l
            s80 r11 = (defpackage.s80) r11
            android.net.Uri r0 = r10.n
            r6 = 0
            r4.registerContentObserver(r0, r6, r3)
            ik r0 = r10.p     // Catch: java.lang.Throwable -> L1c
            hk r6 = new hk     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L1c
        L43:
            r10.l = r11     // Catch: java.lang.Throwable -> L1c
            r10.j = r6     // Catch: java.lang.Throwable -> L1c
            r10.k = r2     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r0 = r6.b(r10)     // Catch: java.lang.Throwable -> L1c
            if (r0 != r5) goto L50
            goto L80
        L50:
            r9 = r6
            r6 = r11
            r11 = r0
            r0 = r9
        L54:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L81
            r0.c()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.q     // Catch: java.lang.Throwable -> L1c
            x21 r7 = defpackage.ki2.a     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.l = r6     // Catch: java.lang.Throwable -> L1c
            r10.j = r0     // Catch: java.lang.Throwable -> L1c
            r10.k = r1     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.n(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r5) goto L19
        L80:
            return r5
        L81:
            r4.unregisterContentObserver(r3)
            nc2 r10 = defpackage.nc2.a
            return r10
        L87:
            r4.unregisterContentObserver(r3)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ji2.s(java.lang.Object):java.lang.Object");
    }
}
