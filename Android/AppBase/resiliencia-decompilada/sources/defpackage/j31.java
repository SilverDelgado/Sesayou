package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class j31 {
    public static final j31 f;
    public static final /* synthetic */ j31[] g;

    static {
        j31 j31Var = new j31("Default", 0);
        f = j31Var;
        g = new j31[]{j31Var, new j31("UserInput", 1), new j31("PreventUserInput", 2)};
    }

    public static j31 valueOf(String str) {
        return (j31) Enum.valueOf(j31.class, str);
    }

    public static j31[] values() {
        return (j31[]) g.clone();
    }
}
