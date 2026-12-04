package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class eh0 extends ch0 {
    public final ii0 i;
    public long j;
    public boolean k;
    public final /* synthetic */ ih0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eh0(ih0 ih0Var, ii0 ii0Var) {
        super(ih0Var);
        ii0Var.getClass();
        this.l = ih0Var;
        this.i = ii0Var;
        this.j = -1L;
        this.k = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zP;
        if (this.g) {
            return;
        }
        if (this.k) {
            byte[] bArr = cd2.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                zP = cd2.p(this, 100);
            } catch (IOException unused) {
                zP = false;
            }
            if (!zP) {
                this.l.b.k();
                b();
            }
        }
        this.g = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (r7.k == false) goto L25;
     */
    @Override // defpackage.ch0, defpackage.zy1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long x(defpackage.ek r8, long r9) throws java.io.IOException {
        /*
            r7 = this;
            ih0 r9 = r7.l
            mk r10 = r9.c
            r8.getClass()
            boolean r0 = r7.g
            r1 = 0
            if (r0 != 0) goto Lc2
            boolean r0 = r7.k
            r3 = -1
            if (r0 != 0) goto L14
            goto L74
        L14:
            long r5 = r7.j
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 == 0) goto L1e
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L75
        L1e:
            java.lang.String r0 = "expected chunk size and optional extensions but was \""
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L27
            r10.n()
        L27:
            long r5 = r10.R()     // Catch: java.lang.NumberFormatException -> Lb7
            r7.j = r5     // Catch: java.lang.NumberFormatException -> Lb7
            java.lang.String r10 = r10.n()     // Catch: java.lang.NumberFormatException -> Lb7
            java.lang.CharSequence r10 = defpackage.p02.W(r10)     // Catch: java.lang.NumberFormatException -> Lb7
            java.lang.String r10 = r10.toString()     // Catch: java.lang.NumberFormatException -> Lb7
            long r5 = r7.j     // Catch: java.lang.NumberFormatException -> Lb7
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 < 0) goto L9b
            int r5 = r10.length()     // Catch: java.lang.NumberFormatException -> Lb7
            if (r5 <= 0) goto L4d
            java.lang.String r5 = ";"
            boolean r5 = r10.startsWith(r5)     // Catch: java.lang.NumberFormatException -> Lb7
            if (r5 == 0) goto L9b
        L4d:
            long r5 = r7.j
            int r10 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r10 != 0) goto L70
            r10 = 0
            r7.k = r10
            hg0 r10 = r9.f
            gg0 r10 = r10.c()
            r9.g = r10
            i81 r10 = r9.a
            r10.getClass()
            gg0 r10 = r9.g
            r10.getClass()
            ii0 r0 = r7.i
            defpackage.di0.b(r0, r10)
            r7.b()
        L70:
            boolean r10 = r7.k
            if (r10 != 0) goto L75
        L74:
            return r3
        L75:
            long r0 = r7.j
            r5 = 8192(0x2000, double:4.0474E-320)
            long r0 = java.lang.Math.min(r5, r0)
            long r0 = super.x(r8, r0)
            int r8 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r8 == 0) goto L8b
            long r8 = r7.j
            long r8 = r8 - r0
            r7.j = r8
            return r0
        L8b:
            zk1 r8 = r9.b
            r8.k()
            java.net.ProtocolException r8 = new java.net.ProtocolException
            java.lang.String r9 = "unexpected end of stream"
            r8.<init>(r9)
            r7.b()
            throw r8
        L9b:
            java.net.ProtocolException r8 = new java.net.ProtocolException     // Catch: java.lang.NumberFormatException -> Lb7
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> Lb7
            r9.<init>(r0)     // Catch: java.lang.NumberFormatException -> Lb7
            long r0 = r7.j     // Catch: java.lang.NumberFormatException -> Lb7
            r9.append(r0)     // Catch: java.lang.NumberFormatException -> Lb7
            r9.append(r10)     // Catch: java.lang.NumberFormatException -> Lb7
            r7 = 34
            r9.append(r7)     // Catch: java.lang.NumberFormatException -> Lb7
            java.lang.String r7 = r9.toString()     // Catch: java.lang.NumberFormatException -> Lb7
            r8.<init>(r7)     // Catch: java.lang.NumberFormatException -> Lb7
            throw r8     // Catch: java.lang.NumberFormatException -> Lb7
        Lb7:
            r7 = move-exception
            java.net.ProtocolException r8 = new java.net.ProtocolException
            java.lang.String r7 = r7.getMessage()
            r8.<init>(r7)
            throw r8
        Lc2:
            java.lang.String r7 = "closed"
            defpackage.dk.t(r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eh0.x(ek, long):long");
    }
}
