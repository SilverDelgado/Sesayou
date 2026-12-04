package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hs {
    public final he0 a;
    public sm b;
    public boolean c;
    public int f;
    public int g;
    public int l;
    public final gm0 d = new gm0();
    public boolean e = true;
    public final ArrayList h = new ArrayList();
    public int i = -1;
    public int j = -1;
    public int k = -1;

    public hs(he0 he0Var, sm smVar) {
        this.a = he0Var;
        this.b = smVar;
    }

    public final void a() {
        c();
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            this.g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        int i = this.g;
        if (i > 0) {
            pa1 pa1Var = this.b.a;
            pa1Var.t(ja1.c);
            pa1Var.c[pa1Var.d - pa1Var.a[pa1Var.b - 1].a] = i;
            this.g = 0;
        }
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return;
        }
        sm smVar = this.b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i2 = 0; i2 < size; i2++) {
            objArr[i2] = arrayList.get(i2);
        }
        smVar.getClass();
        if (size != 0) {
            pa1 pa1Var2 = smVar.a;
            pa1Var2.t(m91.c);
            oa1.q(pa1Var2, 0, objArr);
        }
        arrayList.clear();
    }

    public final void c() {
        int i = this.l;
        if (i > 0) {
            int i2 = this.i;
            if (i2 >= 0) {
                b();
                pa1 pa1Var = this.b.a;
                pa1Var.t(ba1.c);
                int i3 = pa1Var.d - pa1Var.a[pa1Var.b - 1].a;
                int[] iArr = pa1Var.c;
                iArr[i3] = i2;
                iArr[i3 + 1] = i;
                this.i = -1;
            } else {
                int i4 = this.k;
                int i5 = this.j;
                b();
                pa1 pa1Var2 = this.b.a;
                pa1Var2.t(x91.c);
                int i6 = pa1Var2.d - pa1Var2.a[pa1Var2.b - 1].a;
                int[] iArr2 = pa1Var2.c;
                iArr2[i6 + 1] = i4;
                iArr2[i6] = i5;
                iArr2[i6 + 2] = i;
                this.j = -1;
                this.k = -1;
            }
            this.l = 0;
        }
    }

    public final void d(boolean z) {
        ox1 ox1Var = this.a.G;
        int i = z ? ox1Var.i : ox1Var.g;
        int i2 = i - this.f;
        if (i2 < 0) {
            ks.a("Tried to seek backward");
        }
        if (i2 > 0) {
            pa1 pa1Var = this.b.a;
            pa1Var.t(f91.c);
            pa1Var.c[pa1Var.d - pa1Var.a[pa1Var.b - 1].a] = i2;
            this.f = i;
        }
    }

    public final void e(int i, int i2) {
        if (i2 > 0) {
            if (!(i >= 0)) {
                ks.a("Invalid remove index " + i);
            }
            if (this.i == i) {
                this.l += i2;
                return;
            }
            c();
            this.i = i;
            this.l = i2;
        }
    }
}
