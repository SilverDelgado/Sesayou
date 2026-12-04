package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vr1 implements qb1 {
    public final int f;
    public final List g;
    public Float h = null;
    public Float i = null;
    public mr1 j = null;
    public mr1 k = null;

    public vr1(int i, ArrayList arrayList) {
        this.f = i;
        this.g = arrayList;
    }

    @Override // defpackage.qb1
    public final boolean z() {
        return this.g.contains(this);
    }
}
