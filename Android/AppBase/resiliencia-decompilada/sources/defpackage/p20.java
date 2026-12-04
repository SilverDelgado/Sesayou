package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p20 {
    public static final p20 f;
    public static final p20 g;
    public static final p20 h;
    public static final /* synthetic */ p20[] i;

    static {
        p20 p20Var = new p20("Yes", 0);
        f = p20Var;
        p20 p20Var2 = new p20("No", 1);
        g = p20Var2;
        p20 p20Var3 = new p20("NotInitialized", 2);
        h = p20Var3;
        i = new p20[]{p20Var, p20Var2, p20Var3};
    }

    public static p20 valueOf(String str) {
        return (p20) Enum.valueOf(p20.class, str);
    }

    public static p20[] values() {
        return (p20[]) i.clone();
    }
}
