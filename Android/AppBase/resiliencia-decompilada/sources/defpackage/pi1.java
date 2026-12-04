package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pi1 {
    public final List a;
    public final List[] b;
    public int c;
    public int d;
    public boolean e;
    public final /* synthetic */ qi1 f;

    public pi1(qi1 qi1Var, List list) {
        this.f = qi1Var;
        this.a = list;
        this.b = new List[list.size()];
        if (list.isEmpty()) {
            nk0.a("NestedPrefetchController shouldn't be created with no states");
        }
    }
}
