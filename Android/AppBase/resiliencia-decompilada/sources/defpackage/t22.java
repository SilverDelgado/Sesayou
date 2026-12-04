package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class t22 extends o01 implements jh1, yz, ih1 {
    public final f31 A;
    public xg1 B;
    public long C;
    public Object t;
    public Object u;
    public PointerInputEventHandler v;
    public pz1 w;
    public xg1 x = o22.a;
    public final f31 y;
    public final f31 z;

    public t22(Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler) {
        this.t = obj;
        this.u = obj2;
        this.v = pointerInputEventHandler;
        f31 f31Var = new f31(new s22[16]);
        this.y = f31Var;
        this.z = f31Var;
        this.A = new f31(new s22[16]);
        this.C = 0L;
    }

    public final Object E0(od0 od0Var, gv gvVar) {
        zl zlVar = new zl(1, p5.E(gvVar));
        zlVar.v();
        s22 s22Var = new s22(this, zlVar);
        synchronized (this.z) {
            this.y.b(s22Var);
            new qp1(p5.E(p5.t(s22Var, s22Var, od0Var))).h(nc2.a);
        }
        zlVar.x(new u3(s22Var, (byte) 21));
        return zlVar.u();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x004c A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:6:0x000d, B:13:0x001b, B:14:0x0020, B:17:0x0023, B:20:0x002f, B:22:0x0037, B:24:0x003b, B:25:0x0040, B:26:0x0043, B:28:0x004c, B:30:0x0054, B:32:0x0058), top: B:41:0x000d }] */
    public final void F0(xg1 xg1Var, yg1 yg1Var) {
        Object[] objArr;
        int i;
        int i2;
        s22 s22Var;
        zl zlVar;
        zl zlVar2;
        synchronized (this.z) {
            f31 f31Var = this.A;
            f31Var.c(f31Var.h, this.y);
        }
        try {
            int iOrdinal = yg1Var.ordinal();
            if (iOrdinal == 0) {
                f31 f31Var2 = this.A;
                objArr = f31Var2.f;
                i = f31Var2.h;
                for (i2 = 0; i2 < i; i2++) {
                    s22Var = (s22) objArr[i2];
                    if (yg1Var != s22Var.i && (zlVar = s22Var.h) != null) {
                        s22Var.h = null;
                        zlVar.h(xg1Var);
                    }
                }
            } else if (iOrdinal == 1) {
                f31 f31Var3 = this.A;
                int i3 = f31Var3.h - 1;
                Object[] objArr2 = f31Var3.f;
                if (i3 < objArr2.length) {
                    while (i3 >= 0) {
                        s22 s22Var2 = (s22) objArr2[i3];
                        if (yg1Var == s22Var2.i && (zlVar2 = s22Var2.h) != null) {
                            s22Var2.h = null;
                            zlVar2.h(xg1Var);
                        }
                        i3--;
                    }
                }
            } else {
                if (iOrdinal != 2) {
                    throw new aq();
                }
                f31 f31Var4 = this.A;
                objArr = f31Var4.f;
                i = f31Var4.h;
                while (i2 < i) {
                    s22Var = (s22) objArr[i2];
                    if (yg1Var != s22Var.i) {
                    }
                }
            }
            this.A.g();
        } catch (Throwable th) {
            this.A.g();
            throw th;
        }
    }

    public final void G0() {
        pz1 pz1Var = this.w;
        if (pz1Var != null) {
            pz1Var.t(new s01("Pointer input was reset", (byte) 2));
            this.w = null;
        }
    }

    @Override // defpackage.ih1
    public final void H(xg1 xg1Var, yg1 yg1Var, long j) {
        this.C = j;
        if (yg1Var == yg1.f) {
            this.x = xg1Var;
        }
        gv gvVar = null;
        if (this.w == null) {
            this.w = wi2.v(s0(), null, new yx0(this, gvVar, (byte) 1), 1);
        }
        F0(xg1Var, yg1Var);
        List list = xg1Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!za1.j((eh1) list.get(i))) {
                this.B = xg1Var;
            }
        }
        xg1Var = null;
        this.B = xg1Var;
    }

    @Override // defpackage.ih1
    public final void Z() {
        G0();
    }

    @Override // defpackage.nz
    public final void a() {
        G0();
    }

    @Override // defpackage.yz
    public final float b() {
        return to1.Q(this).C.b();
    }

    @Override // defpackage.ih1
    public final void f0() {
        xg1 xg1Var = this.B;
        if (xg1Var == null) {
            return;
        }
        List list = xg1Var.a;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((eh1) list.get(i)).d) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    eh1 eh1Var = (eh1) list.get(i2);
                    long j = eh1Var.a;
                    long j2 = eh1Var.c;
                    long j3 = eh1Var.b;
                    float f = eh1Var.e;
                    boolean z = eh1Var.d;
                    arrayList.add(new eh1(j, j3, j2, false, f, j3, j2, z, z, eh1Var.i, 0L, 1.0f, 0L));
                }
                xg1 xg1Var2 = new xg1(arrayList, null);
                this.x = xg1Var2;
                F0(xg1Var2, yg1.f);
                F0(xg1Var2, yg1.g);
                F0(xg1Var2, yg1.h);
                this.B = null;
                return;
            }
        }
    }

    @Override // defpackage.yz
    public final float l() {
        return to1.Q(this).C.l();
    }

    @Override // defpackage.o01
    public final void x0() {
        G0();
    }
}
