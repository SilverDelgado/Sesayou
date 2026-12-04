package defpackage;

import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fk0 {
    public final LinkedHashMap a;

    public fk0(byte b) {
        switch (b) {
            case 1:
                this.a = new LinkedHashMap(0, 0.75f, true);
                break;
            case 2:
                this.a = new LinkedHashMap();
                break;
            default:
                this.a = new LinkedHashMap();
                break;
        }
    }

    public void a(tn tnVar, kd0 kd0Var) {
        kd0Var.getClass();
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap.containsKey(tnVar)) {
            dk.e(hz1.m("A `initializer` with the same `clazz` has already been added: ", tnVar.b(), "."));
        } else {
            linkedHashMap.put(tnVar, new gf2(tnVar, kd0Var));
        }
    }

    public ek0 b() {
        Collection collectionValues = this.a.values();
        collectionValues.getClass();
        gf2[] gf2VarArr = (gf2[]) collectionValues.toArray(new gf2[0]);
        return new ek0((gf2[]) Arrays.copyOf(gf2VarArr, gf2VarArr.length));
    }
}
