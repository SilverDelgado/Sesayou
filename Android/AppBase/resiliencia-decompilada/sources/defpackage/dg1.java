package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dg1 implements zf1 {
    public static final dg1 a = new dg1();

    @Override // defpackage.zf1
    public final boolean a() {
        return true;
    }

    @Override // defpackage.zf1
    public final yf1 b(View view, boolean z, long j, float f, float f2, boolean z2, yz yzVar, float f3) {
        if (z) {
            return new cg1(new Magnifier(view));
        }
        long jY = yzVar.Y(j);
        float fY = yzVar.y(f);
        float fY2 = yzVar.y(f2);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jY != 9205357640488583168L) {
            builder.setSize(vy0.P(Float.intBitsToFloat((int) (jY >> 32))), vy0.P(Float.intBitsToFloat((int) (jY & 4294967295L))));
        }
        if (!Float.isNaN(fY)) {
            builder.setCornerRadius(fY);
        }
        if (!Float.isNaN(fY2)) {
            builder.setElevation(fY2);
        }
        if (!Float.isNaN(f3)) {
            builder.setInitialZoom(f3);
        }
        builder.setClippingEnabled(z2);
        return new cg1(builder.build());
    }
}
