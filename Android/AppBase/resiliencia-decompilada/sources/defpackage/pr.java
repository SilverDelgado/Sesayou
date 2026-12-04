package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pr extends RuntimeException {
    public final q21 f;
    public final q21 g;
    public final c21 h;
    public final int i;

    public pr(q21 q21Var, q21 q21Var2, c21 c21Var, int i, Exception exc) {
        super(exc);
        this.f = q21Var;
        this.g = q21Var2;
        this.h = c21Var;
        this.i = i;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        List listC;
        List listV0;
        StringBuilder sb = new StringBuilder("\n            |Failed to execute op number ");
        sb.append(this.i);
        sb.append(":\n            |");
        ov1 ov1VarM = ec1.m(new or(this, null));
        if (ov1VarM.hasNext()) {
            Object next = ov1VarM.next();
            if (ov1VarM.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (ov1VarM.hasNext()) {
                    arrayList.add(ov1VarM.next());
                }
                listC = arrayList;
            } else {
                listC = d91.C(next);
            }
        } else {
            listC = t50.f;
        }
        int size = listC.size();
        if (50 >= size) {
            listV0 = oo.v0(listC);
        } else {
            ArrayList arrayList2 = new ArrayList(50);
            if (listC instanceof RandomAccess) {
                for (int i = size - 50; i < size; i++) {
                    arrayList2.add(listC.get(i));
                }
            } else {
                ListIterator listIterator = listC.listIterator(size - 50);
                while (listIterator.hasNext()) {
                    arrayList2.add(listIterator.next());
                }
            }
            listV0 = arrayList2;
        }
        sb.append(oo.l0(listV0, "\n", null, null, null, 62));
        sb.append("\n            ");
        return q02.y(sb.toString());
    }
}
