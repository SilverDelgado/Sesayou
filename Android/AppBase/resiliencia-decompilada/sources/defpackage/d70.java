package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class d70 {
    public static final d70 b = new d70(new s92((h70) null, (gr1) null, (LinkedHashMap) null, 127));
    public static final d70 c = new d70(new s92((h70) null, (gr1) null, (LinkedHashMap) null, 95));
    public final s92 a;

    public d70(s92 s92Var) {
        this.a = s92Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d70) && ((d70) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "ExitTransition.None";
        }
        if (equals(c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        s92 s92Var = this.a;
        h70 h70Var = s92Var.a;
        sb.append(h70Var != null ? h70Var.toString() : null);
        sb.append(",\nSlide - null,\nShrink - null,\nScale - ");
        gr1 gr1Var = s92Var.b;
        sb.append(gr1Var != null ? gr1Var.toString() : null);
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(s92Var.c);
        return sb.toString();
    }
}
