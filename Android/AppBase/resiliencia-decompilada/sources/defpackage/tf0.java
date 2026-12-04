package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tf0 {
    public static final tf0 f;
    public static final tf0 g;
    public static final tf0 h;
    public static final /* synthetic */ tf0[] i;

    static {
        tf0 tf0Var = new tf0("None", 0);
        f = tf0Var;
        tf0 tf0Var2 = new tf0("Selection", 1);
        g = tf0Var2;
        tf0 tf0Var3 = new tf0("Cursor", 2);
        h = tf0Var3;
        i = new tf0[]{tf0Var, tf0Var2, tf0Var3};
    }

    public static tf0 valueOf(String str) {
        return (tf0) Enum.valueOf(tf0.class, str);
    }

    public static tf0[] values() {
        return (tf0[]) i.clone();
    }
}
