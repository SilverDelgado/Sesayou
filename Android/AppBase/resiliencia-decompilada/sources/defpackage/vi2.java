package defpackage;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 vi2[], still in use, count: 1, list:
  (r0v1 vi2[]) from 0x0038: CONSTRUCTOR (r0v1 vi2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] (LINE:57) call: n60.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(Unknown Source)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vi2 {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');

    public static final /* synthetic */ n60 m;
    public final char f;
    public final char g;

    static {
        m = new n60(vi2VarArr);
    }

    public vi2(char c, char c2) {
        super(str, i);
        this.f = c;
        this.g = c2;
    }

    public static vi2 valueOf(String str) {
        return (vi2) Enum.valueOf(vi2.class, str);
    }

    public static vi2[] values() {
        return (vi2[]) l.clone();
    }
}
