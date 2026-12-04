package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hu0 {
    private static final /* synthetic */ m60 $ENTRIES;
    private static final /* synthetic */ hu0[] $VALUES;
    public static final fu0 Companion;
    public static final hu0 ON_ANY;
    public static final hu0 ON_CREATE;
    public static final hu0 ON_DESTROY;
    public static final hu0 ON_PAUSE;
    public static final hu0 ON_RESUME;
    public static final hu0 ON_START;
    public static final hu0 ON_STOP;

    static {
        hu0 hu0Var = new hu0("ON_CREATE", 0);
        ON_CREATE = hu0Var;
        hu0 hu0Var2 = new hu0("ON_START", 1);
        ON_START = hu0Var2;
        hu0 hu0Var3 = new hu0("ON_RESUME", 2);
        ON_RESUME = hu0Var3;
        hu0 hu0Var4 = new hu0("ON_PAUSE", 3);
        ON_PAUSE = hu0Var4;
        hu0 hu0Var5 = new hu0("ON_STOP", 4);
        ON_STOP = hu0Var5;
        hu0 hu0Var6 = new hu0("ON_DESTROY", 5);
        ON_DESTROY = hu0Var6;
        hu0 hu0Var7 = new hu0("ON_ANY", 6);
        ON_ANY = hu0Var7;
        hu0[] hu0VarArr = {hu0Var, hu0Var2, hu0Var3, hu0Var4, hu0Var5, hu0Var6, hu0Var7};
        $VALUES = hu0VarArr;
        $ENTRIES = new n60(hu0VarArr);
        Companion = new fu0();
    }

    public static hu0 valueOf(String str) {
        return (hu0) Enum.valueOf(hu0.class, str);
    }

    public static hu0[] values() {
        return (hu0[]) $VALUES.clone();
    }

    public final iu0 a() {
        switch (gu0.a[ordinal()]) {
            case 1:
            case 2:
                return iu0.h;
            case 3:
            case 4:
                return iu0.i;
            case 5:
                return iu0.j;
            case 6:
                return iu0.f;
            case 7:
                throw new IllegalArgumentException(this + " has no target state");
            default:
                dk.n();
                return null;
        }
    }
}
