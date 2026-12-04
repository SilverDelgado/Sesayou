package defpackage;

import android.text.SegmentFinder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fc extends SegmentFinder {
    public final /* synthetic */ c81 a;

    public fc(c81 c81Var) {
        this.a = c81Var;
    }

    public final int nextEndBoundary(int i) {
        return this.a.c(i);
    }

    public final int nextStartBoundary(int i) {
        return this.a.f(i);
    }

    public final int previousEndBoundary(int i) {
        return this.a.g(i);
    }

    public final int previousStartBoundary(int i) {
        return this.a.b(i);
    }
}
