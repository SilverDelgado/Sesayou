package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fy0 extends hy0 implements Iterator, cp0 {
    public final /* synthetic */ byte j;

    public fy0(iy0 iy0Var, byte b) {
        this.j = b;
        this.i = iy0Var;
        this.g = -1;
        this.h = iy0Var.m;
        c();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.j) {
            case 0:
                b();
                int i = this.f;
                iy0 iy0Var = (iy0) this.i;
                if (i >= iy0Var.k) {
                    h81.b();
                    return null;
                }
                this.f = i + 1;
                this.g = i;
                gy0 gy0Var = new gy0(iy0Var, i);
                c();
                return gy0Var;
            case 1:
                b();
                int i2 = this.f;
                iy0 iy0Var2 = (iy0) this.i;
                if (i2 >= iy0Var2.k) {
                    h81.b();
                    return null;
                }
                this.f = i2 + 1;
                this.g = i2;
                Object obj = iy0Var2.f[i2];
                c();
                return obj;
            default:
                b();
                int i3 = this.f;
                iy0 iy0Var3 = (iy0) this.i;
                if (i3 >= iy0Var3.k) {
                    h81.b();
                    return null;
                }
                this.f = i3 + 1;
                this.g = i3;
                Object[] objArr = iy0Var3.g;
                objArr.getClass();
                Object obj2 = objArr[this.g];
                c();
                return obj2;
        }
    }
}
