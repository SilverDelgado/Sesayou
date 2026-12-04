package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class av1 {
    public final String a;
    public final od0 b;
    public final boolean c;

    public av1(String str, od0 od0Var) {
        this.a = str;
        this.b = od0Var;
    }

    public final String toString() {
        return "AccessibilityKey: " + this.a;
    }

    public /* synthetic */ av1(String str) {
        this(str, cv1.i);
    }

    public av1(String str, int i) {
        this(str);
        this.c = true;
    }

    public av1(String str, boolean z, od0 od0Var) {
        this(str, od0Var);
        this.c = z;
    }
}
