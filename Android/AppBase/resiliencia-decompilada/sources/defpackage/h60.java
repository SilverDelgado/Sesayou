package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class h60 {
    public static final h60 b = new h60(new s92((h70) null, (gr1) (0 == true ? 1 : 0), (LinkedHashMap) (0 == true ? 1 : 0), 127));
    public final s92 a;

    public h60(s92 s92Var) {
        this.a = s92Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof h60) && ((h60) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        s92 s92Var = this.a;
        h70 h70Var = s92Var.a;
        sb.append(h70Var != null ? h70Var.toString() : null);
        sb.append(",\nSlide - null,\nShrink - null,\nScale - ");
        gr1 gr1Var = s92Var.b;
        sb.append(gr1Var != null ? gr1Var.toString() : null);
        return sb.toString();
    }
}
