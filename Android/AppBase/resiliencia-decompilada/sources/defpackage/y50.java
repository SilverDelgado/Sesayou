package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class y50 {
    public static final y50 f;
    public static final y50 g;
    public static final y50 h;
    public static final /* synthetic */ y50[] i;

    static {
        y50 y50Var = new y50("PreEnter", 0);
        f = y50Var;
        y50 y50Var2 = new y50("Visible", 1);
        g = y50Var2;
        y50 y50Var3 = new y50("PostExit", 2);
        h = y50Var3;
        i = new y50[]{y50Var, y50Var2, y50Var3};
    }

    public static y50 valueOf(String str) {
        return (y50) Enum.valueOf(y50.class, str);
    }

    public static y50[] values() {
        return (y50[]) i.clone();
    }
}
