package defpackage;

import android.graphics.Paint;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h7 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ h7(ix ixVar, z71 z71Var, i62 i62Var, bu0 bu0Var, xy1 xy1Var) {
        this.f = (byte) 3;
        this.h = ixVar;
        this.i = z71Var;
        this.g = i62Var;
        this.j = bu0Var;
        this.k = xy1Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        List listSubList;
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.k;
        Object obj3 = this.j;
        Object obj4 = this.g;
        Object obj5 = this.i;
        Object obj6 = this.h;
        switch (b) {
            case 0:
                cu0 cu0Var = (cu0) obj;
                vt0 vt0Var = ((n7) obj6).a;
                cu0Var.h = (i62) obj4;
                cu0Var.i = (wi0) obj5;
                cu0Var.c = (ia) obj3;
                cu0Var.d = (kd0) obj2;
                cu0Var.e = vt0Var != null ? vt0Var.u : null;
                cu0Var.f = vt0Var != null ? vt0Var.v : null;
                cu0Var.g = vt0Var != null ? (ye2) wa2.i(vt0Var, xs.t) : null;
                return nc2Var;
            case 1:
                j00 j00Var = (j00) obj4;
                yl1 yl1Var = (yl1) obj6;
                vl1 vl1Var = (vl1) obj5;
                us1 us1Var = (us1) obj3;
                ul1 ul1Var = (ul1) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                f11 f11VarG = j00.g((ik) j00Var.f);
                if (f11VarG != null) {
                    j00Var.h(f11VarG);
                    f11 f11VarA = ((f11) yl1Var.f).a(f11VarG);
                    yl1Var.f = f11VarA;
                    float fI = us1Var.i(us1Var.e(f11VarA.a));
                    vl1Var.f = fI;
                    ul1Var.f = !to1.D(fI - fFloatValue);
                }
                return Boolean.valueOf(f11VarG != null);
            case 2:
                ArrayList arrayList = (ArrayList) obj6;
                wl1 wl1Var = (wl1) obj5;
                e41 e41Var = (e41) obj3;
                Bundle bundle = (Bundle) obj2;
                w31 w31Var = (w31) obj;
                w31Var.getClass();
                ((ul1) obj4).f = true;
                int iIndexOf = arrayList.indexOf(w31Var);
                if (iIndexOf != -1) {
                    int i = iIndexOf + 1;
                    listSubList = arrayList.subList(wl1Var.f, i);
                    wl1Var.f = i;
                } else {
                    listSubList = t50.f;
                }
                e41Var.a(w31Var.g, bundle, w31Var, listSubList);
                return nc2Var;
            default:
                z71 z71Var = (z71) obj5;
                i62 i62Var = (i62) obj4;
                bu0 bu0Var = (bu0) obj3;
                xy1 xy1Var = (xy1) obj2;
                fr0 fr0Var = (fr0) obj;
                fr0Var.a();
                hm hmVar = fr0Var.f;
                float fG = ((ix) obj6).c.g();
                if (fG != 0.0f) {
                    long j = i62Var.b;
                    int i2 = d72.c;
                    int iR = z71Var.r((int) (j >> 32));
                    x62 x62VarD = bu0Var.d();
                    rl1 rl1VarC = x62VarD != null ? x62VarD.a.c(iR) : new rl1(0.0f, 0.0f, 0.0f, 0.0f);
                    float fFloor = (float) Math.floor(fr0Var.y(2.0f));
                    if (fFloor < 1.0f) {
                        fFloor = 1.0f;
                    }
                    float f = fFloor / 2.0f;
                    float f2 = rl1VarC.a + f;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (hmVar.d() >> 32)) - f;
                    if (f2 > fIntBitsToFloat) {
                        f2 = fIntBitsToFloat;
                    }
                    if (f2 >= f) {
                        f = f2;
                    }
                    float fFloor2 = ((int) fFloor) % 2 == 1 ? ((float) Math.floor(f)) + 0.5f : (float) Math.rint(f);
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(rl1VarC.b)) & 4294967295L);
                    long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fFloor2)) << 32) | (((long) Float.floatToRawIntBits(rl1VarC.d)) & 4294967295L);
                    fm fmVar = hmVar.f.c;
                    s7 s7VarH = hmVar.i;
                    if (s7VarH == null) {
                        s7VarH = d91.h();
                        s7VarH.k(1);
                        hmVar.i = s7VarH;
                    }
                    Paint paint = (Paint) s7VarH.c;
                    xy1Var.a(fG, hmVar.d(), s7VarH);
                    if (!sm.d((ii) s7VarH.e, null)) {
                        s7VarH.h(null);
                    }
                    if (s7VarH.b != 3) {
                        s7VarH.f(3);
                    }
                    if (paint.getStrokeWidth() != fFloor) {
                        paint.setStrokeWidth(fFloor);
                    }
                    if (paint.getStrokeMiter() != 4.0f) {
                        paint.setStrokeMiter(4.0f);
                    }
                    if (s7VarH.b() != 0) {
                        s7VarH.i(0);
                    }
                    if (s7VarH.c() != 0) {
                        s7VarH.j(0);
                    }
                    if (!paint.isFilterBitmap()) {
                        paint.setFilterBitmap(true);
                    }
                    fmVar.m(jFloatToRawIntBits, jFloatToRawIntBits2, s7VarH);
                }
                return nc2Var;
        }
    }

    public /* synthetic */ h7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
        this.j = obj4;
        this.k = obj5;
    }
}
