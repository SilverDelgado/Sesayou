package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class b22 {
    public static final b22 f;
    public static final b22 g;
    public static final b22 h;
    public static final b22 i;
    public static final b22 j;
    public static final /* synthetic */ b22[] k;

    static {
        b22 b22Var = new b22("END", 0);
        f = b22Var;
        b22 b22Var2 = new b22("ROLLBACK", 1);
        g = b22Var2;
        b22 b22Var3 = new b22("BEGIN_EXCLUSIVE", 2);
        h = b22Var3;
        b22 b22Var4 = new b22("BEGIN_IMMEDIATE", 3);
        i = b22Var4;
        b22 b22Var5 = new b22("BEGIN_DEFERRED", 4);
        j = b22Var5;
        k = new b22[]{b22Var, b22Var2, b22Var3, b22Var4, b22Var5};
    }

    public static b22 valueOf(String str) {
        return (b22) Enum.valueOf(b22.class, str);
    }

    public static b22[] values() {
        return (b22[]) k.clone();
    }
}
