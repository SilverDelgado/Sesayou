package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z92 {
    public static final z92 f;
    public static final z92 g;
    public static final z92 h;
    public static final /* synthetic */ z92[] i;

    static {
        z92 z92Var = new z92("ContinueTraversal", 0);
        f = z92Var;
        z92 z92Var2 = new z92("SkipSubtreeAndContinueTraversal", 1);
        g = z92Var2;
        z92 z92Var3 = new z92("CancelTraversal", 2);
        h = z92Var3;
        i = new z92[]{z92Var, z92Var2, z92Var3};
    }

    public static z92 valueOf(String str) {
        return (z92) Enum.valueOf(z92.class, str);
    }

    public static z92[] values() {
        return (z92[]) i.clone();
    }
}
