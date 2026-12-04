package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s8 implements Comparator {
    public final /* synthetic */ byte a;

    public /* synthetic */ s8(byte b) {
        this.a = b;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return sm.j(((hj1) obj2).a ? 1 : 0, ((hj1) obj).a ? 1 : 0);
            case 1:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 2:
                return sm.j(((bn0) obj).b, ((bn0) obj2).b);
            case 3:
                am0 am0Var = (am0) obj;
                am0 am0Var2 = (am0) obj2;
                return (am0Var.g - am0Var.f) - (am0Var2.g - am0Var2.f);
            case 4:
                dr0 dr0Var = (dr0) obj;
                dr0 dr0Var2 = (dr0) obj2;
                float f = dr0Var.K.p.J;
                float f2 = dr0Var2.K.p.J;
                return f == f2 ? sm.j(dr0Var.v(), dr0Var2.v()) : Float.compare(f, f2);
            default:
                return sm.j(((ht0) obj).a, ((ht0) obj2).a);
        }
    }
}
