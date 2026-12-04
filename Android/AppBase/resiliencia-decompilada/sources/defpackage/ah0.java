package defpackage;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ah0 {
    public final ek a;
    public boolean c;
    public int g;
    public int h;
    public int b = Integer.MAX_VALUE;
    public int d = 4096;
    public dg0[] e = new dg0[8];
    public int f = 7;

    public ah0(ek ekVar) {
        this.a = ekVar;
    }

    public final void a(int i) {
        int i2;
        if (i > 0) {
            int length = this.e.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.f;
                if (length < i2 || i <= 0) {
                    break;
                }
                dg0 dg0Var = this.e[length];
                dg0Var.getClass();
                i -= dg0Var.c;
                int i4 = this.h;
                dg0 dg0Var2 = this.e[length];
                dg0Var2.getClass();
                this.h = i4 - dg0Var2.c;
                this.g--;
                i3++;
                length--;
            }
            dg0[] dg0VarArr = this.e;
            int i5 = i2 + 1;
            System.arraycopy(dg0VarArr, i5, dg0VarArr, i5 + i3, this.g);
            dg0[] dg0VarArr2 = this.e;
            int i6 = this.f + 1;
            Arrays.fill(dg0VarArr2, i6, i6 + i3, (Object) null);
            this.f += i3;
        }
    }

    public final void b(dg0 dg0Var) {
        int i = dg0Var.c;
        int i2 = this.d;
        if (i > i2) {
            dg0[] dg0VarArr = this.e;
            kf.g0(dg0VarArr, 0, dg0VarArr.length);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
            return;
        }
        a((this.h + i) - i2);
        int i3 = this.g + 1;
        dg0[] dg0VarArr2 = this.e;
        if (i3 > dg0VarArr2.length) {
            dg0[] dg0VarArr3 = new dg0[dg0VarArr2.length * 2];
            System.arraycopy(dg0VarArr2, 0, dg0VarArr3, dg0VarArr2.length, dg0VarArr2.length);
            this.f = this.e.length - 1;
            this.e = dg0VarArr3;
            dg0VarArr2 = dg0VarArr3;
        }
        int i4 = this.f;
        this.f = i4 - 1;
        dg0VarArr2[i4] = dg0Var;
        this.g++;
        this.h += i;
    }

    public final void c(el elVar) throws EOFException {
        elVar.getClass();
        int[] iArr = ki0.a;
        int iA = elVar.a();
        long j = 0;
        long j2 = 0;
        for (int i = 0; i < iA; i++) {
            byte bD = elVar.d(i);
            byte[] bArr = cd2.a;
            j2 += (long) ki0.b[bD & 255];
        }
        int i2 = (int) ((j2 + 7) >> 3);
        int iA2 = elVar.a();
        ek ekVar = this.a;
        if (i2 >= iA2) {
            e(elVar.a(), 127, 0);
            elVar.i(ekVar, elVar.a());
            return;
        }
        ek ekVar2 = new ek();
        int[] iArr2 = ki0.a;
        int iA3 = elVar.a();
        int i3 = 0;
        for (int i4 = 0; i4 < iA3; i4++) {
            byte bD2 = elVar.d(i4);
            byte[] bArr2 = cd2.a;
            int i5 = bD2 & 255;
            int i6 = ki0.a[i5];
            byte b = ki0.b[i5];
            j = (j << b) | ((long) i6);
            i3 += b;
            while (i3 >= 8) {
                i3 -= 8;
                ekVar2.W((int) (j >> i3));
            }
        }
        if (i3 > 0) {
            ekVar2.W((int) ((j << (8 - i3)) | (255 >>> i3)));
        }
        el elVarJ = ekVar2.j(ekVar2.g);
        e(elVarJ.a(), 127, 128);
        elVarJ.i(ekVar, elVarJ.a());
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    public final void d(ArrayList arrayList) throws EOFException {
        int length;
        int length2;
        if (this.c) {
            int i = this.b;
            if (i < this.d) {
                e(i, 31, 32);
            }
            this.c = false;
            this.b = Integer.MAX_VALUE;
            e(this.d, 31, 32);
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            dg0 dg0Var = (dg0) arrayList.get(i2);
            el elVarG = dg0Var.a.g();
            el elVar = dg0Var.b;
            Integer num = (Integer) bh0.b.get(elVarG);
            if (num != null) {
                int iIntValue = num.intValue();
                length2 = iIntValue + 1;
                if (2 > length2 || length2 >= 8) {
                    length = length2;
                    length2 = -1;
                } else {
                    dg0[] dg0VarArr = bh0.a;
                    if (sm.d(dg0VarArr[iIntValue].b, elVar)) {
                        length = length2;
                    } else if (sm.d(dg0VarArr[length2].b, elVar)) {
                        length2 = iIntValue + 2;
                        length = length2;
                    } else {
                        length = length2;
                        length2 = -1;
                    }
                }
            } else {
                length = -1;
                length2 = -1;
            }
            if (length2 == -1) {
                int length3 = this.e.length;
                for (int i3 = this.f + 1; i3 < length3; i3++) {
                    dg0 dg0Var2 = this.e[i3];
                    dg0Var2.getClass();
                    if (sm.d(dg0Var2.a, elVarG)) {
                        dg0 dg0Var3 = this.e[i3];
                        dg0Var3.getClass();
                        if (sm.d(dg0Var3.b, elVar)) {
                            length2 = bh0.a.length + (i3 - this.f);
                            break;
                        } else if (length == -1) {
                            length = (i3 - this.f) + bh0.a.length;
                        }
                    }
                }
            }
            if (length2 != -1) {
                e(length2, 127, 128);
            } else if (length == -1) {
                this.a.W(64);
                c(elVarG);
                c(elVar);
                b(dg0Var);
            } else {
                el elVar2 = dg0.d;
                elVarG.getClass();
                elVar2.getClass();
                if (!elVarG.f(elVar2, elVar2.a()) || sm.d(dg0.i, elVarG)) {
                    e(length, 63, 64);
                    c(elVar);
                    b(dg0Var);
                } else {
                    e(length, 15, 0);
                    c(elVar);
                }
            }
        }
    }

    public final void e(int i, int i2, int i3) {
        ek ekVar = this.a;
        if (i < i2) {
            ekVar.W(i | i3);
            return;
        }
        ekVar.W(i3 | i2);
        int i4 = i - i2;
        while (i4 >= 128) {
            ekVar.W(128 | (i4 & 127));
            i4 >>>= 7;
        }
        ekVar.W(i4);
    }
}
