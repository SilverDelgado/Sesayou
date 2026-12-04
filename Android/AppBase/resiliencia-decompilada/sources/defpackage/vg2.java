package defpackage;

import android.view.WindowInsetsAnimation;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vg2 extends wg2 {
    public final WindowInsetsAnimation e;

    public vg2(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    @Override // defpackage.wg2
    public final float a() {
        return this.e.getAlpha();
    }

    @Override // defpackage.wg2
    public final long b() {
        return this.e.getDurationMillis();
    }

    @Override // defpackage.wg2
    public final float c() {
        return this.e.getInterpolatedFraction();
    }

    @Override // defpackage.wg2
    public final int d() {
        return this.e.getTypeMask();
    }

    @Override // defpackage.wg2
    public final void e(float f) {
        this.e.setFraction(f);
    }
}
