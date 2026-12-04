package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ud2 extends sd2 {
    public final String f;
    public final List g;
    public final int h;
    public final ak i;
    public final float j;
    public final ak k;
    public final float l;
    public final float m;
    public final int n;
    public final int o;
    public final float p;
    public final float q;
    public final float r;
    public final float s;

    public ud2(String str, List list, int i, ak akVar, float f, ak akVar2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
        this.f = str;
        this.g = list;
        this.h = i;
        this.i = akVar;
        this.j = f;
        this.k = akVar2;
        this.l = f2;
        this.m = f3;
        this.n = i2;
        this.o = i3;
        this.p = f4;
        this.q = f5;
        this.r = f6;
        this.s = f7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ud2.class != obj.getClass()) {
            return false;
        }
        ud2 ud2Var = (ud2) obj;
        return this.f.equals(ud2Var.f) && sm.d(this.i, ud2Var.i) && this.j == ud2Var.j && sm.d(this.k, ud2Var.k) && this.l == ud2Var.l && this.m == ud2Var.m && this.n == ud2Var.n && this.o == ud2Var.o && this.p == ud2Var.p && this.q == ud2Var.q && this.r == ud2Var.r && this.s == ud2Var.s && this.h == ud2Var.h && sm.d(this.g, ud2Var.g);
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + (this.f.hashCode() * 31)) * 31;
        ak akVar = this.i;
        int iB = hz1.b(this.j, (iHashCode + (akVar != null ? akVar.hashCode() : 0)) * 31, 31);
        ak akVar2 = this.k;
        return Integer.hashCode(this.h) + hz1.b(this.s, hz1.b(this.r, hz1.b(this.q, hz1.b(this.p, hz1.c(this.o, hz1.c(this.n, hz1.b(this.m, hz1.b(this.l, (iB + (akVar2 != null ? akVar2.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
