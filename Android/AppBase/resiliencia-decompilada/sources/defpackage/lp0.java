package defpackage;

import android.view.KeyEvent;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lp0 {
    public final KeyEvent a;

    public final boolean equals(Object obj) {
        if (obj instanceof lp0) {
            return sm.d(this.a, ((lp0) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "KeyEvent(nativeKeyEvent=" + this.a + ')';
    }
}
