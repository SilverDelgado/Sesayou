package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j41 implements Comparable {
    public final k41 f;
    public final Bundle g;
    public final boolean h;
    public final int i;
    public final boolean j;

    public j41(k41 k41Var, Bundle bundle, boolean z, int i, boolean z2) {
        this.f = k41Var;
        this.g = bundle;
        this.h = z;
        this.i = i;
        this.j = z2;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(j41 j41Var) {
        j41Var.getClass();
        boolean z = j41Var.j;
        boolean z2 = j41Var.h;
        Bundle bundle = j41Var.g;
        boolean z3 = this.h;
        if (z3 && !z2) {
            return 1;
        }
        if (!z3 && z2) {
            return -1;
        }
        int i = this.i - j41Var.i;
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        Bundle bundle2 = this.g;
        if (bundle2 != null && bundle == null) {
            return 1;
        }
        if (bundle2 == null && bundle != null) {
            return -1;
        }
        if (bundle2 != null) {
            int size = bundle2.size();
            bundle.getClass();
            int size2 = size - bundle.size();
            if (size2 > 0) {
                return 1;
            }
            if (size2 < 0) {
                return -1;
            }
        }
        boolean z4 = this.j;
        if (!z4 || z) {
            return (z4 || !z) ? 0 : -1;
        }
        return 1;
    }
}
