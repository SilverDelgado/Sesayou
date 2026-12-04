package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class f20 {
    public static final f20 f;
    public static final f20 g;
    public static final f20 h;
    public static final f20 i;
    public static final /* synthetic */ f20[] j;

    static {
        f20 f20Var = new f20("Up", 0);
        f = f20Var;
        f20 f20Var2 = new f20("Drag", 1);
        g = f20Var2;
        f20 f20Var3 = new f20("Timeout", 2);
        h = f20Var3;
        f20 f20Var4 = new f20("Cancel", 3);
        i = f20Var4;
        j = new f20[]{f20Var, f20Var2, f20Var3, f20Var4};
    }

    public static f20 valueOf(String str) {
        return (f20) Enum.valueOf(f20.class, str);
    }

    public static f20[] values() {
        return (f20[]) j.clone();
    }
}
