package defpackage;

import android.database.SQLException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jt implements zc0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object h;

    public /* synthetic */ jt(lt ltVar, boolean z) {
        this.f = (byte) 0;
        this.h = ltVar;
        this.g = z;
    }

    @Override // defpackage.zc0
    public final Object a() {
        b31 b31VarI;
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object obj = this.h;
        boolean z = this.g;
        switch (b) {
            case 0:
                lt ltVar = (lt) obj;
                String str = z ? "reader" : "writer";
                StringBuilder sb = new StringBuilder();
                sb.append("Timed out attempting to acquire a " + str + " connection.");
                sb.append("\n\nWriter pool:\n");
                ltVar.g.d(sb);
                sb.append("Reader pool:");
                sb.append('\n');
                ltVar.f.d(sb);
                try {
                    rc1.o(sb.toString(), 5);
                    throw null;
                } catch (SQLException e) {
                    e.printStackTrace();
                    return nc2Var;
                }
            case 1:
                zc0 zc0Var = (zc0) obj;
                if (z) {
                    zc0Var.a();
                }
                return nc2Var;
            default:
                n7 n7Var = (n7) obj;
                if (z && (b31VarI = n7Var.i()) != null) {
                    ((rw1) b31VarI).p(nc2Var);
                }
                return nc2Var;
        }
    }

    public /* synthetic */ jt(boolean z, Object obj, byte b) {
        this.f = b;
        this.g = z;
        this.h = obj;
    }
}
