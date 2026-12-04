package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class d92 {
    public static final d92 f;
    public static final d92 g;
    public static final /* synthetic */ d92[] h;

    static {
        d92 d92Var = new d92("DEFERRED", 0);
        f = d92Var;
        d92 d92Var2 = new d92("IMMEDIATE", 1);
        g = d92Var2;
        h = new d92[]{d92Var, d92Var2, new d92("EXCLUSIVE", 2)};
    }

    public static d92 valueOf(String str) {
        return (d92) Enum.valueOf(d92.class, str);
    }

    public static d92[] values() {
        return (d92[]) h.clone();
    }
}
