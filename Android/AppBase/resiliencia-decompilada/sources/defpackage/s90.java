package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s90 {
    public static final s90 f;
    public static final s90 g;
    public static final s90 h;
    public static final /* synthetic */ s90[] i;

    static {
        s90 s90Var = new s90("Active", 0);
        f = s90Var;
        s90 s90Var2 = new s90("ActiveParent", 1);
        g = s90Var2;
        s90 s90Var3 = new s90("Captured", 2);
        s90 s90Var4 = new s90("Inactive", 3);
        h = s90Var4;
        i = new s90[]{s90Var, s90Var2, s90Var3, s90Var4};
    }

    public static s90 valueOf(String str) {
        return (s90) Enum.valueOf(s90.class, str);
    }

    public static s90[] values() {
        return (s90[]) i.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return false;
                }
                dk.n();
                return false;
            }
        }
        return true;
    }
}
