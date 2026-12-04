package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wh0 implements Closeable {
    public static final Logger i;
    public final mk f;
    public final vh0 g;
    public final zg0 h;

    static {
        Logger logger = Logger.getLogger(jh0.class.getName());
        logger.getClass();
        i = logger;
    }

    public wh0(sk1 sk1Var) {
        sk1Var.getClass();
        this.f = sk1Var;
        vh0 vh0Var = new vh0(sk1Var);
        this.g = vh0Var;
        this.h = new zg0(vh0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b(boolean z, oh0 oh0Var) throws IOException {
        int i2;
        boolean z2;
        int i3;
        Object[] array;
        boolean z3 = false;
        try {
            this.f.L(9L);
            int iO = cd2.o(this.f);
            if (iO > 16384) {
                dk.v(hz1.k("FRAME_SIZE_ERROR: ", iO));
                return false;
            }
            int i4 = this.f.readByte() & 255;
            byte b = this.f.readByte();
            int i5 = b & 255;
            int i6 = this.f.readInt();
            int i7 = i6 & Integer.MAX_VALUE;
            Logger logger = i;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine(jh0.a(true, i7, iO, i4, i5));
            }
            if (z && i4 != 4) {
                StringBuilder sb = new StringBuilder("Expected a SETTINGS frame but was ");
                String[] strArr = jh0.b;
                sb.append(i4 < strArr.length ? strArr[i4] : cd2.g("0x%02x", Integer.valueOf(i4)));
                throw new IOException(sb.toString());
            }
            byte b2 = 2;
            switch (i4) {
                case 0:
                    d(oh0Var, iO, i5, i7);
                    return true;
                case 1:
                    p(oh0Var, iO, i5, i7);
                    return true;
                case 2:
                    if (iO != 5) {
                        dk.v(hz1.j(iO, "TYPE_PRIORITY length: ", " != 5"));
                        return false;
                    }
                    if (i7 == 0) {
                        dk.v("TYPE_PRIORITY streamId == 0");
                        return false;
                    }
                    mk mkVar = this.f;
                    mkVar.readInt();
                    mkVar.readByte();
                    return true;
                case 3:
                    if (iO != 4) {
                        dk.v(hz1.j(iO, "TYPE_RST_STREAM length: ", " != 4"));
                        return false;
                    }
                    if (i7 == 0) {
                        dk.v("TYPE_RST_STREAM streamId == 0");
                        return false;
                    }
                    int i8 = this.f.readInt();
                    int[] iArrY = hz1.y(14);
                    int length = iArrY.length;
                    int i9 = 0;
                    while (true) {
                        if (i9 < length) {
                            int i10 = iArrY[i9];
                            if (hz1.a(i10) == i8) {
                                i2 = i10;
                            } else {
                                i9++;
                            }
                        } else {
                            i2 = 0;
                        }
                    }
                    if (i2 == 0) {
                        dk.v(hz1.k("TYPE_RST_STREAM unexpected error code: ", i8));
                        return false;
                    }
                    th0 th0Var = oh0Var.g;
                    if (i7 != 0 && (i6 & 1) == 0) {
                        th0Var.n.c(new nh0(th0Var.h + '[' + i7 + "] onReset", th0Var, i7, i2, (byte) 1), 0L);
                        return true;
                    }
                    ai0 ai0VarK = th0Var.k(i7);
                    if (ai0VarK == null) {
                        return true;
                    }
                    synchronized (ai0VarK) {
                        try {
                            if (i2 == 0) {
                                throw null;
                            }
                            if (ai0VarK.m == 0) {
                                ai0VarK.m = i2;
                                ai0VarK.notifyAll();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return true;
                case 4:
                    mk mkVar2 = this.f;
                    if (i7 != 0) {
                        dk.v("TYPE_SETTINGS streamId != 0");
                        return false;
                    }
                    if ((b & 1) == 0) {
                        if (iO % 6 != 0) {
                            dk.v(hz1.k("TYPE_SETTINGS length % 6 != 0: ", iO));
                            return false;
                        }
                        ew1 ew1Var = new ew1();
                        yl0 yl0VarJ = za1.J(za1.L(0, iO), 6);
                        int i11 = yl0VarJ.f;
                        int i12 = yl0VarJ.g;
                        int i13 = yl0VarJ.h;
                        if ((i13 > 0 && i11 <= i12) || (i13 < 0 && i12 <= i11)) {
                            while (true) {
                                short s = mkVar2.readShort();
                                byte[] bArr = cd2.a;
                                int i14 = s & 65535;
                                int i15 = mkVar2.readInt();
                                if (i14 == 2) {
                                    z2 = z3;
                                    if (i15 != 0 && i15 != 1) {
                                        dk.v("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                                        return z2;
                                    }
                                } else if (i14 == 3) {
                                    z2 = z3;
                                    i14 = 4;
                                } else if (i14 == 4) {
                                    z2 = z3;
                                    if (i15 < 0) {
                                        dk.v("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                                        return z2;
                                    }
                                    i14 = 7;
                                } else if (i14 != 5) {
                                    z2 = z3;
                                } else {
                                    z2 = z3;
                                    if (i15 < 16384 || i15 > 16777215) {
                                        dk.v(hz1.k("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: ", i15));
                                        return z2;
                                    }
                                }
                                ew1Var.b(i14, i15);
                                if (i11 != i12) {
                                    i11 += i13;
                                    z3 = z2;
                                }
                            }
                        }
                        th0 th0Var2 = oh0Var.g;
                        th0Var2.m.c(new mh0(hz1.p(new StringBuilder(), th0Var2.h, " applyAndAckSettings"), oh0Var, ew1Var, b2), 0L);
                        return true;
                    }
                    if (iO != 0) {
                        dk.v("FRAME_SIZE_ERROR ack frame should be empty!");
                        return false;
                    }
                    break;
                case 5:
                    q(oh0Var, iO, i5, i7);
                    return true;
                case 6:
                    if (iO != 8) {
                        dk.v(hz1.k("TYPE_PING length != 8: ", iO));
                        return false;
                    }
                    if (i7 != 0) {
                        dk.v("TYPE_PING streamId != 0");
                        return false;
                    }
                    int i16 = this.f.readInt();
                    int i17 = this.f.readInt();
                    Object[] objArr = (b & 1) != 0 ? 1 : 0;
                    th0 th0Var3 = oh0Var.g;
                    if (objArr == 0) {
                        th0Var3.m.c(new nh0(hz1.p(new StringBuilder(), oh0Var.g.h, " ping"), oh0Var.g, i16, i17, (byte) 0), 0L);
                        return true;
                    }
                    synchronized (th0Var3) {
                        try {
                            if (i16 == 1) {
                                th0Var3.q++;
                            } else if (i16 == 2) {
                                th0Var3.s++;
                            } else if (i16 == 3) {
                                th0Var3.notifyAll();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return true;
                case 7:
                    if (iO < 8) {
                        dk.v(hz1.k("TYPE_GOAWAY length < 8: ", iO));
                        return false;
                    }
                    if (i7 != 0) {
                        dk.v("TYPE_GOAWAY streamId != 0");
                        return false;
                    }
                    int i18 = this.f.readInt();
                    int i19 = this.f.readInt();
                    int i20 = iO - 8;
                    int[] iArrY2 = hz1.y(14);
                    int length2 = iArrY2.length;
                    int i21 = 0;
                    while (true) {
                        if (i21 < length2) {
                            i3 = iArrY2[i21];
                            if (hz1.a(i3) != i19) {
                                i21++;
                            }
                        } else {
                            i3 = 0;
                        }
                    }
                    if (i3 == 0) {
                        dk.v(hz1.k("TYPE_GOAWAY unexpected error code: ", i19));
                        return false;
                    }
                    el elVarJ = el.i;
                    if (i20 > 0) {
                        elVarJ = this.f.j(i20);
                    }
                    elVarJ.getClass();
                    elVarJ.a();
                    th0 th0Var4 = oh0Var.g;
                    synchronized (th0Var4) {
                        array = th0Var4.g.values().toArray(new ai0[0]);
                        th0Var4.k = true;
                    }
                    for (ai0 ai0Var : (ai0[]) array) {
                        if (ai0Var.a > i18 && ai0Var.g()) {
                            synchronized (ai0Var) {
                                if (ai0Var.m == 0) {
                                    ai0Var.m = 8;
                                    ai0Var.notifyAll();
                                }
                                break;
                            }
                            oh0Var.g.k(ai0Var.a);
                        }
                    }
                    break;
                    break;
                case EstadoUi.Error.$stable /* 8 */:
                    if (iO != 4) {
                        dk.v(hz1.k("TYPE_WINDOW_UPDATE length !=4: ", iO));
                        return false;
                    }
                    long j = 2147483647L & ((long) this.f.readInt());
                    if (j == 0) {
                        dk.v("windowSizeIncrement was 0");
                        return false;
                    }
                    th0 th0Var5 = oh0Var.g;
                    if (i7 == 0) {
                        synchronized (th0Var5) {
                            th0Var5.z += j;
                            th0Var5.notifyAll();
                        }
                        return true;
                    }
                    ai0 ai0VarD = th0Var5.d(i7);
                    if (ai0VarD != null) {
                        synchronized (ai0VarD) {
                            ai0VarD.f += j;
                            if (j > 0) {
                                ai0VarD.notifyAll();
                            }
                            break;
                        }
                        return true;
                    }
                    break;
                default:
                    this.f.skip(iO);
                    return true;
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f.close();
    }

    public final void d(oh0 oh0Var, int i2, int i3, int i4) throws IOException {
        int i5;
        boolean z;
        boolean z2;
        if (i4 == 0) {
            dk.v("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
            return;
        }
        boolean z3 = (i3 & 1) != 0;
        if ((i3 & 32) != 0) {
            dk.v("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
            return;
        }
        if ((i3 & 8) != 0) {
            byte b = this.f.readByte();
            byte[] bArr = cd2.a;
            i5 = b & 255;
        } else {
            i5 = 0;
        }
        int iY = wa2.y(i2, i3, i5);
        mk mkVar = this.f;
        th0 th0Var = oh0Var.g;
        if (i4 != 0 && (i4 & 1) == 0) {
            ek ekVar = new ek();
            long j = iY;
            mkVar.L(j);
            mkVar.x(ekVar, j);
            th0Var.n.c(new ph0(th0Var.h + '[' + i4 + "] onData", th0Var, i4, ekVar, iY, z3), 0L);
        } else {
            ai0 ai0VarD = th0Var.d(i4);
            if (ai0VarD == null) {
                oh0Var.g.v(i4, 2);
                long j2 = iY;
                oh0Var.g.q(j2);
                mkVar.skip(j2);
            } else {
                byte[] bArr2 = cd2.a;
                yh0 yh0Var = ai0VarD.i;
                long j3 = iY;
                yh0Var.getClass();
                long j4 = j3;
                while (true) {
                    ai0 ai0Var = yh0Var.k;
                    if (j4 <= 0) {
                        byte[] bArr3 = cd2.a;
                        ai0Var.b.q(j3);
                        break;
                    }
                    synchronized (ai0Var) {
                        z = yh0Var.g;
                        z2 = yh0Var.i.g + j4 > yh0Var.f;
                    }
                    if (z2) {
                        mkVar.skip(j4);
                        yh0Var.k.e(4);
                        break;
                    }
                    if (z) {
                        mkVar.skip(j4);
                        break;
                    }
                    long jX = mkVar.x(yh0Var.h, j4);
                    if (jX == -1) {
                        throw new EOFException();
                    }
                    j4 -= jX;
                    ai0 ai0Var2 = yh0Var.k;
                    synchronized (ai0Var2) {
                        try {
                            if (yh0Var.j) {
                                yh0Var.h.p();
                            } else {
                                ek ekVar2 = yh0Var.i;
                                boolean z4 = ekVar2.g == 0;
                                ekVar2.V(yh0Var.h);
                                if (z4) {
                                    ai0Var2.notifyAll();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                if (z3) {
                    ai0VarD.i(cd2.b, true);
                }
            }
        }
        this.f.skip(i5);
    }

    public final List k(int i2, int i3, int i4, int i5) throws IOException {
        vh0 vh0Var = this.g;
        vh0Var.j = i2;
        vh0Var.g = i2;
        vh0Var.k = i3;
        vh0Var.h = i4;
        vh0Var.i = i5;
        zg0 zg0Var = this.h;
        sk1 sk1Var = zg0Var.c;
        ArrayList arrayList = zg0Var.b;
        while (!sk1Var.b()) {
            byte b = sk1Var.readByte();
            byte[] bArr = cd2.a;
            int i6 = b & 255;
            if (i6 == 128) {
                dk.v("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int iE = zg0Var.e(i6, 127);
                int i7 = iE - 1;
                if (i7 >= 0) {
                    dg0[] dg0VarArr = bh0.a;
                    if (i7 <= dg0VarArr.length - 1) {
                        arrayList.add(dg0VarArr[i7]);
                    }
                }
                int length = zg0Var.e + 1 + (i7 - bh0.a.length);
                if (length >= 0) {
                    dg0[] dg0VarArr2 = zg0Var.d;
                    if (length < dg0VarArr2.length) {
                        dg0 dg0Var = dg0VarArr2[length];
                        dg0Var.getClass();
                        arrayList.add(dg0Var);
                    }
                }
                dk.v(hz1.k("Header index too large ", iE));
                return null;
            }
            if (i6 == 64) {
                dg0[] dg0VarArr3 = bh0.a;
                el elVarD = zg0Var.d();
                bh0.a(elVarD);
                zg0Var.c(new dg0(elVarD, zg0Var.d()));
            } else if ((b & 64) == 64) {
                zg0Var.c(new dg0(zg0Var.b(zg0Var.e(i6, 63) - 1), zg0Var.d()));
            } else if ((b & 32) == 32) {
                int iE2 = zg0Var.e(i6, 31);
                zg0Var.a = iE2;
                if (iE2 < 0 || iE2 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + zg0Var.a);
                }
                int i8 = zg0Var.g;
                if (iE2 < i8) {
                    if (iE2 == 0) {
                        dg0[] dg0VarArr4 = zg0Var.d;
                        kf.g0(dg0VarArr4, 0, dg0VarArr4.length);
                        zg0Var.e = zg0Var.d.length - 1;
                        zg0Var.f = 0;
                        zg0Var.g = 0;
                    } else {
                        zg0Var.a(i8 - iE2);
                    }
                }
            } else if (i6 == 16 || i6 == 0) {
                dg0[] dg0VarArr5 = bh0.a;
                el elVarD2 = zg0Var.d();
                bh0.a(elVarD2);
                arrayList.add(new dg0(elVarD2, zg0Var.d()));
            } else {
                arrayList.add(new dg0(zg0Var.b(zg0Var.e(i6, 15) - 1), zg0Var.d()));
            }
        }
        List listV0 = oo.v0(arrayList);
        arrayList.clear();
        return listV0;
    }

    public final void p(oh0 oh0Var, int i2, int i3, int i4) throws IOException {
        int i5;
        if (i4 == 0) {
            dk.v("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        byte b = 1;
        boolean z2 = (i3 & 1) != 0;
        if ((i3 & 8) != 0) {
            byte b2 = this.f.readByte();
            byte[] bArr = cd2.a;
            i5 = b2 & 255;
        } else {
            i5 = 0;
        }
        if ((i3 & 32) != 0) {
            mk mkVar = this.f;
            mkVar.readInt();
            mkVar.readByte();
            byte[] bArr2 = cd2.a;
            i2 -= 5;
        }
        List listK = k(wa2.y(i2, i3, i5), i5, i3, i4);
        th0 th0Var = oh0Var.g;
        if (i4 != 0 && (i4 & 1) == 0) {
            z = true;
        }
        if (z) {
            th0Var.n.c(new qh0(th0Var.h + '[' + i4 + "] onHeaders", th0Var, i4, listK, z2), 0L);
            return;
        }
        synchronized (th0Var) {
            ai0 ai0VarD = th0Var.d(i4);
            if (ai0VarD != null) {
                ai0VarD.i(cd2.q(listK), z2);
                return;
            }
            if (th0Var.k) {
                return;
            }
            if (i4 <= th0Var.i) {
                return;
            }
            if (i4 % 2 == th0Var.j % 2) {
                return;
            }
            ai0 ai0Var = new ai0(i4, th0Var, false, z2, cd2.q(listK));
            th0Var.i = i4;
            th0Var.g.put(Integer.valueOf(i4), ai0Var);
            th0Var.l.d().c(new mh0(th0Var.h + '[' + i4 + "] onStream", th0Var, ai0Var, b), 0L);
        }
    }

    public final void q(oh0 oh0Var, int i2, int i3, int i4) throws IOException {
        int i5;
        if (i4 == 0) {
            dk.v("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i3 & 8) != 0) {
            byte b = this.f.readByte();
            byte[] bArr = cd2.a;
            i5 = b & 255;
        } else {
            i5 = 0;
        }
        int i6 = this.f.readInt() & Integer.MAX_VALUE;
        List listK = k(wa2.y(i2 - 4, i3, i5), i5, i3, i4);
        th0 th0Var = oh0Var.g;
        synchronized (th0Var) {
            if (th0Var.D.contains(Integer.valueOf(i6))) {
                th0Var.v(i6, 2);
                return;
            }
            th0Var.D.add(Integer.valueOf(i6));
            th0Var.n.c(new qh0(th0Var.h + '[' + i6 + "] onRequest", th0Var, i6, listK), 0L);
        }
    }
}
