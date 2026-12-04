package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class e10 {
    public static final e10 f;
    public static final e10 g;
    public static final e10 h;
    public static final /* synthetic */ e10[] i;

    static {
        e10 e10Var = new e10("Vertical", 0);
        f = e10Var;
        e10 e10Var2 = new e10("Horizontal", 1);
        g = e10Var2;
        e10 e10Var3 = new e10("Both", 2);
        h = e10Var3;
        i = new e10[]{e10Var, e10Var2, e10Var3};
    }

    public static e10 valueOf(String str) {
        return (e10) Enum.valueOf(e10.class, str);
    }

    public static e10[] values() {
        return (e10[]) i.clone();
    }
}
