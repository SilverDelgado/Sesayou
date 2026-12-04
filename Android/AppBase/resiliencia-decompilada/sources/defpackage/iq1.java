package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class iq1 implements lq1 {
    public final c81 a;
    public boolean b;
    public Bundle c;
    public final u22 d;

    public iq1(c81 c81Var, lf2 lf2Var) {
        c81Var.getClass();
        this.a = c81Var;
        this.d = new u22(new v8(lf2Var, (byte) 27));
    }

    @Override // defpackage.lq1
    public final Bundle a() {
        Bundle bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleM.putAll(bundle);
        }
        for (Map.Entry entry : ((jq1) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle bundleA = ((v10) ((eq1) entry.getValue()).b.e).a();
            if (!bundleA.isEmpty()) {
                str.getClass();
                bundleM.putBundle(str, bundleA);
            }
        }
        this.b = false;
        return bundleM;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        Bundle bundleJ = this.a.j("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
        Bundle bundle = this.c;
        if (bundle != null) {
            bundleM.putAll(bundle);
        }
        if (bundleJ != null) {
            bundleM.putAll(bundleJ);
        }
        this.c = bundleM;
        this.b = true;
    }
}
