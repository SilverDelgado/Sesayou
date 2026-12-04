package defpackage;

import java.io.EOFException;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z11 extends xm1 {
    public static final iz0 e;
    public static final iz0 f;
    public static final byte[] g;
    public static final byte[] h;
    public static final byte[] i;
    public final el a;
    public final List b;
    public final iz0 c;
    public long d;

    static {
        Pattern pattern = iz0.d;
        e = qk.B("multipart/mixed");
        qk.B("multipart/alternative");
        qk.B("multipart/digest");
        qk.B("multipart/parallel");
        f = qk.B("multipart/form-data");
        g = new byte[]{58, 32};
        h = new byte[]{13, 10};
        i = new byte[]{45, 45};
    }

    public z11(el elVar, iz0 iz0Var, List list) {
        iz0Var.getClass();
        this.a = elVar;
        this.b = list;
        Pattern pattern = iz0.d;
        this.c = qk.B(iz0Var + "; boundary=" + elVar.h());
        this.d = -1L;
    }

    @Override // defpackage.xm1
    public final long a() throws EOFException {
        long j = this.d;
        if (j != -1) {
            return j;
        }
        long jD = d(null, true);
        this.d = jD;
        return jD;
    }

    @Override // defpackage.xm1
    public final iz0 b() {
        return this.c;
    }

    @Override // defpackage.xm1
    public final void c(lk lkVar) throws EOFException {
        d(lkVar, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d(lk lkVar, boolean z) throws EOFException {
        ek ekVar;
        lk ekVar2;
        if (z) {
            ekVar2 = new ek();
            ekVar = ekVar2;
        } else {
            ekVar = 0;
            ekVar2 = lkVar;
        }
        List list = this.b;
        int size = list.size();
        long j = 0;
        int i2 = 0;
        while (true) {
            el elVar = this.a;
            byte[] bArr = i;
            byte[] bArr2 = h;
            if (i2 >= size) {
                ekVar2.getClass();
                ekVar2.write(bArr);
                ekVar2.P(elVar);
                ekVar2.write(bArr);
                ekVar2.write(bArr2);
                if (!z) {
                    return j;
                }
                ekVar.getClass();
                long j2 = j + ekVar.g;
                ekVar.p();
                return j2;
            }
            y11 y11Var = (y11) list.get(i2);
            gg0 gg0Var = y11Var.a;
            xm1 xm1Var = y11Var.b;
            ekVar2.getClass();
            ekVar2.write(bArr);
            ekVar2.P(elVar);
            ekVar2.write(bArr2);
            int size2 = gg0Var.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ekVar2.M(gg0Var.b(i3)).write(g).M(gg0Var.d(i3)).write(bArr2);
            }
            iz0 iz0VarB = xm1Var.b();
            if (iz0VarB != null) {
                ekVar2.M("Content-Type: ").M(iz0VarB.a).write(bArr2);
            }
            long jA = xm1Var.a();
            if (jA != -1) {
                ekVar2.M("Content-Length: ").N(jA).write(bArr2);
            } else if (z) {
                ekVar.getClass();
                ekVar.p();
                return -1L;
            }
            ekVar2.write(bArr2);
            if (z) {
                j += jA;
            } else {
                xm1Var.c(ekVar2);
            }
            ekVar2.write(bArr2);
            i2++;
        }
    }
}
