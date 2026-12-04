package defpackage;

import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteQuery;
import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y7 implements qd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ y7(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // defpackage.qd0
    public final Object o(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.f;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                z7 z7Var = (z7) obj5;
                hb2 hb2VarB = ((ba0) z7Var.e).b((w22) obj, (ya0) obj2, ((wa0) obj3).a, ((xa0) obj4).a);
                if (hb2VarB instanceof hb2) {
                    Object obj6 = hb2VarB.f;
                    obj6.getClass();
                    return (Typeface) obj6;
                }
                ke keVar = new ke(hb2VarB, z7Var.j);
                z7Var.j = keVar;
                Object obj7 = keVar.i;
                obj7.getClass();
                return (Typeface) obj7;
            default:
                SQLiteCursorDriver sQLiteCursorDriver = (SQLiteCursorDriver) obj2;
                String str = (String) obj3;
                SQLiteQuery sQLiteQuery = (SQLiteQuery) obj4;
                sQLiteQuery.getClass();
                wc0 wc0Var = new wc0(sQLiteQuery);
                d22 d22Var = (d22) ((gh1) obj5).g;
                int length = d22Var.i.length;
                for (int i = 1; i < length; i++) {
                    int i2 = d22Var.i[i];
                    if (i2 == 1) {
                        wc0Var.A(i, d22Var.j[i]);
                    } else if (i2 == 2) {
                        wc0Var.o(i, d22Var.k[i]);
                    } else if (i2 == 3) {
                        String str2 = d22Var.l[i];
                        str2.getClass();
                        wc0Var.I(str2, i);
                    } else if (i2 == 4) {
                        byte[] bArr = d22Var.m[i];
                        bArr.getClass();
                        wc0Var.H(i, bArr);
                    } else if (i2 == 5) {
                        wc0Var.m(i);
                    }
                }
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }
}
