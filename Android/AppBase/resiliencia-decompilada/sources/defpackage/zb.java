package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zb {
    public static final zb f;
    public static final zb g;
    public static final zb h;
    public static final zb i;
    public static final zb j;
    public static final zb k;
    public static final zb l;
    public static final /* synthetic */ zb[] m;

    static {
        zb zbVar = new zb("Paragraph", 0);
        f = zbVar;
        zb zbVar2 = new zb("Span", 1);
        g = zbVar2;
        zb zbVar3 = new zb("VerbatimTts", 2);
        h = zbVar3;
        zb zbVar4 = new zb("Url", 3);
        i = zbVar4;
        zb zbVar5 = new zb("Link", 4);
        j = zbVar5;
        zb zbVar6 = new zb("Clickable", 5);
        k = zbVar6;
        zb zbVar7 = new zb("String", 6);
        l = zbVar7;
        m = new zb[]{zbVar, zbVar2, zbVar3, zbVar4, zbVar5, zbVar6, zbVar7};
    }

    public static zb valueOf(String str) {
        return (zb) Enum.valueOf(zb.class, str);
    }

    public static zb[] values() {
        return (zb[]) m.clone();
    }
}
