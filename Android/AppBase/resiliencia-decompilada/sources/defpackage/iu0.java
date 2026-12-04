package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class iu0 {
    public static final iu0 f;
    public static final iu0 g;
    public static final iu0 h;
    public static final iu0 i;
    public static final iu0 j;
    public static final /* synthetic */ iu0[] k;

    static {
        iu0 iu0Var = new iu0("DESTROYED", 0);
        f = iu0Var;
        iu0 iu0Var2 = new iu0("INITIALIZED", 1);
        g = iu0Var2;
        iu0 iu0Var3 = new iu0("CREATED", 2);
        h = iu0Var3;
        iu0 iu0Var4 = new iu0("STARTED", 3);
        i = iu0Var4;
        iu0 iu0Var5 = new iu0("RESUMED", 4);
        j = iu0Var5;
        k = new iu0[]{iu0Var, iu0Var2, iu0Var3, iu0Var4, iu0Var5};
    }

    public static iu0 valueOf(String str) {
        return (iu0) Enum.valueOf(iu0.class, str);
    }

    public static iu0[] values() {
        return (iu0[]) k.clone();
    }
}
