package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fr1 {
    public static final fr1 f;
    public static final fr1 g;
    public static final fr1 h;
    public static final fr1 i;
    public static final fr1 j;
    public static final /* synthetic */ fr1[] k;

    static {
        fr1 fr1Var = new fr1("TopBar", 0);
        f = fr1Var;
        fr1 fr1Var2 = new fr1("MainContent", 1);
        g = fr1Var2;
        fr1 fr1Var3 = new fr1("Snackbar", 2);
        h = fr1Var3;
        fr1 fr1Var4 = new fr1("Fab", 3);
        i = fr1Var4;
        fr1 fr1Var5 = new fr1("BottomBar", 4);
        j = fr1Var5;
        k = new fr1[]{fr1Var, fr1Var2, fr1Var3, fr1Var4, fr1Var5};
    }

    public static fr1 valueOf(String str) {
        return (fr1) Enum.valueOf(fr1.class, str);
    }

    public static fr1[] values() {
        return (fr1[]) k.clone();
    }
}
