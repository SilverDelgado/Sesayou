package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class eb2 {
    public static final ThreadLocal d = new ThreadLocal();
    public final int a;
    public final a4 b;
    public volatile int c = 0;

    public eb2(a4 a4Var, int i) {
        this.b = a4Var;
        this.a = i;
    }

    public final int a(int i) {
        e01 e01VarB = b();
        int iA = e01VarB.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) e01VarB.i;
        int i2 = iA + e01VarB.f;
        return byteBuffer.getInt((i * 4) + byteBuffer.getInt(i2) + i2 + 4);
    }

    public final e01 b() {
        ThreadLocal threadLocal = d;
        e01 e01Var = (e01) threadLocal.get();
        if (e01Var == null) {
            e01Var = new e01();
            threadLocal.set(e01Var);
        }
        f01 f01Var = (f01) this.b.f;
        int iA = f01Var.a(6);
        if (iA != 0) {
            int i = iA + f01Var.f;
            int i2 = (this.a * 4) + ((ByteBuffer) f01Var.i).getInt(i) + i + 4;
            int i3 = ((ByteBuffer) f01Var.i).getInt(i2) + i2;
            ByteBuffer byteBuffer = (ByteBuffer) f01Var.i;
            e01Var.i = byteBuffer;
            if (byteBuffer != null) {
                e01Var.f = i3;
                int i4 = i3 - byteBuffer.getInt(i3);
                e01Var.g = i4;
                e01Var.h = ((ByteBuffer) e01Var.i).getShort(i4);
                return e01Var;
            }
            e01Var.f = 0;
            e01Var.g = 0;
            e01Var.h = 0;
        }
        return e01Var;
    }

    public final String toString() {
        int i;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        e01 e01VarB = b();
        int iA = e01VarB.a(4);
        sb.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) e01VarB.i).getInt(iA + e01VarB.f) : 0));
        sb.append(", codepoints:");
        e01 e01VarB2 = b();
        int iA2 = e01VarB2.a(16);
        if (iA2 != 0) {
            int i2 = iA2 + e01VarB2.f;
            i = ((ByteBuffer) e01VarB2.i).getInt(((ByteBuffer) e01VarB2.i).getInt(i2) + i2);
        } else {
            i = 0;
        }
        for (int i3 = 0; i3 < i; i3++) {
            sb.append(Integer.toHexString(a(i3)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
