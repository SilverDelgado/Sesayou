package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewParent;
import es.uma.seguridad.appbase.R;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ q(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    /* JADX WARN: Code duplicated, block: B:190:0x0431  */
    /* JADX WARN: Code duplicated, block: B:248:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:261:0x063a  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kd0
    public final Object k(Object obj) {
        int i;
        ii iiVar;
        boolean z;
        ii iiVar2;
        hm hmVar;
        ke keVar;
        float f;
        float f2;
        long jQ;
        int i2;
        String strConcat;
        StringBuilder sb;
        int i3;
        gt0 gt0Var;
        bu0 bu0Var;
        byte b = 3;
        float f3 = 0.0f;
        boolean z2 = false;
        gt0 gt0Var2 = null;
        boolean z3 = true;
        switch (this.f) {
            case 0:
                return obj == ((r) this.g) ? "(this Collection)" : String.valueOf(obj);
            case 1:
                ye1 ye1Var = (ye1) this.g;
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                Object key = entry.getKey();
                StringBuilder sb2 = new StringBuilder(key == ye1Var ? "(this Map)" : String.valueOf(key));
                sb2.append('=');
                Object value = entry.getValue();
                sb2.append(value != ye1Var ? String.valueOf(value) : "(this Map)");
                return sb2.toString();
            case 2:
                f3 f3Var = (f3) this.g;
                f3Var.v.g((y32) obj, wa2.i(f3Var, r5.b));
                return nc2.a;
            case 3:
                ((bv1) obj).a(lu1.a, new ku1(rf0.f, ((a81) this.g).a(), ju1.g, true));
                return nc2.a;
            case 4:
                return new g6((dh) this.g, b);
            case 5:
                vi viVar = (vi) this.g;
                hl hlVar = (hl) obj;
                if (hlVar.b() * viVar.w < 0.0f || hx1.b(hlVar.f.d()) <= 0.0f) {
                    return hlVar.a(new q2((byte) 4));
                }
                final float fMin = Math.min(h20.b(viVar.w, 0.0f) ? 1.0f : (float) Math.ceil(hlVar.b() * viVar.w), (float) Math.ceil(hx1.b(hlVar.f.d()) / 2.0f));
                final float f4 = fMin / 2.0f;
                final long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f4)) & 4294967295L);
                final long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hlVar.f.d() & 4294967295L)) - fMin)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hlVar.f.d() >> 32)) - fMin)) << 32);
                float f5 = fMin * 2.0f;
                boolean z4 = f5 > hx1.b(hlVar.f.d());
                za1 za1VarA = viVar.y.a(hlVar.f.d(), hlVar.f.getLayoutDirection(), hlVar);
                if (!(za1VarA instanceof wa1)) {
                    if (!(za1VarA instanceof ya1)) {
                        boolean z5 = z4;
                        if (!(za1VarA instanceof xa1)) {
                            dk.n();
                            return null;
                        }
                        final xy1 xy1Var = viVar.x;
                        final long j = z5 ? 0L : jFloatToRawIntBits;
                        if (z5) {
                            jFloatToRawIntBits2 = hlVar.f.d();
                        }
                        final long j2 = jFloatToRawIntBits2;
                        final x30 x02Var = z5 ? n70.a : new x02(fMin, 0.0f, 0, 0, 30);
                        return hlVar.a(new kd0() { // from class: si
                            @Override // defpackage.kd0
                            public final Object k(Object obj2) {
                                fr0 fr0Var = (fr0) obj2;
                                fr0Var.a();
                                w30.T(fr0Var, xy1Var, j, j2, 0.0f, x02Var, 104);
                                return nc2.a;
                            }
                        });
                    }
                    final xy1 xy1Var2 = viVar.x;
                    yo1 yo1Var = ((ya1) za1VarA).a;
                    if (za1.E(yo1Var)) {
                        final long j3 = yo1Var.e;
                        final x02 x02Var2 = new x02(fMin, 0.0f, 0, 0, 30);
                        final boolean z6 = z4;
                        return hlVar.a(new kd0() { // from class: ti
                            @Override // defpackage.kd0
                            public final Object k(Object obj2) throws Throwable {
                                long j4;
                                fr0 fr0Var = (fr0) obj2;
                                fr0Var.a();
                                hm hmVar2 = fr0Var.f;
                                boolean z7 = z6;
                                ak akVar = xy1Var2;
                                long j5 = j3;
                                if (z7) {
                                    w30.F(fr0Var, akVar, 0L, 0L, j5, null, 246);
                                } else {
                                    float fIntBitsToFloat = Float.intBitsToFloat((int) (j5 >> 32));
                                    float f6 = f4;
                                    if (fIntBitsToFloat < f6) {
                                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (hmVar2.d() >> 32));
                                        float f7 = fMin;
                                        float f8 = fIntBitsToFloat2 - f7;
                                        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (hmVar2.d() & 4294967295L)) - f7;
                                        ke keVar2 = hmVar2.g;
                                        long jQ2 = keVar2.q();
                                        keVar2.h().l();
                                        try {
                                            ((ke) ((p1) keVar2.g).g).h().f(f7, f7, f8, fIntBitsToFloat3, 0);
                                            j4 = jQ2;
                                            try {
                                                w30.F(fr0Var, akVar, 0L, 0L, j5, null, 246);
                                                hz1.u(keVar2, j4);
                                            } catch (Throwable th) {
                                                th = th;
                                                hz1.u(keVar2, j4);
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j4 = jQ2;
                                        }
                                    } else {
                                        w30.F(fr0Var, akVar, jFloatToRawIntBits, jFloatToRawIntBits2, d91.Q(f6, j5), x02Var2, 208);
                                    }
                                }
                                return nc2.a;
                            }
                        });
                    }
                    boolean z7 = z4;
                    ri riVar = viVar.v;
                    if (riVar == null) {
                        riVar = new ri();
                        viVar.v = riVar;
                    }
                    a8 a8VarA = riVar.d;
                    if (a8VarA == null) {
                        a8VarA = c8.a();
                        riVar.d = a8VarA;
                    }
                    a8VarA.e();
                    a8.b(a8VarA, yo1Var);
                    if (!z7) {
                        a8 a8VarA2 = c8.a();
                        a8.b(a8VarA2, new yo1(fMin, fMin, (yo1Var.c - yo1Var.a) - fMin, (yo1Var.d - yo1Var.b) - fMin, d91.Q(fMin, yo1Var.e), d91.Q(fMin, yo1Var.f), d91.Q(fMin, yo1Var.g), d91.Q(fMin, yo1Var.h)));
                        a8VarA.d(a8VarA, a8VarA2, 0);
                    }
                    return hlVar.a(new h((Object) a8VarA, (Object) xy1Var2, (byte) 2));
                }
                xy1 xy1Var3 = viVar.x;
                wa1 wa1Var = (wa1) za1VarA;
                a8 a8Var = wa1Var.a;
                if (z4) {
                    return hlVar.a(new h(wa1Var, xy1Var3, b));
                }
                if (xy1Var3 != null) {
                    iiVar = new ii(5, vo.b(1.0f, xy1Var3.a));
                    i = 1;
                } else {
                    i = 0;
                    iiVar = null;
                }
                rl1 rl1VarC = a8Var.c();
                float f6 = rl1VarC.b;
                float f7 = rl1VarC.a;
                ri riVar2 = viVar.v;
                if (riVar2 == null) {
                    riVar2 = new ri();
                    viVar.v = riVar2;
                }
                a8 a8VarA3 = riVar2.d;
                if (a8VarA3 == null) {
                    a8VarA3 = c8.a();
                    riVar2.d = a8VarA3;
                }
                a8VarA3.e();
                float f8 = rl1VarC.a;
                float f9 = rl1VarC.d;
                float f10 = rl1VarC.c;
                float f11 = rl1VarC.b;
                if (Float.isNaN(f8) || Float.isNaN(f11) || Float.isNaN(f10) || Float.isNaN(f9)) {
                    c8.b("Invalid rectangle, make sure no value is NaN");
                }
                RectF rectF = a8VarA3.b;
                if (rectF == null) {
                    rectF = new RectF();
                    a8VarA3.b = rectF;
                }
                rectF.set(f8, f11, f10, f9);
                Path path = a8VarA3.a;
                RectF rectF2 = a8VarA3.b;
                rectF2.getClass();
                path.addRect(rectF2, Path.Direction.CCW);
                a8VarA3.d(a8VarA3, a8Var, 0);
                yl1 yl1Var = new yl1();
                long jCeil = (((long) ((int) Math.ceil(rl1VarC.d - f6))) & 4294967295L) | (((long) ((int) Math.ceil(rl1VarC.c - f7))) << 32);
                ri riVar3 = viVar.v;
                riVar3.getClass();
                d7 d7VarD = riVar3.a;
                f4 f4Var = riVar3.b;
                pi0 pi0Var = d7VarD != null ? new pi0(d7VarD.a()) : null;
                if (pi0Var != null && pi0Var.a == 0) {
                    z = true;
                } else {
                    pi0 pi0Var2 = d7VarD != null ? new pi0(d7VarD.a()) : null;
                    if (pi0Var2 != null && i == pi0Var2.a) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                try {
                    try {
                        if (d7VarD != null && f4Var != null) {
                            iiVar2 = iiVar;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (hlVar.f.d() >> 32));
                            Bitmap bitmap = d7VarD.a;
                            if (fIntBitsToFloat > bitmap.getWidth() || Float.intBitsToFloat((int) (hlVar.f.d() & 4294967295L)) > bitmap.getHeight() || !z) {
                            }
                            hmVar = riVar3.c;
                            if (hmVar == null) {
                                hmVar = new hm();
                                riVar3.c = hmVar;
                            }
                            keVar = hmVar.g;
                            gm gmVar = hmVar.f;
                            long jG = wa2.G(jCeil);
                            mq0 layoutDirection = hlVar.f.getLayoutDirection();
                            hm hmVar2 = hmVar;
                            yz yzVar = gmVar.a;
                            mq0 mq0Var = gmVar.b;
                            a8 a8Var2 = a8VarA3;
                            fm fmVar = gmVar.c;
                            ii iiVar3 = iiVar2;
                            long j4 = gmVar.d;
                            gmVar.a = hlVar;
                            gmVar.b = layoutDirection;
                            gmVar.c = f4Var;
                            gmVar.d = jG;
                            f4Var.l();
                            w30.E(hmVar2, vo.b, jG, 58);
                            f = -f7;
                            f2 = -f6;
                            ((p1) keVar.g).B(f, f2);
                            w30.t(hmVar2, wa1Var.a, xy1Var3, 0.0f, new x02(f5, 0.0f, 0, 0, 30), 52);
                            float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (hmVar2.d() >> 32)) + 1.0f) / Float.intBitsToFloat((int) (hmVar2.d() >> 32));
                            float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (hmVar2.d() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (hmVar2.d() & 4294967295L));
                            long jV = hmVar2.V();
                            d7 d7Var = d7VarD;
                            f4 f4Var2 = f4Var;
                            jQ = keVar.q();
                            keVar.h().l();
                            ((p1) keVar.g).z(fIntBitsToFloat2, fIntBitsToFloat3, jV);
                            w30.t(hmVar2, a8Var2, xy1Var3, 0.0f, null, 28);
                            keVar.h().i();
                            keVar.D(jQ);
                            ((p1) keVar.g).B(-f, -f2);
                            f4Var2.i();
                            gmVar.a = yzVar;
                            gmVar.b = mq0Var;
                            gmVar.c = fmVar;
                            gmVar.d = j4;
                            d7Var.a.prepareToDraw();
                            yl1Var.f = d7Var;
                            return hlVar.a(new ui(rl1VarC, yl1Var, jCeil, iiVar3));
                        }
                        iiVar2 = iiVar;
                        ((p1) keVar.g).z(fIntBitsToFloat2, fIntBitsToFloat3, jV);
                        w30.t(hmVar2, a8Var2, xy1Var3, 0.0f, null, 28);
                        keVar.h().i();
                        keVar.D(jQ);
                        ((p1) keVar.g).B(-f, -f2);
                        f4Var2.i();
                        gmVar.a = yzVar;
                        gmVar.b = mq0Var;
                        gmVar.c = fmVar;
                        gmVar.d = j4;
                        d7Var.a.prepareToDraw();
                        yl1Var.f = d7Var;
                        return hlVar.a(new ui(rl1VarC, yl1Var, jCeil, iiVar3));
                    } catch (Throwable th) {
                        keVar.h().i();
                        keVar.D(jQ);
                        throw th;
                    }
                    w30.t(hmVar2, wa1Var.a, xy1Var3, 0.0f, new x02(f5, 0.0f, 0, 0, 30), 52);
                    float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (hmVar2.d() >> 32)) + 1.0f) / Float.intBitsToFloat((int) (hmVar2.d() >> 32));
                    float fIntBitsToFloat5 = (Float.intBitsToFloat((int) (hmVar2.d() & 4294967295L)) + 1.0f) / Float.intBitsToFloat((int) (hmVar2.d() & 4294967295L));
                    long jV2 = hmVar2.V();
                    d7 d7Var2 = d7VarD;
                    f4 f4Var3 = f4Var;
                    jQ = keVar.q();
                    keVar.h().l();
                } catch (Throwable th2) {
                    ((p1) keVar.g).B(-f, -f2);
                    throw th2;
                }
                d7VarD = p5.d((int) (jCeil >> 32), (int) (jCeil & 4294967295L), i);
                riVar3.a = d7VarD;
                Canvas canvas = g4.a;
                f4Var = new f4();
                f4Var.a = new Canvas(sm.e(d7VarD));
                riVar3.b = f4Var;
                hmVar = riVar3.c;
                if (hmVar == null) {
                    hmVar = new hm();
                    riVar3.c = hmVar;
                }
                keVar = hmVar.g;
                gm gmVar2 = hmVar.f;
                long jG2 = wa2.G(jCeil);
                mq0 layoutDirection2 = hlVar.f.getLayoutDirection();
                hm hmVar3 = hmVar;
                yz yzVar2 = gmVar2.a;
                mq0 mq0Var2 = gmVar2.b;
                a8 a8Var3 = a8VarA3;
                fm fmVar2 = gmVar2.c;
                ii iiVar4 = iiVar2;
                long j5 = gmVar2.d;
                gmVar2.a = hlVar;
                gmVar2.b = layoutDirection2;
                gmVar2.c = f4Var;
                gmVar2.d = jG2;
                f4Var.l();
                w30.E(hmVar3, vo.b, jG2, 58);
                f = -f7;
                f2 = -f6;
                ((p1) keVar.g).B(f, f2);
                break;
            case 6:
                ul1 ul1Var = (ul1) this.g;
                aa2 aa2Var = (aa2) obj;
                if (!ul1Var.f) {
                    aa2Var.getClass();
                    z2 = ((bs1) aa2Var).t;
                }
                ul1Var.f = z2;
                return Boolean.valueOf(!z2);
            case 7:
                wg wgVar = (wg) this.g;
                xe1 xe1Var = (xe1) obj;
                k40 k40Var = vg0.a;
                xe1Var.getClass();
                View view = ((uf2) p5.T(xe1Var, k40Var)).a;
                while (view != null) {
                    switch (wgVar.f) {
                        case 28:
                            i2 = R.id.view_tree_navigation_event_dispatcher_owner;
                            break;
                        default:
                            i2 = R.id.view_tree_view_model_store_owner;
                            break;
                    }
                    Object tag = view.getTag(i2);
                    if (tag != null) {
                        return tag;
                    }
                    ViewParent viewParentO = dw1.o(view);
                    view = viewParentO instanceof View ? (View) viewParentO : null;
                }
                return null;
            case EstadoUi.Error.$stable /* 8 */:
                w30 w30Var = (w30) obj;
                long j6 = ((vo) ((wz1) this.g).getValue()).a;
                if (!yb2.a(j6, vo.g)) {
                    w30.E(w30Var, j6, 0L, 126);
                }
                return nc2.a;
            case 9:
                ((hx0) this.g).a();
                return nc2.a;
            case 10:
                r40 r40Var = (r40) obj;
                String str = ((r40) this.g) == r40Var ? " > " : "   ";
                if (!(r40Var instanceof pp)) {
                    if (r40Var instanceof bw1) {
                        sb = new StringBuilder("SetComposingTextCommand(text.length=");
                        bw1 bw1Var = (bw1) r40Var;
                        sb.append(bw1Var.a.g.length());
                        sb.append(", newCursorPosition=");
                        i3 = bw1Var.b;
                    } else if (r40Var instanceof aw1) {
                        strConcat = ((aw1) r40Var).toString();
                    } else if (r40Var instanceof vz) {
                        strConcat = ((vz) r40Var).toString();
                    } else if (r40Var instanceof wz) {
                        strConcat = ((wz) r40Var).toString();
                    } else if (r40Var instanceof cw1) {
                        strConcat = ((cw1) r40Var).toString();
                    } else if (r40Var instanceof x70) {
                        strConcat = "FinishComposingTextCommand()";
                    } else if (r40Var instanceof uz) {
                        strConcat = "DeleteAllCommand()";
                    } else {
                        String strC = bm1.a(r40Var.getClass()).c();
                        if (strC == null) {
                            strC = "{anonymous EditCommand}";
                        }
                        strConcat = "Unknown EditCommand: ".concat(strC);
                    }
                    return str.concat(strConcat);
                }
                sb = new StringBuilder("CommitTextCommand(text.length=");
                pp ppVar = (pp) r40Var;
                sb.append(ppVar.a.g.length());
                sb.append(", newCursorPosition=");
                i3 = ppVar.b;
                strConcat = hz1.o(sb, i3, ')');
                return str.concat(strConcat);
            case 11:
                gb2 gb2Var = (gb2) obj;
                return ((ba0) this.g).a(new gb2(null, gb2Var.b, gb2Var.c, gb2Var.d, gb2Var.e)).f;
            case 12:
                return new g6((fs0) this.g, (byte) 6);
            case 13:
                return new g6((ls0) this.g, (byte) 8);
            case 14:
                mt0 mt0Var = (mt0) this.g;
                float f12 = -((Float) obj).floatValue();
                if ((f12 >= 0.0f || mt0Var.c()) && (f12 <= 0.0f || mt0Var.a())) {
                    if (Math.abs(mt0Var.h) > 0.5f) {
                        nk0.c("entered drag with non-zero pending scroll");
                    }
                    mt0Var.d = true;
                    float f13 = mt0Var.h + f12;
                    mt0Var.h = f13;
                    if (Math.abs(f13) > 0.5f) {
                        float f14 = mt0Var.h;
                        int iRound = Math.round(f14);
                        gt0 gt0VarF = ((gt0) mt0Var.f.getValue()).f(iRound, !mt0Var.b);
                        if (gt0VarF == null || (gt0Var = mt0Var.c) == null) {
                            gt0Var2 = gt0VarF;
                        } else {
                            gt0 gt0VarF2 = gt0Var.f(iRound, true);
                            if (gt0VarF2 != null) {
                                mt0Var.c = gt0VarF2;
                                gt0Var2 = gt0VarF;
                            }
                        }
                        if (gt0Var2 != null) {
                            mt0Var.f(gt0Var2, mt0Var.b, true);
                            mt0Var.v.setValue(nc2.a);
                            mt0Var.h(f14 - mt0Var.h, gt0Var2);
                        } else {
                            dr0 dr0Var = mt0Var.k;
                            if (dr0Var != null) {
                                dr0Var.k();
                            }
                            mt0Var.h(f14 - mt0Var.h, mt0Var.g());
                        }
                    }
                    if (Math.abs(mt0Var.h) > 0.5f) {
                        f12 -= mt0Var.h;
                        mt0Var.h = 0.0f;
                    }
                    f3 = f12;
                }
                return Float.valueOf(-f3);
            case ab1.f /* 15 */:
                aq1 aq1Var = (aq1) this.g;
                return Boolean.valueOf(aq1Var != null ? aq1Var.c(obj) : true);
            case 16:
                return ((sy0) this.g).b(((Integer) obj).intValue());
            case 17:
                ((s31) this.g).b(null);
                return nc2.a;
            case 18:
                v51 v51Var = (v51) this.g;
                w31 w31Var = (w31) obj;
                w31Var.getClass();
                k41 k41Var = w31Var.g;
                if (k41Var == null) {
                    k41Var = null;
                }
                if (k41Var == null) {
                    return null;
                }
                w31Var.a();
                k41 k41VarC = v51Var.c(k41Var);
                if (k41VarC == null) {
                    return null;
                }
                return k41VarC.equals(k41Var) ? w31Var : v51Var.b().b(k41VarC, k41VarC.a(w31Var.a()));
            case 19:
                EstadoUi estadoUi = (EstadoUi) this.g;
                zs0 zs0Var = (zs0) obj;
                zs0Var.getClass();
                List list = (List) ((EstadoUi.Exito) estadoUi).getDatos();
                int size = list.size();
                zj zjVar = new zj(list, z3 ? (byte) 1 : (byte) 0);
                uq uqVar = new uq(802480018, true, new lc1(list));
                e7 e7Var = zs0Var.a;
                sk0 sk0Var = new sk0(zjVar, uqVar, (byte) 25);
                e7Var.getClass();
                if (size < 0) {
                    nk0.a("size should be >=0");
                }
                if (size != 0) {
                    mm0 mm0Var = new mm0(e7Var.b, size, sk0Var);
                    e7Var.b += size;
                    ((f31) e7Var.c).b(mm0Var);
                }
                return nc2.a;
            case 20:
                SerialDescriptor serialDescriptor = (SerialDescriptor) this.g;
                int iIntValue = ((Integer) obj).intValue();
                return serialDescriptor.e(iIntValue) + ": " + serialDescriptor.i(iIntValue).b();
            case 21:
                oh1 oh1Var = (oh1) this.g;
                un unVar = (un) obj;
                unVar.getClass();
                un.a(unVar, "type", o02.b);
                un.a(unVar, "value", rc1.e("kotlinx.serialization.Polymorphic<" + oh1Var.a.c() + '>', tv1.b, new SerialDescriptor[0]));
                return nc2.a;
            case 22:
                ((ss) this.g).y(obj);
                return nc2.a;
            case 23:
                ll1 ll1Var = (ll1) this.g;
                Throwable th3 = (Throwable) obj;
                CancellationException cancellationException = new CancellationException("Recomposer effect job completed");
                cancellationException.initCause(th3);
                synchronized (ll1Var.c) {
                    try {
                        mn0 mn0Var = ll1Var.d;
                        if (mn0Var != null) {
                            zz1 zz1Var = ll1Var.u;
                            hl1 hl1Var = hl1.g;
                            zz1Var.getClass();
                            zz1Var.h(null, hl1Var);
                            mn0Var.d(cancellationException);
                            ll1Var.r = null;
                            mn0Var.D(new h((Object) ll1Var, (Object) th3, (byte) 20));
                        } else {
                            ll1Var.e = cancellationException;
                            zz1 zz1Var2 = ll1Var.u;
                            hl1 hl1Var2 = hl1.f;
                            zz1Var2.getClass();
                            zz1Var2.h(null, hl1Var2);
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return nc2.a;
            case 24:
                ((ol1) this.g).a((r40) obj);
                return nc2.a;
            case 25:
                zy0 zy0Var = (zy0) this.g;
                qc0 qc0Var = (qc0) obj;
                qc0Var.getClass();
                zy0Var.h = qc0Var;
                return nc2.a;
            case 26:
                aq1 aq1Var2 = ((zp1) this.g).h;
                return Boolean.valueOf(aq1Var2 != null ? aq1Var2.c(obj) : true);
            case 27:
                yr1 yr1Var = (yr1) this.g;
                float fFloatValue = ((Float) obj).floatValue();
                gd1 gd1Var = yr1Var.a;
                float fG = gd1Var.g() + fFloatValue + yr1Var.f;
                float fL = za1.l(fG, 0.0f, yr1Var.e.g());
                z2 = fG == fL;
                float fG2 = fL - gd1Var.g();
                int iRound2 = Math.round(fG2);
                gd1Var.h(gd1Var.g() + iRound2);
                yr1Var.f = fG2 - iRound2;
                if (!z2) {
                    fFloatValue = fG2;
                }
                return Float.valueOf(fFloatValue);
            case 28:
                us1 us1Var = (us1) this.g;
                return new x71(us1Var.c(us1Var.k, ((x71) obj).a, us1Var.j));
            default:
                dx1 dx1Var = (dx1) this.g;
                eh1 eh1Var = (eh1) obj;
                long j7 = eh1Var.c;
                a62 a62Var = (a62) dx1Var.d;
                if (a62Var.i() && a62Var.l().a.g.length() != 0 && (bu0Var = a62Var.d) != null && bu0Var.d() != null) {
                    dx1Var.c(a62Var.l(), j7, false, v01.s);
                    z2 = true;
                }
                if (z2) {
                    eh1Var.a();
                }
                return nc2.a;
        }
    }

    public /* synthetic */ q(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
    }
}
