package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class i42 extends z32 {
    public final String b;
    public final int c;
    public final kd0 d;

    public i42(Object obj, String str, int i, kd0 kd0Var) {
        super(obj);
        this.b = str;
        this.c = i;
        this.d = kd0Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(this.a);
        sb.append(", label=\"");
        sb.append(this.b);
        sb.append("\", leadingIcon=");
        return hz1.o(sb, this.c, ')');
    }
}
