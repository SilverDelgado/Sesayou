package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface uq0 extends nz {
    default int B(ox0 ox0Var, xy0 xy0Var, int i) {
        return e(new zm0(ox0Var, ox0Var.getLayoutDirection()), new ny(xy0Var, w61.f, x61.g, (byte) 2), eu.b(i, 0, 13)).c();
    }

    default int Q(ox0 ox0Var, xy0 xy0Var, int i) {
        return e(new zm0(ox0Var, ox0Var.getLayoutDirection()), new ny(xy0Var, w61.f, x61.f, (byte) 2), eu.b(0, i, 7)).e();
    }

    dz0 e(ez0 ez0Var, xy0 xy0Var, long j);

    default int f(ox0 ox0Var, xy0 xy0Var, int i) {
        return e(new zm0(ox0Var, ox0Var.getLayoutDirection()), new ny(xy0Var, w61.g, x61.f, (byte) 2), eu.b(0, i, 7)).e();
    }

    default int n(ox0 ox0Var, xy0 xy0Var, int i) {
        return e(new zm0(ox0Var, ox0Var.getLayoutDirection()), new ny(xy0Var, w61.g, x61.g, (byte) 2), eu.b(i, 0, 13)).c();
    }
}
