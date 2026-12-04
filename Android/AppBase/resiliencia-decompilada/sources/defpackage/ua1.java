package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ua1 {
    public static final ua1 f;
    public static final ua1 g;
    public static final /* synthetic */ ua1[] h;

    static {
        ua1 ua1Var = new ua1("Vertical", 0);
        f = ua1Var;
        ua1 ua1Var2 = new ua1("Horizontal", 1);
        g = ua1Var2;
        h = new ua1[]{ua1Var, ua1Var2};
    }

    public static ua1 valueOf(String str) {
        return (ua1) Enum.valueOf(ua1.class, str);
    }

    public static ua1[] values() {
        return (ua1[]) h.clone();
    }
}
