package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xt1 {
    public static final xt1 f;
    public static final /* synthetic */ xt1[] g;

    static {
        xt1 xt1Var = new xt1("EditableText", 0);
        f = xt1Var;
        g = new xt1[]{xt1Var, new xt1("StaticText", 1)};
    }

    public static xt1 valueOf(String str) {
        return (xt1) Enum.valueOf(xt1.class, str);
    }

    public static xt1[] values() {
        return (xt1[]) g.clone();
    }
}
