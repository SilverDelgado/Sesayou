package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class br0 {
    public static final br0 f;
    public static final br0 g;
    public static final br0 h;
    public static final /* synthetic */ br0[] i;

    static {
        br0 br0Var = new br0("InMeasureBlock", 0);
        f = br0Var;
        br0 br0Var2 = new br0("InLayoutBlock", 1);
        g = br0Var2;
        br0 br0Var3 = new br0("NotUsed", 2);
        h = br0Var3;
        i = new br0[]{br0Var, br0Var2, br0Var3};
    }

    public static br0 valueOf(String str) {
        return (br0) Enum.valueOf(br0.class, str);
    }

    public static br0[] values() {
        return (br0[]) i.clone();
    }
}
