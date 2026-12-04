package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hi extends fc1 {
    public final d7 e;
    public final long f;
    public final boolean g;
    public final long h;
    public float i;
    public ii j;

    public hi(d7 d7Var) {
        int i;
        long width = (((long) d7Var.a.getWidth()) << 32) | (((long) d7Var.a.getHeight()) & 4294967295L);
        this.e = d7Var;
        this.f = width;
        this.g = true;
        int i2 = (int) (width >> 32);
        if (i2 < 0 || (i = (int) (width & 4294967295L)) < 0 || i2 > d7Var.a.getWidth() || i > d7Var.a.getHeight()) {
            dk.i("Failed requirement.");
            throw null;
        }
        this.h = width;
        this.i = 1.0f;
    }

    @Override // defpackage.fc1
    public final void a(float f) {
        this.i = f;
    }

    @Override // defpackage.fc1
    public final void b(ii iiVar) {
        this.j = iiVar;
    }

    @Override // defpackage.fc1
    public final long d() {
        return wa2.G(this.h);
    }

    @Override // defpackage.fc1
    public final void e(w30 w30Var) {
        int iRound = Math.round(Float.intBitsToFloat((int) (w30Var.d() >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (w30Var.d() & 4294967295L)));
        float f = this.i;
        ii iiVar = this.j;
        boolean z = this.g;
        w30.R(w30Var, this.e, this.f, (((long) iRound) << 32) | (((long) iRound2) & 4294967295L), f, iiVar, z ? 1 : 0, 328);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hi)) {
            return false;
        }
        hi hiVar = (hi) obj;
        return sm.d(this.e, hiVar.e) && xl0.a(0L, 0L) && fm0.a(this.f, hiVar.f) && this.g == hiVar.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g ? 1 : 0) + hz1.d(hz1.d(this.e.hashCode() * 31, 31, 0L), 31, this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.e);
        sb.append(", srcOffset=");
        sb.append((Object) xl0.d(0L));
        sb.append(", srcSize=");
        sb.append((Object) fm0.b(this.f));
        sb.append(", filterQuality=");
        boolean z = this.g;
        if (z == 0) {
            str = "None";
        } else if (z == 1) {
            str = "Low";
        } else if (z == 2) {
            str = "Medium";
        } else {
            str = z == 3 ? "High" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return sb.toString();
    }
}
