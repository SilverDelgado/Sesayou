package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zm0 implements ez0, nm0 {
    public final /* synthetic */ nm0 f;
    public final mq0 g;

    public zm0(nm0 nm0Var, mq0 mq0Var) {
        this.f = nm0Var;
        this.g = mq0Var;
    }

    @Override // defpackage.yz
    public final float I(long j) {
        return this.f.I(j);
    }

    @Override // defpackage.ez0
    public final dz0 O(int i, int i2, Map map, kd0 kd0Var, kd0 kd0Var2) {
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            kk0.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new ym0(i, i2, map, kd0Var);
    }

    @Override // defpackage.yz
    public final int P(float f) {
        return this.f.P(f);
    }

    @Override // defpackage.yz
    public final long Y(long j) {
        return this.f.Y(j);
    }

    @Override // defpackage.yz
    public final float b() {
        return this.f.b();
    }

    @Override // defpackage.yz
    public final float c0(long j) {
        return this.f.c0(j);
    }

    @Override // defpackage.nm0
    public final mq0 getLayoutDirection() {
        return this.g;
    }

    @Override // defpackage.yz
    public final long i0(float f) {
        return this.f.i0(f);
    }

    @Override // defpackage.yz
    public final float l() {
        return this.f.l();
    }

    @Override // defpackage.yz
    public final float m0(int i) {
        return this.f.m0(i);
    }

    @Override // defpackage.yz
    public final float p0(float f) {
        return this.f.p0(f);
    }

    @Override // defpackage.nm0
    public final boolean s() {
        return this.f.s();
    }

    @Override // defpackage.yz
    public final long w(float f) {
        return this.f.w(f);
    }

    @Override // defpackage.yz
    public final long x(long j) {
        return this.f.x(j);
    }

    @Override // defpackage.yz
    public final float y(float f) {
        return this.f.y(f);
    }
}
