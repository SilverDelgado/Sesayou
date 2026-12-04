package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rm0 {
    public static final rm0 f;
    public static final rm0 g;
    public static final /* synthetic */ rm0[] h;

    static {
        rm0 rm0Var = new rm0("Width", 0);
        f = rm0Var;
        rm0 rm0Var2 = new rm0("Height", 1);
        g = rm0Var2;
        h = new rm0[]{rm0Var, rm0Var2};
    }

    public static rm0 valueOf(String str) {
        return (rm0) Enum.valueOf(rm0.class, str);
    }

    public static rm0[] values() {
        return (rm0[]) h.clone();
    }
}
