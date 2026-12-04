package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ h(d31 d31Var, f21 f21Var) {
        this.f = (byte) 26;
        this.h = d31Var;
        this.g = f21Var;
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0314 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x0316 A[LOOP:2: B:120:0x02e0->B:130:0x0316, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:203:0x031e A[SYNTHETIC] */
    @Override // defpackage.kd0
    public final Object k(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objD0;
        su0 su0VarG;
        byte b = 4;
        byte b2 = 7;
        int i = 0;
        byte b3 = 3;
        byte b4 = 2;
        char c = 1;
        switch (this.f) {
            case 0:
                ((f21) this.g).b((xi1) this.h);
                return nc2.a;
            case 1:
                ig igVar = (ig) this.g;
                jg jgVar = (jg) this.h;
                nc2 nc2Var = nc2.a;
                b82 b82Var = igVar.t;
                if (b82Var != null) {
                    b82Var.b();
                }
                igVar.t = null;
                sp spVar = jgVar.b;
                if (spVar != null) {
                    do {
                        objD0 = spVar.d0(spVar.L(), nc2Var);
                        if (objD0 != np0.j && objD0 != np0.k) {
                        }
                    } while (objD0 == np0.l);
                    spVar.n(objD0);
                }
                jgVar.b = null;
                return nc2Var;
            case 2:
                a8 a8Var = (a8) this.g;
                ak akVar = (ak) this.h;
                fr0 fr0Var = (fr0) obj;
                fr0Var.a();
                w30.t(fr0Var, a8Var, akVar, 0.0f, null, 60);
                return nc2.a;
            case 3:
                wa1 wa1Var = (wa1) this.g;
                ak akVar2 = (ak) this.h;
                fr0 fr0Var2 = (fr0) obj;
                fr0Var2.a();
                w30.t(fr0Var2, wa1Var.a, akVar2, 0.0f, null, 60);
                return nc2.a;
            case 4:
                ((lj) this.g).a.j((mu) this.h);
                return nc2.a;
            case 5:
                bu0 bu0Var = (bu0) this.g;
                ak akVar3 = (ak) this.h;
                fr0 fr0Var3 = (fr0) obj;
                fr0Var3.a();
                if (((Boolean) bu0Var.s.getValue()).booleanValue() || ((Boolean) bu0Var.t.getValue()).booleanValue()) {
                    w30.T(fr0Var3, akVar3, 0L, 0L, 0.0f, null, 126);
                }
                return nc2.a;
            case 6:
                w40 w40Var = (w40) this.g;
                ArrayList arrayList = (ArrayList) this.h;
                kp1 kp1Var = (kp1) obj;
                kp1Var.getClass();
                wg wgVar = w40Var.b;
                mp1 mp1VarU = kp1Var.U("INSERT OR REPLACE INTO `elementos` (`id`,`titulo`,`contenido`,`fecha`,`propietario`) VALUES (?,?,?,?,?)");
                try {
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        if (obj2 != null) {
                            x40 x40Var = (x40) obj2;
                            mp1VarU.getClass();
                            mp1VarU.i(x40Var.a);
                            mp1VarU.g(x40Var.b, 2);
                            mp1VarU.g(x40Var.c, 3);
                            mp1VarU.g(x40Var.d, 4);
                            mp1VarU.g(x40Var.e, 5);
                            mp1VarU.K();
                            mp1VarU.reset();
                        }
                    }
                    wi2.l(mp1VarU, null);
                    return nc2.a;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        wi2.l(mp1VarU, th);
                        throw th2;
                    }
                }
            case 7:
                ((f21) this.g).b((im0) this.h);
                return nc2.a;
            case EstadoUi.Error.$stable /* 8 */:
                ((vf0) this.g).h.removeCallbacks((i2) this.h);
                return nc2.a;
            case 9:
                ak0 ak0Var = (ak0) this.g;
                yj0 yj0Var = (yj0) this.h;
                ak0Var.a.b(yj0Var);
                ak0Var.b.setValue(Boolean.TRUE);
                return new u00(ak0Var, yj0Var, c == true ? 1 : 0);
            case 10:
                pt0 pt0Var = (pt0) this.g;
                Object obj3 = this.h;
                pt0Var.h.i(obj3);
                return new u00(pt0Var, obj3, b4);
            case 11:
                return new pt0((aq1) this.g, (Map) obj, (yp1) this.h);
            case 12:
                ((u11) this.g).c.add(new r11(obj, (lv1) this.h));
                return nc2.a;
            case 13:
                Set set = (Set) this.g;
                u11 u11Var = (u11) this.h;
                if (set.contains(obj)) {
                    x21 x21Var = u11Var.b;
                    y21 y21Var = u11Var.d;
                    Object objG = x21Var.g(obj);
                    if (objG != null) {
                        if (objG instanceof y21) {
                            y21 y21Var2 = (y21) objG;
                            Object[] objArr = y21Var2.b;
                            long[] jArr = y21Var2.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i2 = 0;
                                while (true) {
                                    long j = jArr[i2];
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i3 = 8 - ((~(i2 - length)) >>> 31);
                                        for (int i4 = 0; i4 < i3; i4++) {
                                            if ((255 & j) < 128) {
                                                y21Var.a((lv1) objArr[(i2 << 3) + i4]);
                                            }
                                            j >>= 8;
                                        }
                                        if (i3 == 8) {
                                            if (i2 != length) {
                                                i2++;
                                            }
                                        }
                                    } else if (i2 != length) {
                                        i2++;
                                    }
                                }
                            }
                        } else {
                            y21Var.a((lv1) objG);
                        }
                    }
                }
                return nc2.a;
            case 14:
                k41 k41Var = (k41) this.g;
                e41 e41Var = ((t41) this.h).b;
                j51 j51Var = (j51) obj;
                j51Var.getClass();
                ji0 ji0Var = j51Var.a;
                ji0Var.f = 0;
                ji0Var.g = 0;
                if (k41Var instanceof n41) {
                    int i5 = k41.j;
                    for (k41 k41Var2 : yi.w(k41Var)) {
                        k41 k41VarG = e41Var.g();
                        if (sm.d(k41Var2, k41VarG != null ? k41VarG.h : null)) {
                        }
                    }
                    int i6 = n41.l;
                    n41 n41Var = e41Var.c;
                    if (n41Var == null) {
                        dk.t("You must call setGraph() before calling getGraph()");
                        return null;
                    }
                    Iterator it = pv1.u(n41Var, new au0((byte) 13)).iterator();
                    if (!it.hasNext()) {
                        h81.h("Sequence is empty.");
                        return null;
                    }
                    Object next = it.next();
                    while (it.hasNext()) {
                        next = it.next();
                    }
                    j51Var.b = ((k41) next).g.b;
                    j51Var.d = false;
                    j51Var.e = true;
                }
                return nc2.a;
            case ab1.f /* 15 */:
                a4 a4Var = (a4) this.g;
                v41 v41Var = (v41) this.h;
                a4.d(a4Var, v41Var);
                return new g6(v41Var, (byte) 9);
            case 16:
                return new u00((wz1) this.g, (lr) this.h, b3);
            case 17:
                t41 t41Var = (t41) this.g;
                pu0 pu0Var = (pu0) this.h;
                t41Var.getClass();
                pu0Var.getClass();
                e41 e41Var2 = t41Var.b;
                c41 c41Var = e41Var2.r;
                if (!pu0Var.equals(e41Var2.n)) {
                    pu0 pu0Var2 = e41Var2.n;
                    if (pu0Var2 != null && (su0VarG = pu0Var2.g()) != null) {
                        su0VarG.f(c41Var);
                    }
                    e41Var2.n = pu0Var;
                    pu0Var.g().a(c41Var);
                }
                return new m8((byte) 2);
            case 18:
                zb1 zb1Var = (zb1) this.g;
                pf1 pf1Var = (pf1) this.h;
                of1 of1Var = (of1) obj;
                boolean z = zb1Var.x;
                float f = zb1Var.t;
                if (z) {
                    of1.j(of1Var, pf1Var, of1Var.P(f), of1Var.P(zb1Var.u));
                } else {
                    of1.h(of1Var, pf1Var, of1Var.P(f), of1Var.P(zb1Var.u));
                }
                return nc2.a;
            case 19:
                ss ssVar = (ss) this.g;
                y21 y21Var3 = (y21) this.h;
                ssVar.z(obj);
                if (y21Var3 != null) {
                    y21Var3.a(obj);
                }
                return nc2.a;
            case 20:
                ll1 ll1Var = (ll1) this.g;
                Throwable th3 = (Throwable) this.h;
                Throwable th4 = (Throwable) obj;
                synchronized (ll1Var.c) {
                    if (th3 == null) {
                        th3 = null;
                    } else if (th4 != null) {
                        try {
                            if (th4 instanceof CancellationException) {
                                th4 = null;
                            }
                            if (th4 != null) {
                                d91.i(th3, th4);
                            }
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                    ll1Var.e = th3;
                    zz1 zz1Var = ll1Var.u;
                    hl1 hl1Var = hl1.f;
                    zz1Var.getClass();
                    zz1Var.h(null, hl1Var);
                }
                return nc2.a;
            case 21:
                ((h31) this.g).a.setValue(new z60((og2) this.h, (og2) obj));
                return nc2.a;
            case 22:
                ss1 ss1Var = (ss1) this.g;
                us1 us1Var = (us1) this.h;
                v20 v20Var = (v20) obj;
                float f2 = v20Var.b ? -1.0f : 1.0f;
                long j2 = v20Var.a;
                ss1Var.a(1, x71.f(f2, us1Var.d == ua1.g ? x71.a(j2, 0.0f, 1) : x71.a(j2, 0.0f, 2)));
                return nc2.a;
            case 23:
                wz1 wz1Var = (wz1) this.g;
                d31 d31Var = (d31) this.h;
                hx1 hx1Var = (hx1) obj;
                float fFloatValue = ((Number) wz1Var.getValue()).floatValue();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (hx1Var.a >> 32)) * fFloatValue;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (hx1Var.a & 4294967295L)) * fFloatValue;
                if (Float.intBitsToFloat((int) (((hx1) d31Var.getValue()).a >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((hx1) d31Var.getValue()).a & 4294967295L)) != fIntBitsToFloat2) {
                    d31Var.setValue(new hx1((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
                }
                return nc2.a;
            case 24:
                hl hlVar = (hl) obj;
                return hlVar.a(new u3(new h((Object) ((jw1) this.g).a(hlVar.f.d(), hlVar.f.getLayoutDirection(), hlVar), this.h, (byte) 25), (byte) 6));
            case 25:
                ab1.g((w30) obj, (za1) this.g, ((vo) ((x42) this.h).a.get()).a);
                return nc2.a;
            case 26:
                return new u00((d31) this.h, (f21) this.g, b);
            case 27:
                zc0 zc0Var = (zc0) this.g;
                zc0 zc0Var2 = (zc0) this.h;
                n42 n42Var = (n42) obj;
                zc0Var.a();
                if (zc0Var2 != null ? ((Boolean) zc0Var2.a()).booleanValue() : true) {
                    n42Var.close();
                }
                return nc2.a;
            case 28:
                wi2.v((rw) this.g, null, new e51((r92) this.h, null), 1);
                return new m8((byte) 3);
            default:
                r92 r92Var = (r92) this.g;
                p92 p92Var = (p92) this.h;
                r92Var.i.add(p92Var);
                return new u00(r92Var, p92Var, b2);
        }
    }

    public /* synthetic */ h(j52 j52Var, p92 p92Var, d31 d31Var) {
        this.f = (byte) 23;
        this.g = p92Var;
        this.h = d31Var;
    }

    public /* synthetic */ h(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }
}
