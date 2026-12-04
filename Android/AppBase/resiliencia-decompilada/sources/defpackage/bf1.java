package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bf1 extends f0 {
    public final /* synthetic */ byte f;
    public final we1 g;

    public /* synthetic */ bf1(we1 we1Var, byte b) {
        this.f = b;
        this.g = we1Var;
    }

    @Override // defpackage.f0
    public final int a() {
        byte b = this.f;
        we1 we1Var = this.g;
        switch (b) {
            case 0:
                break;
        }
        return we1Var.j;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        byte b = this.f;
        we1 we1Var = this.g;
        switch (b) {
            case 0:
                we1Var.clear();
                break;
            default:
                we1Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = entry.getKey();
                    we1 we1Var = this.g;
                    Object obj2 = we1Var.get(key);
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && we1Var.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            default:
                return this.g.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.f;
        we1 we1Var = this.g;
        switch (b) {
            case 0:
                return new cf1(we1Var);
            default:
                fa2[] fa2VarArr = new fa2[8];
                for (int i = 0; i < 8; i++) {
                    fa2VarArr[i] = new ga2((byte) 1);
                }
                return new df1(we1Var, fa2VarArr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.g.remove(entry.getKey(), entry.getValue());
            default:
                we1 we1Var = this.g;
                if (!we1Var.containsKey(obj)) {
                    return false;
                }
                we1Var.remove(obj);
                return true;
        }
    }
}
