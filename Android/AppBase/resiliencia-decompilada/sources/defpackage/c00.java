package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c00 implements yz {
    public final float f;
    public final float g;
    public final ta0 h;

    public c00(float f, float f2, ta0 ta0Var) {
        this.f = f;
        this.g = f2;
        this.h = ta0Var;
    }

    @Override // defpackage.yz
    public final float I(long j) {
        if (o72.a(n72.b(j), 4294967296L)) {
            return this.h.b(n72.c(j));
        }
        dk.t("Only Sp can convert to Px");
        return 0.0f;
    }

    @Override // defpackage.yz
    public final float b() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c00)) {
            return false;
        }
        c00 c00Var = (c00) obj;
        return Float.compare(this.f, c00Var.f) == 0 && Float.compare(this.g, c00Var.g) == 0 && this.h.equals(c00Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + hz1.b(this.g, Float.hashCode(this.f) * 31, 31);
    }

    @Override // defpackage.yz
    public final float l() {
        return this.g;
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f + ", fontScale=" + this.g + ", converter=" + this.h + ')';
    }

    @Override // defpackage.yz
    public final long w(float f) {
        return za1.G(this.h.a(f), 4294967296L);
    }
}
