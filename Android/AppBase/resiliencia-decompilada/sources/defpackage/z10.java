package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z10 implements s80 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public z10(a20 a20Var, yl1 yl1Var, s80 s80Var) {
        this.f = (byte) 0;
        this.g = yl1Var;
        this.h = s80Var;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0231  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d7  */
    @Override // defpackage.s80
    public final Object n(Object obj, gv gvVar) {
        y10 y10Var;
        x80 x80Var;
        z10 z10Var = this;
        Object obj2 = obj;
        byte b = z10Var.f;
        sw swVar = sw.f;
        Object obj3 = z10Var.g;
        Object obj4 = z10Var.h;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                yl1 yl1Var = (yl1) obj3;
                if (gvVar instanceof y10) {
                    y10Var = (y10) gvVar;
                    int i = y10Var.k;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        y10Var.k = i - Integer.MIN_VALUE;
                    } else {
                        y10Var = new y10(z10Var, gvVar);
                    }
                } else {
                    y10Var = new y10(z10Var, gvVar);
                }
                Object obj5 = y10Var.i;
                int i2 = y10Var.k;
                if (i2 == 0) {
                    oa1.s(obj5);
                    Object obj6 = yl1Var.f;
                    if (obj6 == wa2.g || !sm.d(obj6, obj2)) {
                        yl1Var.f = obj2;
                        y10Var.k = 1;
                        if (((s80) obj4).n(obj2, y10Var) == swVar) {
                            return swVar;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    oa1.s(obj5);
                }
                return nc2Var;
            case 1:
                if (gvVar instanceof x80) {
                    x80Var = (x80) gvVar;
                    int i3 = x80Var.k;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        x80Var.k = i3 - Integer.MIN_VALUE;
                    } else {
                        x80Var = new x80(z10Var, gvVar);
                    }
                } else {
                    x80Var = new x80(z10Var, gvVar);
                }
                Object objG = x80Var.j;
                int i4 = x80Var.k;
                if (i4 == 0) {
                    oa1.s(objG);
                    x80Var.i = z10Var;
                    x80Var.m = obj2;
                    x80Var.k = 1;
                    objG = ((od0) obj4).g(obj2, x80Var);
                    if (objG == swVar) {
                        return swVar;
                    }
                } else {
                    if (i4 != 1) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object obj7 = x80Var.m;
                    z10 z10Var2 = x80Var.i;
                    oa1.s(objG);
                    obj2 = obj7;
                    z10Var = z10Var2;
                }
                if (!((Boolean) objG).booleanValue()) {
                    return nc2Var;
                }
                ((yl1) z10Var.g).f = obj2;
                throw new c(z10Var);
            case 2:
                im0 im0Var = (im0) obj2;
                ArrayList arrayList = (ArrayList) obj3;
                if (im0Var instanceof e90) {
                    arrayList.add(im0Var);
                } else if (im0Var instanceof f90) {
                    arrayList.remove(((f90) im0Var).a);
                }
                ((d31) obj4).setValue(Boolean.valueOf(!arrayList.isEmpty()));
                return nc2Var;
            case 3:
                im0 im0Var2 = (im0) obj2;
                w8 w8Var = (w8) obj3;
                if (!(im0Var2 instanceof aj1)) {
                    rw rwVar = (rw) obj4;
                    nn nnVar = w8Var.y;
                    float f = 0.0f;
                    if (nnVar == null) {
                        boolean z = w8Var.u;
                        rz rzVar = w8Var.x;
                        nnVar = new nn();
                        nnVar.a = z;
                        nnVar.b = rzVar;
                        nnVar.c = new la(Float.valueOf(0.0f), d91.s, Float.valueOf(0.01f), 8);
                        nnVar.d = new ArrayList();
                        d91.B(w8Var);
                        w8Var.y = nnVar;
                    }
                    nn nnVar2 = nnVar;
                    ArrayList arrayList2 = (ArrayList) nnVar2.d;
                    if (im0Var2 instanceof xg0) {
                        arrayList2.add(im0Var2);
                    } else if (im0Var2 instanceof yg0) {
                        arrayList2.remove(((yg0) im0Var2).a);
                    } else if (im0Var2 instanceof e90) {
                        arrayList2.add(im0Var2);
                    } else if (im0Var2 instanceof f90) {
                        arrayList2.remove(((f90) im0Var2).a);
                    } else if (im0Var2 instanceof m30) {
                        arrayList2.add(im0Var2);
                    } else if (im0Var2 instanceof n30) {
                        arrayList2.remove(((n30) im0Var2).a);
                    } else if (im0Var2 instanceof l30) {
                        arrayList2.remove(((l30) im0Var2).a);
                    }
                    im0 im0Var3 = (im0) oo.n0(arrayList2);
                    if (!sm.d((im0) nnVar2.e, im0Var3)) {
                        gv gvVar2 = null;
                        if (im0Var3 != null) {
                            ((rz) nnVar2.b).a();
                            boolean z2 = im0Var3 instanceof xg0;
                            if (z2) {
                                f = 0.08f;
                            } else if (im0Var3 instanceof e90) {
                                f = 0.1f;
                            } else if (im0Var3 instanceof m30) {
                                f = 0.16f;
                            }
                            float f2 = f;
                            sa2 sa2Var = mo1.a;
                            if (!z2 && ((im0Var3 instanceof e90) || (im0Var3 instanceof m30))) {
                                sa2Var = new sa2(45, 0, n40.c);
                            }
                            wi2.v(rwVar, null, new e51(nnVar2, f2, sa2Var, gvVar2, (byte) 1), 3);
                        } else {
                            im0 im0Var4 = (im0) nnVar2.e;
                            sa2 sa2Var2 = mo1.a;
                            if (!(im0Var4 instanceof xg0) && !(im0Var4 instanceof e90) && (im0Var4 instanceof m30)) {
                                sa2Var2 = new sa2(150, 0, n40.c);
                            }
                            wi2.v(rwVar, null, new i(nnVar2, sa2Var2, gvVar2, (byte) 23), 3);
                        }
                        nnVar2.e = im0Var3;
                    }
                } else if (w8Var.B) {
                    w8Var.E0((aj1) im0Var2);
                } else {
                    w8Var.C.a(im0Var2);
                }
                return nc2Var;
            default:
                x71 x71Var = (x71) obj2;
                long j = x71Var.a;
                la laVar = (la) obj3;
                if ((((x71) laVar.d()).a & 9223372034707292159L) == 9205357640488583168L || (j & 9223372034707292159L) == 9205357640488583168L || Float.intBitsToFloat((int) (((x71) laVar.d()).a & 4294967295L)) == Float.intBitsToFloat((int) (j & 4294967295L))) {
                    Object objE = laVar.e(gvVar, x71Var);
                    return objE == swVar ? objE : nc2Var;
                }
                wi2.v((rw) obj4, null, new ks1(laVar, j, null, (byte) 3), 3);
                return nc2Var;
        }
    }

    public /* synthetic */ z10(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }

    public z10(od0 od0Var, yl1 yl1Var) {
        this.f = (byte) 1;
        this.h = od0Var;
        this.g = yl1Var;
    }
}
