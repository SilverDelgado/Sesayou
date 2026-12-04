package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qm1 {
    public static final qm1 f;
    public static final /* synthetic */ qm1[] g;

    static {
        qm1 qm1Var = new qm1("Restart", 0);
        f = qm1Var;
        g = new qm1[]{qm1Var, new qm1("Reverse", 1)};
    }

    public static qm1 valueOf(String str) {
        return (qm1) Enum.valueOf(qm1.class, str);
    }

    public static qm1[] values() {
        return (qm1[]) g.clone();
    }
}
