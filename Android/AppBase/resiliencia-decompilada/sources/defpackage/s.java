package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s implements KSerializer {
    public Object a() {
        return new ArrayList();
    }

    public int b(Object obj) {
        bj1 bj1Var = (bj1) obj;
        bj1Var.getClass();
        return bj1Var.d();
    }

    public Iterator c(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.iterator();
    }

    public int d(Object obj) {
        Collection collection = (Collection) obj;
        collection.getClass();
        return collection.size();
    }

    @Override // kotlinx.serialization.KSerializer
    public Object deserialize(Decoder decoder) {
        return e(decoder);
    }

    public final Object e(Decoder decoder) {
        Object objA = a();
        int iB = b(objA);
        ls lsVarA = decoder.a(getDescriptor());
        while (true) {
            int iK = lsVarA.k(getDescriptor());
            if (iK == -1) {
                lsVarA.b(getDescriptor());
                return h(objA);
            }
            f(lsVarA, iK + iB, objA);
        }
    }

    public abstract void f(ls lsVar, int i, Object obj);

    public Object g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        oi oiVar = new oi();
        oiVar.a = zArr;
        oiVar.b = zArr.length;
        oiVar.b(10);
        return oiVar;
    }

    public Object h(Object obj) {
        bj1 bj1Var = (bj1) obj;
        bj1Var.getClass();
        return bj1Var.a();
    }
}
