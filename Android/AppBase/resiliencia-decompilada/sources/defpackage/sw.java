package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sw {
    public static final sw f;
    public static final sw g;
    public static final sw h;
    public static final /* synthetic */ sw[] i;

    static {
        sw swVar = new sw("COROUTINE_SUSPENDED", 0);
        f = swVar;
        sw swVar2 = new sw("UNDECIDED", 1);
        g = swVar2;
        sw swVar3 = new sw("RESUMED", 2);
        h = swVar3;
        i = new sw[]{swVar, swVar2, swVar3};
    }

    public static sw valueOf(String str) {
        return (sw) Enum.valueOf(sw.class, str);
    }

    public static sw[] values() {
        return (sw[]) i.clone();
    }
}
