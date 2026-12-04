package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lw1 {
    public static final lw1 f;
    public static final lw1 g;
    public static final lw1 h;
    public static final /* synthetic */ lw1[] i;

    /* JADX INFO: Fake field, exist only in values array */
    lw1 EF0;

    static {
        lw1 lw1Var = new lw1("CornerExtraExtraLarge", 0);
        lw1 lw1Var2 = new lw1("CornerExtraLarge", 1);
        lw1 lw1Var3 = new lw1("CornerExtraLargeIncreased", 2);
        lw1 lw1Var4 = new lw1("CornerExtraLargeTop", 3);
        lw1 lw1Var5 = new lw1("CornerExtraSmall", 4);
        f = lw1Var5;
        lw1 lw1Var6 = new lw1("CornerExtraSmallTop", 5);
        lw1 lw1Var7 = new lw1("CornerFull", 6);
        g = lw1Var7;
        lw1 lw1Var8 = new lw1("CornerLarge", 7);
        lw1 lw1Var9 = new lw1("CornerLargeEnd", 8);
        lw1 lw1Var10 = new lw1("CornerLargeIncreased", 9);
        lw1 lw1Var11 = new lw1("CornerLargeStart", 10);
        lw1 lw1Var12 = new lw1("CornerLargeTop", 11);
        lw1 lw1Var13 = new lw1("CornerMedium", 12);
        h = lw1Var13;
        i = new lw1[]{lw1Var, lw1Var2, lw1Var3, lw1Var4, lw1Var5, lw1Var6, lw1Var7, lw1Var8, lw1Var9, lw1Var10, lw1Var11, lw1Var12, lw1Var13, new lw1("CornerNone", 13), new lw1("CornerSmall", 14)};
    }

    public static lw1 valueOf(String str) {
        return (lw1) Enum.valueOf(lw1.class, str);
    }

    public static lw1[] values() {
        return (lw1[]) i.clone();
    }
}
