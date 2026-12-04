package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class w8 extends o01 implements ts, v30, jq0 {
    public boolean B;
    public jo1 D;
    public ko1 E;
    public final f21 t;
    public final boolean u;
    public final float v;
    public final sz w;
    public final rz x;
    public nn y;
    public float z;
    public long A = 0;
    public final q21 C = new q21();

    public w8(f21 f21Var, boolean z, float f, sz szVar, rz rzVar) {
        this.t = f21Var;
        this.u = z;
        this.v = f;
        this.w = szVar;
        this.x = rzVar;
    }

    public final void E0(aj1 aj1Var) {
        ko1 ko1Var;
        if (!(aj1Var instanceof yi1)) {
            if (aj1Var instanceof zi1) {
                ko1 ko1Var2 = this.E;
                if (ko1Var2 != null) {
                    ko1Var2.d();
                    return;
                }
                return;
            }
            if (!(aj1Var instanceof xi1) || (ko1Var = this.E) == null) {
                return;
            }
            ko1Var.d();
            return;
        }
        yi1 yi1Var = (yi1) aj1Var;
        long j = this.A;
        float f = this.z;
        jo1 jo1Var = this.D;
        byte b = 0;
        if (jo1Var == null) {
            Object obj = (View) wa2.i(this, r5.f);
            while (!(obj instanceof ViewGroup)) {
                ViewParent parent = ((View) obj).getParent();
                if (!(parent instanceof View)) {
                    h81.f(obj, ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?", "Couldn't find a valid parent for ");
                    return;
                }
                obj = parent;
            }
            ViewGroup viewGroup = (ViewGroup) obj;
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    jo1 jo1Var2 = new jo1(viewGroup.getContext());
                    viewGroup.addView(jo1Var2);
                    jo1Var = jo1Var2;
                    break;
                } else {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt instanceof jo1) {
                        jo1Var = (jo1) childAt;
                        break;
                    }
                    i++;
                }
            }
            this.D = jo1Var;
        }
        ArrayList arrayList = jo1Var.g;
        c81 c81Var = jo1Var.i;
        LinkedHashMap linkedHashMap = (LinkedHashMap) c81Var.g;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) c81Var.g;
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) c81Var.h;
        ko1 ko1Var3 = (ko1) linkedHashMap.get(this);
        if (ko1Var3 == null) {
            ArrayList arrayList2 = jo1Var.h;
            arrayList2.getClass();
            ko1Var3 = (ko1) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (ko1Var3 == null) {
                if (jo1Var.j > d91.z(arrayList)) {
                    ko1Var3 = new ko1(jo1Var.getContext());
                    jo1Var.addView(ko1Var3);
                    arrayList.add(ko1Var3);
                } else {
                    ko1Var3 = (ko1) arrayList.get(jo1Var.j);
                    w8 w8Var = (w8) linkedHashMap3.get(ko1Var3);
                    if (w8Var != null) {
                        w8Var.E = null;
                        d91.B(w8Var);
                        ko1 ko1Var4 = (ko1) linkedHashMap2.get(w8Var);
                        if (ko1Var4 != null) {
                        }
                        linkedHashMap2.remove(w8Var);
                        ko1Var3.c();
                    }
                }
                int i2 = jo1Var.j;
                if (i2 < jo1Var.f - 1) {
                    jo1Var.j = i2 + 1;
                } else {
                    jo1Var.j = 0;
                }
            }
            linkedHashMap2.put(this, ko1Var3);
            linkedHashMap3.put(ko1Var3, this);
        }
        int iP = vy0.P(f);
        long jA = this.w.a();
        this.x.a();
        ko1 ko1Var5 = ko1Var3;
        ko1Var5.b(yi1Var, this.u, j, iP, jA, new v8(this, b));
        this.E = ko1Var5;
        d91.B(this);
    }

    @Override // defpackage.v30
    public final void M(fr0 fr0Var) {
        hm hmVar = fr0Var.f;
        fr0Var.a();
        nn nnVar = this.y;
        if (nnVar != null) {
            float f = this.z;
            long jA = this.w.a();
            float fFloatValue = ((Number) ((la) nnVar.c).d()).floatValue();
            if (fFloatValue > 0.0f) {
                long jB = vo.b(fFloatValue, jA);
                if (nnVar.a) {
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (hmVar.d() >> 32));
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (hmVar.d() & 4294967295L));
                    ke keVar = hmVar.g;
                    long jQ = keVar.q();
                    keVar.h().l();
                    try {
                        ((ke) ((p1) keVar.g).g).h().f(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, 1);
                        w30.b0(fr0Var, jB, f, 0L, 124);
                        hz1.u(keVar, jQ);
                    } catch (Throwable th) {
                        hz1.u(keVar, jQ);
                        throw th;
                    }
                } else {
                    w30.b0(fr0Var, jB, f, 0L, 124);
                }
            }
        }
        fm fmVarH = hmVar.g.h();
        ko1 ko1Var = this.E;
        if (ko1Var != null) {
            long j = this.A;
            int iP = vy0.P(this.z);
            long jA2 = this.w.a();
            this.x.a();
            ko1Var.e(iP, j, jA2);
            ko1Var.draw(g4.a(fmVarH));
        }
    }

    @Override // defpackage.jq0, defpackage.fz0
    public final void c(long j) {
        float fY;
        this.B = true;
        yz yzVar = to1.Q(this).C;
        this.A = wa2.G(j);
        float f = this.v;
        if (Float.isNaN(f)) {
            long j2 = this.A;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32));
            fY = x71.c((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)) / 2.0f;
            if (this.u) {
                fY += yzVar.y(10.0f);
            }
        } else {
            fY = yzVar.y(f);
        }
        this.z = fY;
        q21 q21Var = this.C;
        Object[] objArr = q21Var.a;
        int i = q21Var.b;
        for (int i2 = 0; i2 < i; i2++) {
            E0((aj1) objArr[i2]);
        }
        q21Var.d();
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }

    @Override // defpackage.o01
    public final void w0() {
        wi2.v(s0(), null, new i(this, null, (byte) 19), 3);
    }

    @Override // defpackage.o01
    public final void x0() {
        jo1 jo1Var = this.D;
        if (jo1Var != null) {
            this.E = null;
            d91.B(this);
            c81 c81Var = jo1Var.i;
            ko1 ko1Var = (ko1) ((LinkedHashMap) c81Var.g).get(this);
            if (ko1Var != null) {
                ko1Var.c();
                LinkedHashMap linkedHashMap = (LinkedHashMap) c81Var.g;
                ko1 ko1Var2 = (ko1) linkedHashMap.get(this);
                if (ko1Var2 != null) {
                }
                linkedHashMap.remove(this);
                jo1Var.h.add(ko1Var);
            }
        }
    }
}
