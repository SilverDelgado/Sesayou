package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rf0 {
    public static final rf0 f;
    public static final rf0 g;
    public static final rf0 h;
    public static final /* synthetic */ rf0[] i;

    static {
        rf0 rf0Var = new rf0("Cursor", 0);
        f = rf0Var;
        rf0 rf0Var2 = new rf0("SelectionStart", 1);
        g = rf0Var2;
        rf0 rf0Var3 = new rf0("SelectionEnd", 2);
        h = rf0Var3;
        i = new rf0[]{rf0Var, rf0Var2, rf0Var3};
    }

    public static rf0 valueOf(String str) {
        return (rf0) Enum.valueOf(rf0.class, str);
    }

    public static rf0[] values() {
        return (rf0[]) i.clone();
    }
}
