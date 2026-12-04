package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class tw1 {
    public static final tw1 f;
    public static final tw1 g;
    public static final tw1 h;
    public static final /* synthetic */ tw1[] i;

    static {
        tw1 tw1Var = new tw1("START", 0);
        f = tw1Var;
        tw1 tw1Var2 = new tw1("STOP", 1);
        g = tw1Var2;
        tw1 tw1Var3 = new tw1("STOP_AND_RESET_REPLAY_CACHE", 2);
        h = tw1Var3;
        i = new tw1[]{tw1Var, tw1Var2, tw1Var3};
    }

    public static tw1 valueOf(String str) {
        return (tw1) Enum.valueOf(tw1.class, str);
    }

    public static tw1[] values() {
        return (tw1[]) i.clone();
    }
}
