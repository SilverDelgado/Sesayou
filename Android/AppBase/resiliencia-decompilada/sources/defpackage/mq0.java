package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mq0 {
    public static final mq0 f;
    public static final mq0 g;
    public static final /* synthetic */ mq0[] h;

    static {
        mq0 mq0Var = new mq0("Ltr", 0);
        f = mq0Var;
        mq0 mq0Var2 = new mq0("Rtl", 1);
        g = mq0Var2;
        h = new mq0[]{mq0Var, mq0Var2};
    }

    public static mq0 valueOf(String str) {
        return (mq0) Enum.valueOf(mq0.class, str);
    }

    public static mq0[] values() {
        return (mq0[]) h.clone();
    }
}
