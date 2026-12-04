package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pw {
    public static final pw f;
    public static final pw g;
    public static final pw h;
    public static final pw i;
    public static final pw j;
    public static final /* synthetic */ pw[] k;

    static {
        pw pwVar = new pw("CPU_ACQUIRED", 0);
        f = pwVar;
        pw pwVar2 = new pw("BLOCKING", 1);
        g = pwVar2;
        pw pwVar3 = new pw("PARKING", 2);
        h = pwVar3;
        pw pwVar4 = new pw("DORMANT", 3);
        i = pwVar4;
        pw pwVar5 = new pw("TERMINATED", 4);
        j = pwVar5;
        k = new pw[]{pwVar, pwVar2, pwVar3, pwVar4, pwVar5};
    }

    public static pw valueOf(String str) {
        return (pw) Enum.valueOf(pw.class, str);
    }

    public static pw[] values() {
        return (pw[]) k.clone();
    }
}
