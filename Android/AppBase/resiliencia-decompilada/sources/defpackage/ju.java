package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ju {
    public static final ju f;
    public static final ju g;
    public static final /* synthetic */ ju[] h;

    static {
        ju juVar = new ju("VIEW_APPEAR", 0);
        f = juVar;
        ju juVar2 = new ju("VIEW_DISAPPEAR", 1);
        g = juVar2;
        h = new ju[]{juVar, juVar2};
    }

    public static ju valueOf(String str) {
        return (ju) Enum.valueOf(ju.class, str);
    }

    public static ju[] values() {
        return (ju[]) h.clone();
    }
}
