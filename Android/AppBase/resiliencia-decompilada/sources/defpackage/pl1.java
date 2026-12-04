package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pl1 implements lq1 {
    public final LinkedHashSet a = new LinkedHashSet();

    public pl1(c81 c81Var) {
        c81Var.r("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.lq1
    public final Bundle a() {
        Bundle bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
        ra1.m(bundleM, "classes_to_restore", oo.v0(this.a));
        return bundleM;
    }
}
