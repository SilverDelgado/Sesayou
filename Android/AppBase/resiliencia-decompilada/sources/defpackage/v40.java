package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v40 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ String g;

    public /* synthetic */ v40(String str, byte b) {
        this.f = b;
        this.g = str;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) throws Exception {
        byte b = this.f;
        String str = this.g;
        switch (b) {
            case 0:
                kp1 kp1Var = (kp1) obj;
                kp1Var.getClass();
                mp1 mp1VarU = kp1Var.U("DELETE FROM elementos WHERE propietario = ?");
                try {
                    mp1VarU.g(str, 1);
                    mp1VarU.K();
                    return nc2.a;
                } finally {
                    mp1VarU.close();
                }
            case 1:
                kp1 kp1Var2 = (kp1) obj;
                kp1Var2.getClass();
                mp1 mp1VarU2 = kp1Var2.U("SELECT * FROM elementos WHERE propietario = ? ORDER BY fecha DESC");
                try {
                    mp1VarU2.g(str, 1);
                    int iF = t61.f(mp1VarU2, "id");
                    int iF2 = t61.f(mp1VarU2, "titulo");
                    int iF3 = t61.f(mp1VarU2, "contenido");
                    int iF4 = t61.f(mp1VarU2, "fecha");
                    int iF5 = t61.f(mp1VarU2, "propietario");
                    ArrayList arrayList = new ArrayList();
                    while (mp1VarU2.K()) {
                        arrayList.add(new x40((int) mp1VarU2.getLong(iF), mp1VarU2.h(iF2), mp1VarU2.h(iF3), mp1VarU2.h(iF4), mp1VarU2.h(iF5)));
                    }
                    mp1VarU2.close();
                    return arrayList;
                } catch (Throwable th) {
                    mp1VarU2.close();
                    throw th;
                }
            default:
                String str2 = (String) obj;
                str2.getClass();
                if (p02.O(str2)) {
                    return str2.length() < str.length() ? str : str2;
                }
                return str.concat(str2);
        }
    }
}
