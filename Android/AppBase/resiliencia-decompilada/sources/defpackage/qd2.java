package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qd2 extends sd2 implements Iterable, cp0 {
    public final String f;
    public final float g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final float m;
    public final List n;
    public final ArrayList o;

    public qd2(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, ArrayList arrayList) {
        this.f = str;
        this.g = f;
        this.h = f2;
        this.i = f3;
        this.j = f4;
        this.k = f5;
        this.l = f6;
        this.m = f7;
        this.n = list;
        this.o = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof qd2)) {
            return false;
        }
        qd2 qd2Var = (qd2) obj;
        return sm.d(this.f, qd2Var.f) && this.g == qd2Var.g && this.h == qd2Var.h && this.i == qd2Var.i && this.j == qd2Var.j && this.k == qd2Var.k && this.l == qd2Var.l && this.m == qd2Var.m && sm.d(this.n, qd2Var.n) && this.o.equals(qd2Var.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + ((this.n.hashCode() + hz1.b(this.m, hz1.b(this.l, hz1.b(this.k, hz1.b(this.j, hz1.b(this.i, hz1.b(this.h, hz1.b(this.g, this.f.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new cf1(this);
    }
}
