package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class q71 {
    public static final q71 f;
    public static final q71 g;
    public static final q71 h;
    public static final /* synthetic */ q71[] i;

    static {
        q71 q71Var = new q71("NO_OP", 0);
        f = q71Var;
        q71 q71Var2 = new q71("ADD", 1);
        g = q71Var2;
        q71 q71Var3 = new q71("REMOVE", 2);
        h = q71Var3;
        i = new q71[]{q71Var, q71Var2, q71Var3};
    }

    public static q71 valueOf(String str) {
        return (q71) Enum.valueOf(q71.class, str);
    }

    public static q71[] values() {
        return (q71[]) i.clone();
    }
}
