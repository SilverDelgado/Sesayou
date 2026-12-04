package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ez1 implements Cloneable {
    public /* synthetic */ boolean f;
    public /* synthetic */ int[] g;
    public /* synthetic */ Object[] h;
    public /* synthetic */ int i;

    public ez1(int i) {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.g = new int[i5];
        this.h = new Object[i5];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ez1 clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        ez1 ez1Var = (ez1) objClone;
        ez1Var.g = (int[]) this.g.clone();
        ez1Var.h = (Object[]) this.h.clone();
        return ez1Var;
    }

    public final int c(int i) {
        if (this.f) {
            np0.r(this);
        }
        return this.g[i];
    }

    public final void e(int i, Object obj) {
        int iG = sm.g(this.i, i, this.g);
        if (iG >= 0) {
            this.h[iG] = obj;
            return;
        }
        int i2 = ~iG;
        int i3 = this.i;
        if (i2 < i3) {
            Object[] objArr = this.h;
            if (objArr[i2] == np0.t) {
                this.g[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.f && i3 >= this.g.length) {
            np0.r(this);
            i2 = ~sm.g(this.i, i, this.g);
        }
        int i4 = this.i;
        if (i4 >= this.g.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            this.g = Arrays.copyOf(this.g, i8);
            this.h = Arrays.copyOf(this.h, i8);
        }
        int i9 = this.i;
        if (i9 - i2 != 0) {
            int[] iArr = this.g;
            int i10 = i2 + 1;
            kf.Z(i10, i2, i9, iArr, iArr);
            Object[] objArr2 = this.h;
            kf.c0(objArr2, objArr2, i10, i2, this.i);
        }
        this.g[i2] = i;
        this.h[i2] = obj;
        this.i++;
    }

    public final int f() {
        if (this.f) {
            np0.r(this);
        }
        return this.i;
    }

    public final Object g(int i) {
        if (this.f) {
            np0.r(this);
        }
        Object[] objArr = this.h;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.i * 28);
        sb.append('{');
        int i = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(c(i2));
            sb.append('=');
            Object objG = g(i2);
            if (objG != this) {
                sb.append(objG);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
