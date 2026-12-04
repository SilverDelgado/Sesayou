package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yg1 {
    public static final yg1 f;
    public static final yg1 g;
    public static final yg1 h;
    public static final /* synthetic */ yg1[] i;

    static {
        yg1 yg1Var = new yg1("Initial", 0);
        f = yg1Var;
        yg1 yg1Var2 = new yg1("Main", 1);
        g = yg1Var2;
        yg1 yg1Var3 = new yg1("Final", 2);
        h = yg1Var3;
        i = new yg1[]{yg1Var, yg1Var2, yg1Var3};
    }

    public static yg1 valueOf(String str) {
        return (yg1) Enum.valueOf(yg1.class, str);
    }

    public static yg1[] values() {
        return (yg1[]) i.clone();
    }
}
