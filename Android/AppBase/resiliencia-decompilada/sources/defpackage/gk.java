package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gk {
    public static final gk f;
    public static final gk g;
    public static final gk h;
    public static final /* synthetic */ gk[] i;

    static {
        gk gkVar = new gk("SUSPEND", 0);
        f = gkVar;
        gk gkVar2 = new gk("DROP_OLDEST", 1);
        g = gkVar2;
        gk gkVar3 = new gk("DROP_LATEST", 2);
        h = gkVar3;
        i = new gk[]{gkVar, gkVar2, gkVar3};
    }

    public static gk valueOf(String str) {
        return (gk) Enum.valueOf(gk.class, str);
    }

    public static gk[] values() {
        return (gk[]) i.clone();
    }
}
