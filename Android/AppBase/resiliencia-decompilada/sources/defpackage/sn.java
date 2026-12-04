package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sn {
    public static final sn f;
    public static final sn g;
    public static final sn h;
    public static final /* synthetic */ sn[] i;

    static {
        sn snVar = new sn("NONE", 0);
        f = snVar;
        sn snVar2 = new sn("ALL_JSON_OBJECTS", 1);
        g = snVar2;
        sn snVar3 = new sn("POLYMORPHIC", 2);
        h = snVar3;
        i = new sn[]{snVar, snVar2, snVar3};
    }

    public static sn valueOf(String str) {
        return (sn) Enum.valueOf(sn.class, str);
    }

    public static sn[] values() {
        return (sn[]) i.clone();
    }
}
