package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class kb {
    public static final kb f;
    public static final kb g;
    public static final /* synthetic */ kb[] h;

    static {
        kb kbVar = new kb("BoundReached", 0);
        f = kbVar;
        kb kbVar2 = new kb("Finished", 1);
        g = kbVar2;
        h = new kb[]{kbVar, kbVar2};
    }

    public static kb valueOf(String str) {
        return (kb) Enum.valueOf(kb.class, str);
    }

    public static kb[] values() {
        return (kb[]) h.clone();
    }
}
