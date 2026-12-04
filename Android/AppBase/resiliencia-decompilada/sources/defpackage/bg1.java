package defpackage;

import android.view.View;
import android.widget.Magnifier;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bg1 implements zf1 {
    public static final bg1 a = new bg1();

    @Override // defpackage.zf1
    public final boolean a() {
        return false;
    }

    @Override // defpackage.zf1
    public final yf1 b(View view, boolean z, long j, float f, float f2, boolean z2, yz yzVar, float f3) {
        return new ag1(new Magnifier(view));
    }
}
