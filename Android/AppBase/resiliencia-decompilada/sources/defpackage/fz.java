package defpackage;

import android.app.RemoteAction;
import android.graphics.drawable.Drawable;
import es.uma.seguridad.appbase.modelo.Elemento;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fz implements pd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ fz(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // defpackage.pd0
    public final Object d(Object obj, Object obj2, Object obj3) throws XmlPullParserException, IOException {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object obj4 = this.g;
        switch (b) {
            case 0:
                long j = ((vo) obj).a;
                he0 he0Var = (he0) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= he0Var.e(j) ? 4 : 2;
                }
                if (!he0Var.O(iIntValue & 1, (iIntValue & 19) != 18)) {
                    he0Var.R();
                } else {
                    gz.b(((i42) obj4).c, j, he0Var, (iIntValue << 3) & 112);
                }
                break;
            case 1:
                he0 he0Var2 = (he0) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                if (!he0Var2.O(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    he0Var2.R();
                } else {
                    ((od0) obj4).g(he0Var2, 0);
                }
                break;
            case 2:
                he0 he0Var3 = (he0) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                ((mp) obj).getClass();
                if (!he0Var3.O(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    he0Var3.R();
                } else {
                    m01 m01Var = m01.a;
                    p01 p01VarK = qk.K(m01Var, 16.0f);
                    Elemento elemento = (Elemento) obj4;
                    lp lpVarA = jp.a(wi2.h, o3.r, he0Var3, 0);
                    int iHashCode = Long.hashCode(he0Var3.T);
                    xe1 xe1VarL = he0Var3.l();
                    p01 p01VarI = to1.I(he0Var3, p01VarK);
                    zr.d.getClass();
                    ws wsVar = yr.b;
                    he0Var3.Z();
                    if (he0Var3.S) {
                        he0Var3.k(wsVar);
                    } else {
                        he0Var3.j0();
                    }
                    dw1.z(yr.e, he0Var3, lpVarA);
                    dw1.z(yr.d, he0Var3, xe1VarL);
                    dw1.p(he0Var3, Integer.valueOf(iHashCode), yr.f);
                    dw1.w(he0Var3, yr.g);
                    dw1.z(yr.c, he0Var3, p01VarI);
                    String titulo = elemento.getTitulo();
                    k40 k40Var = lb2.a;
                    t62.b(titulo, null, 0L, 0L, 0L, 0L, 0, false, 0, 0, ((jb2) he0Var3.j(k40Var)).h, he0Var3, 0, 131070);
                    qa1.b(he0Var3, jx1.b(m01Var, 4.0f));
                    t62.b(elemento.getContenido(), null, 0L, 0L, 0L, 0L, 0, false, 0, 0, ((jb2) he0Var3.j(k40Var)).k, he0Var3, 0, 131070);
                    qa1.b(he0Var3, jx1.b(m01Var, 4.0f));
                    t62.b(elemento.getFecha(), null, 0L, 0L, 0L, 0L, 0, false, 0, 0, ((jb2) he0Var3.j(k40Var)).o, he0Var3, 0, 131070);
                    he0Var3.p(true);
                }
                break;
            case 3:
                long j2 = ((vo) obj).a;
                he0 he0Var4 = (he0) obj2;
                int iIntValue4 = ((Number) obj3).intValue();
                if (!he0Var4.O(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    he0Var4.R();
                } else {
                    v01.y.o((Drawable) obj4, he0Var4, 48);
                }
                break;
            default:
                long j3 = ((vo) obj).a;
                he0 he0Var5 = (he0) obj2;
                int iIntValue5 = ((Number) obj3).intValue();
                if (!he0Var5.O(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    he0Var5.R();
                } else {
                    v01.y.p(((RemoteAction) obj4).getIcon(), he0Var5, 48);
                }
                break;
        }
        return nc2Var;
    }
}
