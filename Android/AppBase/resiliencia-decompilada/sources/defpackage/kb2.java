package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kb2 {
    public static final kb2 f;
    public static final /* synthetic */ kb2[] g;

    /* JADX INFO: Fake field, exist only in values array */
    kb2 EF1;

    static {
        kb2 kb2Var = new kb2("BodyLarge", 0);
        kb2 kb2Var2 = new kb2("BodyMedium", 1);
        kb2 kb2Var3 = new kb2("BodySmall", 2);
        kb2 kb2Var4 = new kb2("DisplayLarge", 3);
        kb2 kb2Var5 = new kb2("DisplayMedium", 4);
        kb2 kb2Var6 = new kb2("DisplaySmall", 5);
        kb2 kb2Var7 = new kb2("HeadlineLarge", 6);
        kb2 kb2Var8 = new kb2("HeadlineMedium", 7);
        kb2 kb2Var9 = new kb2("HeadlineSmall", 8);
        kb2 kb2Var10 = new kb2("LabelLarge", 9);
        kb2 kb2Var11 = new kb2("LabelMedium", 10);
        kb2 kb2Var12 = new kb2("LabelSmall", 11);
        kb2 kb2Var13 = new kb2("TitleLarge", 12);
        f = kb2Var13;
        g = new kb2[]{kb2Var, kb2Var2, kb2Var3, kb2Var4, kb2Var5, kb2Var6, kb2Var7, kb2Var8, kb2Var9, kb2Var10, kb2Var11, kb2Var12, kb2Var13, new kb2("TitleMedium", 13), new kb2("TitleSmall", 14), new kb2("BodyLargeEmphasized", 15), new kb2("BodyMediumEmphasized", 16), new kb2("BodySmallEmphasized", 17), new kb2("DisplayLargeEmphasized", 18), new kb2("DisplayMediumEmphasized", 19), new kb2("DisplaySmallEmphasized", 20), new kb2("HeadlineLargeEmphasized", 21), new kb2("HeadlineMediumEmphasized", 22), new kb2("HeadlineSmallEmphasized", 23), new kb2("LabelLargeEmphasized", 24), new kb2("LabelMediumEmphasized", 25), new kb2("LabelSmallEmphasized", 26), new kb2("TitleLargeEmphasized", 27), new kb2("TitleMediumEmphasized", 28), new kb2("TitleSmallEmphasized", 29)};
    }

    public static kb2 valueOf(String str) {
        return (kb2) Enum.valueOf(kb2.class, str);
    }

    public static kb2[] values() {
        return (kb2[]) g.clone();
    }
}
