package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hl1 {
    public static final hl1 f;
    public static final hl1 g;
    public static final hl1 h;
    public static final hl1 i;
    public static final hl1 j;
    public static final hl1 k;
    public static final /* synthetic */ hl1[] l;

    static {
        hl1 hl1Var = new hl1("ShutDown", 0);
        f = hl1Var;
        hl1 hl1Var2 = new hl1("ShuttingDown", 1);
        g = hl1Var2;
        hl1 hl1Var3 = new hl1("Inactive", 2);
        h = hl1Var3;
        hl1 hl1Var4 = new hl1("InactivePendingWork", 3);
        i = hl1Var4;
        hl1 hl1Var5 = new hl1("Idle", 4);
        j = hl1Var5;
        hl1 hl1Var6 = new hl1("PendingWork", 5);
        k = hl1Var6;
        l = new hl1[]{hl1Var, hl1Var2, hl1Var3, hl1Var4, hl1Var5, hl1Var6};
    }

    public static hl1 valueOf(String str) {
        return (hl1) Enum.valueOf(hl1.class, str);
    }

    public static hl1[] values() {
        return (hl1[]) l.clone();
    }
}
