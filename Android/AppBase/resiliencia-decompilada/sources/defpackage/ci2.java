package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ci2 implements bi2 {
    public final zz b;

    public ci2() {
        this.b = Build.VERSION.SDK_INT >= 34 ? a00.f : o3.I;
        d91.j(1, 2, 4, 8, 16, 32, 64, 128);
    }
}
