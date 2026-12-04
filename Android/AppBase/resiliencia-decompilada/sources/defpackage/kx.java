package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kx {
    public static final kx f;
    public static final kx g;
    public static final kx h;
    public static final /* synthetic */ kx[] i;

    static {
        kx kxVar = new kx("None", 0);
        f = kxVar;
        kx kxVar2 = new kx("Cancelled", 1);
        g = kxVar2;
        kx kxVar3 = new kx("Redirected", 2);
        h = kxVar3;
        i = new kx[]{kxVar, kxVar2, kxVar3, new kx("RedirectCancelled", 3)};
    }

    public static kx valueOf(String str) {
        return (kx) Enum.valueOf(kx.class, str);
    }

    public static kx[] values() {
        return (kx[]) i.clone();
    }
}
