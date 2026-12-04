package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i31 {
    public static final i31 f;
    public static final i31 g;
    public static final /* synthetic */ i31[] h;

    static {
        i31 i31Var = new i31("Default", 0);
        f = i31Var;
        i31 i31Var2 = new i31("UserInput", 1);
        g = i31Var2;
        h = new i31[]{i31Var, i31Var2, new i31("PreventUserInput", 2)};
    }

    public static i31 valueOf(String str) {
        return (i31) Enum.valueOf(i31.class, str);
    }

    public static i31[] values() {
        return (i31[]) h.clone();
    }
}
