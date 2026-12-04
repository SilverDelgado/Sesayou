package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hh1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final boolean e;
    public final float f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final long j;
    public final float k;
    public final long l;
    public final long m;

    public hh1(long j, long j2, long j3, long j4, boolean z, float f, int i, boolean z2, ArrayList arrayList, long j5, float f2, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = z;
        this.f = f;
        this.g = i;
        this.h = z2;
        this.i = arrayList;
        this.j = j5;
        this.k = f2;
        this.l = j6;
        this.m = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hh1)) {
            return false;
        }
        hh1 hh1Var = (hh1) obj;
        return ab1.h(this.a, hh1Var.a) && this.b == hh1Var.b && x71.b(this.c, hh1Var.c) && x71.b(this.d, hh1Var.d) && this.e == hh1Var.e && Float.compare(this.f, hh1Var.f) == 0 && this.g == hh1Var.g && this.h == hh1Var.h && this.i.equals(hh1Var.i) && x71.b(this.j, hh1Var.j) && Float.compare(this.k, hh1Var.k) == 0 && x71.b(this.l, hh1Var.l) && x71.b(this.m, hh1Var.m);
    }

    public final int hashCode() {
        return Long.hashCode(this.m) + hz1.d(hz1.b(this.k, hz1.d((this.i.hashCode() + hz1.g(hz1.c(this.g, hz1.b(this.f, hz1.g(hz1.d(hz1.d(hz1.d(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31), 31), 31, this.h)) * 31, 31, this.j), 31), 31, this.l);
    }

    public final String toString() {
        return "PointerInputEventData(id=" + ((Object) ab1.q(this.a)) + ", uptime=" + this.b + ", positionOnScreen=" + ((Object) x71.g(this.c)) + ", position=" + ((Object) x71.g(this.d)) + ", down=" + this.e + ", pressure=" + this.f + ", type=" + ((Object) lh1.a(this.g)) + ", activeHover=" + this.h + ", historical=" + this.i + ", scrollDelta=" + ((Object) x71.g(this.j)) + ", scaleGestureFactor=" + this.k + ", panGestureOffset=" + ((Object) x71.g(this.l)) + ", originalEventPosition=" + ((Object) x71.g(this.m)) + ')';
    }
}
