package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ya0 implements Comparable {
    public static final ya0 g;
    public static final ya0 h;
    public static final ya0 i;
    public static final ya0 j;
    public final int f;

    static {
        ya0 ya0Var = new ya0(100);
        ya0 ya0Var2 = new ya0(200);
        ya0 ya0Var3 = new ya0(300);
        ya0 ya0Var4 = new ya0(400);
        ya0 ya0Var5 = new ya0(500);
        ya0 ya0Var6 = new ya0(600);
        g = ya0Var6;
        ya0 ya0Var7 = new ya0(700);
        ya0 ya0Var8 = new ya0(800);
        ya0 ya0Var9 = new ya0(900);
        h = ya0Var4;
        i = ya0Var5;
        j = ya0Var7;
        d91.D(ya0Var, ya0Var2, ya0Var3, ya0Var4, ya0Var5, ya0Var6, ya0Var7, ya0Var8, ya0Var9);
    }

    public ya0(int i2) {
        this.f = i2;
        boolean z = false;
        if (1 <= i2 && i2 < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        lk0.a("Font weight can be in range [1, 1000]. Current value: " + i2);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return sm.j(this.f, ((ya0) obj).f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ya0) {
            return this.f == ((ya0) obj).f;
        }
        return false;
    }

    public final int hashCode() {
        return this.f;
    }

    public final String toString() {
        return hz1.o(new StringBuilder("FontWeight(weight="), this.f, ')');
    }
}
