package defpackage;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j extends zd0 implements kd0 {
    public final /* synthetic */ byte m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i, Object obj, Class cls, String str, String str2, int i2, byte b) {
        super(i, obj, cls, str, str2, i2);
        this.m = b;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0083  */
    /* JADX WARN: Code duplicated, block: B:26:0x0092  */
    @Override // defpackage.kd0
    public final Object k(Object obj) {
        Object[] objArr;
        pp ppVar;
        kp0 kp0VarK;
        Integer numValueOf;
        byte b = this.m;
        boolean z = true;
        byte b2 = 0;
        gv gvVar = null;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                ao aoVar = (ao) obj2;
                i21 i21Var = aoVar.G;
                if (zBooleanValue) {
                    aoVar.L0();
                } else {
                    if (aoVar.v != null) {
                        Object[] objArr2 = i21Var.c;
                        long[] jArr = i21Var.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i = 0;
                            while (true) {
                                long j = jArr[i];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i2 = 8;
                                    int i3 = 8 - ((~(i - length)) >>> 31);
                                    int i4 = 0;
                                    while (i4 < i3) {
                                        if ((j & 255) < 128) {
                                            wi2.v(aoVar.s0(), null, new o(aoVar, (yi1) objArr2[(i << 3) + i4], gvVar, b2), 3);
                                        }
                                        j >>= i2;
                                        i4++;
                                        i2 = i2;
                                        objArr2 = objArr2;
                                    }
                                    objArr = objArr2;
                                    if (i3 == i2) {
                                    }
                                } else {
                                    objArr = objArr2;
                                }
                                if (i != length) {
                                    i++;
                                    objArr2 = objArr;
                                }
                            }
                        }
                        yi1 yi1Var = aoVar.I;
                        if (yi1Var != null) {
                            wi2.v(aoVar.s0(), null, new o(aoVar, yi1Var, gvVar, (byte) 1), 3);
                        }
                    }
                    i21Var.a();
                    aoVar.I = null;
                }
                return nc2Var;
            case 1:
                ((Set) obj).getClass();
                dn0 dn0Var = (dn0) obj2;
                ReentrantLock reentrantLock = dn0Var.d;
                reentrantLock.lock();
                try {
                    List listV0 = oo.v0(dn0Var.c.values());
                    reentrantLock.unlock();
                    Iterator it = listV0.iterator();
                    if (!it.hasNext()) {
                        return nc2Var;
                    }
                    ((w71) it.next()).getClass();
                    throw null;
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            case 2:
                ((pn0) obj2).n((Throwable) obj);
                return nc2Var;
            case 3:
                long j2 = ((x71) obj).a;
                f42 f42Var = (f42) obj2;
                f42Var.getClass();
                k42 k42Var = (k42) wa2.i(f42Var, l42.a);
                if (k42Var != null) {
                    wi2.v(f42Var.s0(), null, new l(f42Var, j2, k42Var, new e42(f42Var, j2), (gv) null), 3);
                }
                return nc2Var;
            case 4:
                ((y32) obj2).b.a((kd0) obj);
                return nc2Var;
            default:
                KeyEvent keyEvent = ((lp0) obj).a;
                h52 h52Var = (h52) obj2;
                c72 c72Var = h52Var.f;
                boolean z2 = h52Var.d;
                if (keyEvent.getAction() != 0 || Character.isISOControl(keyEvent.getUnicodeChar())) {
                    ppVar = null;
                } else {
                    rx rxVar = h52Var.i;
                    rxVar.getClass();
                    int unicodeChar = keyEvent.getUnicodeChar();
                    if ((Integer.MIN_VALUE & unicodeChar) != 0) {
                        rxVar.a = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
                        numValueOf = null;
                    } else {
                        Integer num = rxVar.a;
                        if (num != null) {
                            rxVar.a = null;
                            int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
                            Integer numValueOf2 = Integer.valueOf(deadChar);
                            if (deadChar == 0) {
                                numValueOf2 = null;
                            }
                            if (numValueOf2 != null) {
                                unicodeChar = numValueOf2.intValue();
                            }
                            numValueOf = Integer.valueOf(unicodeChar);
                        } else {
                            numValueOf = Integer.valueOf(unicodeChar);
                        }
                    }
                    if (numValueOf != null) {
                        ppVar = new pp(new StringBuilder().appendCodePoint(numValueOf.intValue()).toString(), 1);
                    } else {
                        ppVar = null;
                    }
                }
                if (ppVar != null) {
                    if (z2) {
                        h52Var.a(d91.C(ppVar));
                        c72Var.a = null;
                    } else {
                        z = false;
                    }
                } else if (np0.y(keyEvent) != 2 || (kp0VarK = to1.d.k(keyEvent)) == null || (kp0VarK.f && !z2)) {
                    z = false;
                } else {
                    ul1 ul1Var = new ul1();
                    ul1Var.f = true;
                    ia iaVar = new ia((Object) kp0VarK, (Object) h52Var, (Object) ul1Var, (byte) 12);
                    i62 i62Var = h52Var.c;
                    k52 k52Var = new k52(i62Var, h52Var.g, h52Var.a.d(), c72Var);
                    iaVar.k(k52Var);
                    boolean zB = d72.b(k52Var.f, i62Var.b);
                    xb xbVar = k52Var.g;
                    if (!zB || !sm.d(xbVar, i62Var.a)) {
                        h52Var.j.k(i62.a(i62Var, xbVar, k52Var.f, 4));
                    }
                    h52Var.h.e = true;
                    z = ul1Var.f;
                }
                return Boolean.valueOf(z);
        }
    }
}
