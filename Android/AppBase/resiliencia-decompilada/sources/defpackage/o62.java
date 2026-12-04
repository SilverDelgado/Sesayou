package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o62 {
    public static final o62 f;
    public static final o62 g;
    public static final o62 h;
    public static final o62 i;
    public static final /* synthetic */ o62[] j;

    static {
        o62 o62Var = new o62("StartInput", 0);
        f = o62Var;
        o62 o62Var2 = new o62("StopInput", 1);
        g = o62Var2;
        o62 o62Var3 = new o62("ShowKeyboard", 2);
        h = o62Var3;
        o62 o62Var4 = new o62("HideKeyboard", 3);
        i = o62Var4;
        j = new o62[]{o62Var, o62Var2, o62Var3, o62Var4};
    }

    public static o62 valueOf(String str) {
        return (o62) Enum.valueOf(o62.class, str);
    }

    public static o62[] values() {
        return (o62[]) j.clone();
    }
}
