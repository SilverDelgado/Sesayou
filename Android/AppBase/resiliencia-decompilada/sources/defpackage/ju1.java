package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ju1 {
    public static final ju1 f;
    public static final ju1 g;
    public static final ju1 h;
    public static final /* synthetic */ ju1[] i;

    static {
        ju1 ju1Var = new ju1("Left", 0);
        f = ju1Var;
        ju1 ju1Var2 = new ju1("Middle", 1);
        g = ju1Var2;
        ju1 ju1Var3 = new ju1("Right", 2);
        h = ju1Var3;
        i = new ju1[]{ju1Var, ju1Var2, ju1Var3};
    }

    public static ju1 valueOf(String str) {
        return (ju1) Enum.valueOf(ju1.class, str);
    }

    public static ju1[] values() {
        return (ju1[]) i.clone();
    }
}
