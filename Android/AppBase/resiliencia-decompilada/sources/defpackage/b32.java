package defpackage;

import java.util.AbstractSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class b32 {
    public final Map a;
    public final Set b;
    public final Set c;

    public b32(Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        abstractSet.getClass();
        this.a = map;
        this.b = abstractSet;
        this.c = abstractSet2;
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b32)) {
            return false;
        }
        b32 b32Var = (b32) obj;
        if (!this.a.equals(b32Var.a) || !this.b.equals(b32Var.b)) {
            return false;
        }
        Set set2 = this.c;
        if (set2 == null || (set = b32Var.c) == null) {
            return true;
        }
        return set2.equals(set);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + 575954464) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n            |TableInfo {\n            |    name = 'elementos',\n            |    columns = {");
        sb.append(oa1.e(oo.t0(this.a.values(), new u90((byte) 11))));
        sb.append("\n            |    foreignKeys = {");
        sb.append(oa1.e(this.b));
        sb.append("\n            |    indices = {");
        Set set = this.c;
        sb.append(oa1.e(set != null ? oo.t0(set, new u90((byte) 12)) : t50.f));
        sb.append("\n            |}\n        ");
        return q02.y(sb.toString());
    }
}
