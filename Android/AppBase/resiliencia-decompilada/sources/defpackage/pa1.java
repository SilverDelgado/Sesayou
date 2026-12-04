package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pa1 extends qa1 {
    public int b;
    public int d;
    public int f;
    public la1[] a = new la1[16];
    public int[] c = new int[16];
    public Object[] e = new Object[16];

    public final void q() {
        this.b = 0;
        this.d = 0;
        Arrays.fill(this.e, 0, this.f, (Object) null);
        this.f = 0;
    }

    public final void r(ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        if (this.b != 0) {
            ce0 ce0Var = new ce0(this);
            pa1 pa1Var = (pa1) ce0Var.e;
            while (true) {
                la1 la1Var = pa1Var.a[ce0Var.b];
                be0 be0VarB = la1Var.b(ce0Var);
                ne neVar2 = neVar;
                sx1 sx1Var2 = sx1Var;
                im1 im1Var2 = im1Var;
                ma1 ma1Var2 = ma1Var;
                try {
                    la1Var.a(ce0Var, neVar2, sx1Var2, im1Var2, ma1Var2);
                    int i = ce0Var.b;
                    int i2 = pa1Var.b;
                    if (i < i2) {
                        la1 la1Var2 = pa1Var.a[i];
                        ce0Var.c += la1Var2.a;
                        ce0Var.d += la1Var2.b;
                        int i3 = i + 1;
                        ce0Var.b = i3;
                        if (i3 >= i2) {
                            break;
                        }
                        neVar = neVar2;
                        sx1Var = sx1Var2;
                        im1Var = im1Var2;
                        ma1Var = ma1Var2;
                    } else {
                        break;
                    }
                } catch (Throwable th) {
                    if (ma1Var2 == null) {
                        throw th;
                    }
                    vy0.W(th, new kg((Object) be0VarB, (Object) sx1Var2, (Object) ma1Var2, (byte) 5));
                    throw th;
                }
            }
        }
        q();
    }

    public final boolean s() {
        return this.b == 0;
    }

    public final void t(la1 la1Var) {
        int i = this.b;
        la1[] la1VarArr = this.a;
        if (i == la1VarArr.length) {
            la1[] la1VarArr2 = new la1[(i > 1024 ? 1024 : i) + i];
            System.arraycopy(la1VarArr, 0, la1VarArr2, 0, i);
            this.a = la1VarArr2;
        }
        int i2 = this.d;
        int i3 = la1Var.a;
        int i4 = la1Var.b;
        int i5 = i2 + i3;
        int[] iArr = this.c;
        int length = iArr.length;
        if (i5 > length) {
            int i6 = (length > 1024 ? 1024 : length) + length;
            if (i6 >= i5) {
                i5 = i6;
            }
            int[] iArr2 = new int[i5];
            kf.Z(0, 0, length, iArr, iArr2);
            this.c = iArr2;
        }
        int i7 = this.f + i4;
        Object[] objArr = this.e;
        int length2 = objArr.length;
        if (i7 > length2) {
            int i8 = (length2 <= 1024 ? length2 : 1024) + length2;
            if (i8 >= i7) {
                i7 = i8;
            }
            Object[] objArr2 = new Object[i7];
            System.arraycopy(objArr, 0, objArr2, 0, length2);
            this.e = objArr2;
        }
        la1[] la1VarArr3 = this.a;
        int i9 = this.b;
        this.b = i9 + 1;
        la1VarArr3[i9] = la1Var;
        this.d += la1Var.a;
        this.f += i4;
    }
}
