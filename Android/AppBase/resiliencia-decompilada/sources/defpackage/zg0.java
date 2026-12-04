package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zg0 {
    public final sk1 c;
    public int f;
    public int g;
    public int a = 4096;
    public final ArrayList b = new ArrayList();
    public dg0[] d = new dg0[8];
    public int e = 7;

    public zg0(vh0 vh0Var) {
        this.c = new sk1(vh0Var);
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.d.length;
            while (true) {
                length--;
                i2 = this.e;
                if (length < i2 || i <= 0) {
                    break;
                }
                dg0 dg0Var = this.d[length];
                dg0Var.getClass();
                int i4 = dg0Var.c;
                i -= i4;
                this.g -= i4;
                this.f--;
                i3++;
            }
            dg0[] dg0VarArr = this.d;
            int i5 = i2 + 1;
            System.arraycopy(dg0VarArr, i5, dg0VarArr, i5 + i3, this.f);
            this.e += i3;
        }
        return i3;
    }

    public final el b(int i) throws IOException {
        if (i >= 0) {
            dg0[] dg0VarArr = bh0.a;
            if (i <= dg0VarArr.length - 1) {
                return dg0VarArr[i].a;
            }
        }
        int length = this.e + 1 + (i - bh0.a.length);
        if (length >= 0) {
            dg0[] dg0VarArr2 = this.d;
            if (length < dg0VarArr2.length) {
                dg0 dg0Var = dg0VarArr2[length];
                dg0Var.getClass();
                return dg0Var.a;
            }
        }
        throw new IOException("Header index too large " + (i + 1));
    }

    public final void c(dg0 dg0Var) {
        this.b.add(dg0Var);
        int i = dg0Var.c;
        int i2 = this.a;
        if (i > i2) {
            dg0[] dg0VarArr = this.d;
            kf.g0(dg0VarArr, 0, dg0VarArr.length);
            this.e = this.d.length - 1;
            this.f = 0;
            this.g = 0;
            return;
        }
        a((this.g + i) - i2);
        int i3 = this.f + 1;
        dg0[] dg0VarArr2 = this.d;
        if (i3 > dg0VarArr2.length) {
            dg0[] dg0VarArr3 = new dg0[dg0VarArr2.length * 2];
            System.arraycopy(dg0VarArr2, 0, dg0VarArr3, dg0VarArr2.length, dg0VarArr2.length);
            this.e = this.d.length - 1;
            this.d = dg0VarArr3;
            dg0VarArr2 = dg0VarArr3;
        }
        int i4 = this.e;
        this.e = i4 - 1;
        dg0VarArr2[i4] = dg0Var;
        this.f++;
        this.g += i;
    }

    public final el d() {
        sk1 sk1Var = this.c;
        byte b = sk1Var.readByte();
        byte[] bArr = cd2.a;
        int i = b & 255;
        int i2 = 0;
        boolean z = (b & 128) == 128;
        long jE = e(i, 127);
        if (!z) {
            return sk1Var.j(jE);
        }
        ek ekVar = new ek();
        ji0 ji0Var = ki0.c;
        ji0 ji0Var2 = ji0Var;
        int i3 = 0;
        for (long j = 0; j < jE; j++) {
            byte b2 = sk1Var.readByte();
            byte[] bArr2 = cd2.a;
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                ji0[] ji0VarArr = (ji0[]) ji0Var2.h;
                ji0VarArr.getClass();
                ji0Var2 = ji0VarArr[(i2 >>> (i3 - 8)) & 255];
                ji0Var2.getClass();
                if (((ji0[]) ji0Var2.h) == null) {
                    ekVar.W(ji0Var2.f);
                    i3 -= ji0Var2.g;
                    ji0Var2 = ji0Var;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            ji0[] ji0VarArr2 = (ji0[]) ji0Var2.h;
            ji0VarArr2.getClass();
            ji0 ji0Var3 = ji0VarArr2[(i2 << (8 - i3)) & 255];
            ji0Var3.getClass();
            int i4 = ji0Var3.g;
            if (((ji0[]) ji0Var3.h) != null || i4 > i3) {
                break;
            }
            ekVar.W(ji0Var3.f);
            i3 -= i4;
            ji0Var2 = ji0Var;
        }
        return ekVar.j(ekVar.g);
    }

    public final int e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte b = this.c.readByte();
            byte[] bArr = cd2.a;
            int i5 = b & 255;
            if ((b & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (b & 127) << i4;
            i4 += 7;
        }
    }
}
