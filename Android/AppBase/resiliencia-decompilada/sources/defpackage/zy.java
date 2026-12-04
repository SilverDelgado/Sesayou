package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class zy implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ zy(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, op0] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r8v3, types: [q21] */
    /* JADX WARN: Type inference failed for: r9v2, types: [q21] */
    @Override // defpackage.zc0
    public final Object a() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                v82 v82Var = ((cx1) obj).h;
                return new vo(to1.G(n40.b.b(0.0f), v82Var.a, v82Var.b));
            default:
                ArrayList arrayList = ((ke0) obj).a;
                x21 x21Var = new x21(arrayList.size());
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    ?? r4 = (op0) arrayList.get(i);
                    Object obj2 = r4.b;
                    int i2 = r4.a;
                    Object un0Var = obj2 != null ? new un0(Integer.valueOf(i2), r4.b) : Integer.valueOf(i2);
                    int iF = x21Var.f(un0Var);
                    boolean z = iF < 0;
                    Object obj3 = z ? null : x21Var.c[iF];
                    if (obj3 != null) {
                        if (obj3 instanceof q21) {
                            ?? r8 = (q21) obj3;
                            r8.a(r4);
                            r4 = r8;
                        } else {
                            Object[] objArr = n71.a;
                            ?? q21Var = new q21(2);
                            q21Var.a(obj3);
                            q21Var.a(r4);
                            r4 = q21Var;
                        }
                    }
                    if (z) {
                        int i3 = ~iF;
                        x21Var.b[i3] = un0Var;
                        x21Var.c[i3] = r4;
                    } else {
                        x21Var.c[iF] = r4;
                    }
                }
                return new v11(x21Var);
        }
    }
}
