package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class uw {
    public static final uw f;
    public static final uw g;
    public static final uw h;
    public static final uw i;
    public static final /* synthetic */ uw[] j;

    static {
        uw uwVar = new uw("DEFAULT", 0);
        f = uwVar;
        uw uwVar2 = new uw("LAZY", 1);
        g = uwVar2;
        uw uwVar3 = new uw("ATOMIC", 2);
        h = uwVar3;
        uw uwVar4 = new uw("UNDISPATCHED", 3);
        i = uwVar4;
        j = new uw[]{uwVar, uwVar2, uwVar3, uwVar4};
    }

    public static uw valueOf(String str) {
        return (uw) Enum.valueOf(uw.class, str);
    }

    public static uw[] values() {
        return (uw[]) j.clone();
    }
}
