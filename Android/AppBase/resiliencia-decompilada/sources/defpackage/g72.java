package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g72 extends t01 {
    public final String a;
    public final k72 b;
    public final aa0 c;
    public final int d;
    public final boolean e;
    public final int f;
    public final int g;

    public g72(String str, k72 k72Var, aa0 aa0Var, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = k72Var;
        this.c = aa0Var;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
    }

    @Override // defpackage.t01
    public final o01 d() {
        j72 j72Var = new j72();
        j72Var.t = this.a;
        j72Var.u = this.b;
        j72Var.v = this.c;
        j72Var.w = this.d;
        j72Var.x = this.e;
        j72Var.y = this.f;
        j72Var.z = this.g;
        return j72Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g72)) {
            return false;
        }
        g72 g72Var = (g72) obj;
        return sm.d(this.a, g72Var.a) && sm.d(this.b, g72Var.b) && sm.d(this.c, g72Var.c) && this.d == g72Var.d && this.e == g72Var.e && this.f == g72Var.f && this.g == g72Var.g;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        boolean z;
        String str;
        String str2;
        boolean z2;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z3;
        boolean z4;
        aa0 aa0Var;
        aa0 aa0Var2;
        int i5;
        int i6;
        j72 j72Var = (j72) o01Var;
        j72Var.getClass();
        k72 k72Var = j72Var.u;
        boolean z5 = false;
        boolean z6 = true;
        k72 k72Var2 = this.b;
        if (k72Var2 != k72Var) {
            if (!k72Var2.a.b(k72Var.a)) {
                z = true;
            }
            str = j72Var.t;
            str2 = this.a;
            if (!sm.d(str, str2)) {
                j72Var.t = str2;
                j72Var.D = null;
                z5 = true;
            }
            z2 = !j72Var.u.c(k72Var2);
            j72Var.u = k72Var2;
            i = j72Var.z;
            i2 = this.g;
            if (i != i2) {
                j72Var.z = i2;
                z2 = true;
            }
            i3 = j72Var.y;
            i4 = this.f;
            if (i3 != i4) {
                j72Var.y = i4;
                z2 = true;
            }
            z3 = j72Var.x;
            z4 = this.e;
            if (z3 != z4) {
                j72Var.x = z4;
                z2 = true;
            }
            aa0Var = j72Var.v;
            aa0Var2 = this.c;
            if (!sm.d(aa0Var, aa0Var2)) {
                j72Var.v = aa0Var2;
                z2 = true;
            }
            i5 = j72Var.w;
            i6 = this.d;
            if (i5 == i6) {
                z6 = z2;
            } else {
                j72Var.w = i6;
            }
            if (z5 || z6) {
                sc1 sc1VarE0 = j72Var.E0();
                String str3 = j72Var.t;
                k72 k72Var3 = j72Var.u;
                aa0 aa0Var3 = j72Var.v;
                int i7 = j72Var.w;
                boolean z7 = j72Var.x;
                int i8 = j72Var.y;
                int i9 = j72Var.z;
                sc1VarE0.a = str3;
                sc1VarE0.b = k72Var3;
                sc1VarE0.c = aa0Var3;
                sc1VarE0.d = i7;
                sc1VarE0.e = z7;
                sc1VarE0.f = i8;
                sc1VarE0.g = i9;
                sc1VarE0.s = (sc1VarE0.s << 2) | 2;
                sc1VarE0.c();
            }
            if (j72Var.s) {
                if (z5 || (z && j72Var.C != null)) {
                    za1.z(j72Var);
                }
                if (z5 || z6) {
                    tm0.D(j72Var);
                    d91.B(j72Var);
                }
                if (z) {
                    d91.B(j72Var);
                }
            }
            return;
        }
        k72Var2.getClass();
        z = false;
        str = j72Var.t;
        str2 = this.a;
        if (!sm.d(str, str2)) {
            j72Var.t = str2;
            j72Var.D = null;
            z5 = true;
        }
        z2 = !j72Var.u.c(k72Var2);
        j72Var.u = k72Var2;
        i = j72Var.z;
        i2 = this.g;
        if (i != i2) {
            j72Var.z = i2;
            z2 = true;
        }
        i3 = j72Var.y;
        i4 = this.f;
        if (i3 != i4) {
            j72Var.y = i4;
            z2 = true;
        }
        z3 = j72Var.x;
        z4 = this.e;
        if (z3 != z4) {
            j72Var.x = z4;
            z2 = true;
        }
        aa0Var = j72Var.v;
        aa0Var2 = this.c;
        if (!sm.d(aa0Var, aa0Var2)) {
            j72Var.v = aa0Var2;
            z2 = true;
        }
        i5 = j72Var.w;
        i6 = this.d;
        if (i5 == i6) {
            z6 = z2;
        } else {
            j72Var.w = i6;
        }
        if (z5) {
            sc1 sc1VarE1 = j72Var.E0();
            String str4 = j72Var.t;
            k72 k72Var4 = j72Var.u;
            aa0 aa0Var4 = j72Var.v;
            int i10 = j72Var.w;
            boolean z8 = j72Var.x;
            int i11 = j72Var.y;
            int i12 = j72Var.z;
            sc1VarE1.a = str4;
            sc1VarE1.b = k72Var4;
            sc1VarE1.c = aa0Var4;
            sc1VarE1.d = i10;
            sc1VarE1.e = z8;
            sc1VarE1.f = i11;
            sc1VarE1.g = i12;
            sc1VarE1.s = (sc1VarE1.s << 2) | 2;
            sc1VarE1.c();
        } else {
            sc1 sc1VarE2 = j72Var.E0();
            String str5 = j72Var.t;
            k72 k72Var5 = j72Var.u;
            aa0 aa0Var5 = j72Var.v;
            int i13 = j72Var.w;
            boolean z9 = j72Var.x;
            int i14 = j72Var.y;
            int i15 = j72Var.z;
            sc1VarE2.a = str5;
            sc1VarE2.b = k72Var5;
            sc1VarE2.c = aa0Var5;
            sc1VarE2.d = i13;
            sc1VarE2.e = z9;
            sc1VarE2.f = i14;
            sc1VarE2.g = i15;
            sc1VarE2.s = (sc1VarE2.s << 2) | 2;
            sc1VarE2.c();
        }
        if (j72Var.s) {
            return;
        }
        if (z5) {
            za1.z(j72Var);
        } else {
            za1.z(j72Var);
        }
        if (z5) {
            tm0.D(j72Var);
            d91.B(j72Var);
        } else {
            tm0.D(j72Var);
            d91.B(j72Var);
        }
        if (z) {
            d91.B(j72Var);
        }
    }

    public final int hashCode() {
        return (((hz1.g(hz1.c(this.d, (this.c.hashCode() + hz1.e(this.a.hashCode() * 31, 31, this.b)) * 31, 31), 31, this.e) + this.f) * 31) + this.g) * 31;
    }
}
