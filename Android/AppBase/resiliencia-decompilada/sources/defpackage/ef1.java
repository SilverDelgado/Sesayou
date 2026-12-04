package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ef1 extends q0 {
    public final /* synthetic */ byte f;
    public final ye1 g;

    public /* synthetic */ ef1(ye1 ye1Var, byte b) {
        this.f = b;
        this.g = ye1Var;
    }

    @Override // defpackage.r
    public final int a() {
        byte b = this.f;
        ye1 ye1Var = this.g;
        switch (b) {
            case 0:
                break;
        }
        return ye1Var.g;
    }

    @Override // defpackage.r, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.f;
        ye1 ye1Var = this.g;
        switch (b) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object obj2 = ye1Var.get(entry.getKey());
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && ye1Var.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            default:
                return ye1Var.containsKey(obj);
        }
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.f;
        ye1 ye1Var = this.g;
        switch (b) {
            case 0:
                ea2 ea2Var = ye1Var.f;
                fa2[] fa2VarArr = new fa2[8];
                for (int i = 0; i < 8; i++) {
                    fa2VarArr[i] = new ga2((byte) 0);
                }
                return new ff1(ea2Var, fa2VarArr);
            default:
                ea2 ea2Var2 = ye1Var.f;
                fa2[] fa2VarArr2 = new fa2[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    fa2VarArr2[i2] = new ga2((byte) 1);
                }
                return new ff1(ea2Var2, fa2VarArr2);
        }
    }
}
