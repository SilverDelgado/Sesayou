package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zw {
    public static final zw f;
    public static final zw g;
    public static final zw h;
    public static final /* synthetic */ zw[] i;

    static {
        zw zwVar = new zw("CROSSED", 0);
        f = zwVar;
        zw zwVar2 = new zw("NOT_CROSSED", 1);
        g = zwVar2;
        zw zwVar3 = new zw("COLLAPSED", 2);
        h = zwVar3;
        i = new zw[]{zwVar, zwVar2, zwVar3};
    }

    public static zw valueOf(String str) {
        return (zw) Enum.valueOf(zw.class, str);
    }

    public static zw[] values() {
        return (zw[]) i.clone();
    }
}
