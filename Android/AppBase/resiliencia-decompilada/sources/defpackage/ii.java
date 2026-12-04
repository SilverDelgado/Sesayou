package defpackage;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ii {
    public final ColorFilter a;
    public final long b;
    public final int c;

    public ii(int i, long j) {
        ColorFilter porterDuffColorFilter;
        if (Build.VERSION.SDK_INT >= 29) {
            e4.g();
            porterDuffColorFilter = e4.d(to1.T(j), wa2.E(i));
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(to1.T(j), wa2.F(i));
        }
        this.a = porterDuffColorFilter;
        this.b = j;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ii)) {
            return false;
        }
        ii iiVar = (ii) obj;
        long j = iiVar.b;
        int i = vo.h;
        return yb2.a(this.b, j) && this.c == iiVar.c;
    }

    public final int hashCode() {
        int i = vo.h;
        return Integer.hashCode(this.c) + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlendModeColorFilter(color=");
        hz1.t(this.b, sb, ", blendMode=");
        sb.append((Object) vy0.U(this.c));
        sb.append(')');
        return sb.toString();
    }
}
