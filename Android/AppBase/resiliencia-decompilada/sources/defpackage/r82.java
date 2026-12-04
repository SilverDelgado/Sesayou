package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class r82 {
    public static final r82 f;
    public static final r82 g;
    public static final r82 h;
    public static final /* synthetic */ r82[] i;

    static {
        r82 r82Var = new r82("Uninitialized", 0);
        f = r82Var;
        r82 r82Var2 = new r82("Detached", 1);
        g = r82Var2;
        r82 r82Var3 = new r82("Attached", 2);
        h = r82Var3;
        i = new r82[]{r82Var, r82Var2, r82Var3};
    }

    public static r82 valueOf(String str) {
        return (r82) Enum.valueOf(r82.class, str);
    }

    public static r82[] values() {
        return (r82[]) i.clone();
    }
}
