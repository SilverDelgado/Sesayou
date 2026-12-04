package defpackage;

import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Paint;
import android.os.Build;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import es.uma.seguridad.appbase.R;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d91 {
    public static final va2 A;
    public static boolean B = false;
    public static Method C = null;
    public static boolean D = false;
    public static Field E;
    public static final bp f = bp.l;
    public static final bp g;
    public static final bp h;
    public static final bp i;
    public static final bp j;
    public static final bp k;
    public static final Object[] l;
    public static final tg1 m;
    public static final go n;
    public static go o;
    public static final SerialDescriptor[] p;
    public static final c81 q;
    public static final l20 r;
    public static final va2 s;
    public static final va2 t;
    public static final va2 u;
    public static final va2 v;
    public static final va2 w;
    public static final va2 x;
    public static final va2 y;
    public static final va2 z;

    static {
        bp bpVar = bp.h;
        g = bpVar;
        h = bp.m;
        bp bpVar2 = bp.i;
        i = bpVar2;
        j = bpVar;
        k = bpVar2;
        final byte b = 0;
        l = new Object[0];
        m = new tg1(null, new fg1());
        n = new go(null, null, null);
        p = new SerialDescriptor[0];
        byte b2 = 26;
        final byte b3 = 8;
        q = new c81(new re((byte) 21), new au0(b2), b3);
        r = new l20();
        final byte b4 = 11;
        s = new va2(new xq1((byte) 24), new kd0() { // from class: od2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                switch (b4) {
                    case 0:
                        pb pbVar = (pb) obj;
                        return new j20((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
                    case 1:
                        hx1 hx1Var = (hx1) obj;
                        return new pb(Float.intBitsToFloat((int) (hx1Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hx1Var.a)));
                    case 2:
                        pb pbVar2 = (pb) obj;
                        return new hx1((((long) Float.floatToRawIntBits(pbVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar2.a)) << 32));
                    case 3:
                        x71 x71Var = (x71) obj;
                        return new pb(Float.intBitsToFloat((int) (x71Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & x71Var.a)));
                    case 4:
                        pb pbVar3 = (pb) obj;
                        return new x71((((long) Float.floatToRawIntBits(pbVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar3.a)) << 32));
                    case 5:
                        long j2 = ((xl0) obj).a;
                        return new pb((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 6:
                        pb pbVar4 = (pb) obj;
                        return new xl0((((long) Math.round(pbVar4.b)) & 4294967295L) | (((long) Math.round(pbVar4.a)) << 32));
                    case 7:
                        long j3 = ((fm0) obj).a;
                        return new pb((int) (j3 >> 32), (int) (4294967295L & j3));
                    case EstadoUi.Error.$stable /* 8 */:
                        pb pbVar5 = (pb) obj;
                        int iRound = Math.round(pbVar5.a);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(pbVar5.b);
                        return new fm0((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case 9:
                        rl1 rl1Var = (rl1) obj;
                        return new rb(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
                    case 10:
                        rb rbVar = (rb) obj;
                        return new rl1(rbVar.a, rbVar.b, rbVar.c, rbVar.d);
                    case 11:
                        return Float.valueOf(((ob) obj).a);
                    default:
                        bi2 bi2Var = (bi2) obj;
                        bi2Var.getClass();
                        return bi2Var;
                }
            }
        });
        t = new va2(new xq1((byte) 25), new xq1(b2));
        u = new va2(new xq1((byte) 27), new xq1((byte) 28));
        v = new va2(new xq1((byte) 29), new kd0() { // from class: od2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                switch (b) {
                    case 0:
                        pb pbVar = (pb) obj;
                        return new j20((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
                    case 1:
                        hx1 hx1Var = (hx1) obj;
                        return new pb(Float.intBitsToFloat((int) (hx1Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hx1Var.a)));
                    case 2:
                        pb pbVar2 = (pb) obj;
                        return new hx1((((long) Float.floatToRawIntBits(pbVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar2.a)) << 32));
                    case 3:
                        x71 x71Var = (x71) obj;
                        return new pb(Float.intBitsToFloat((int) (x71Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & x71Var.a)));
                    case 4:
                        pb pbVar3 = (pb) obj;
                        return new x71((((long) Float.floatToRawIntBits(pbVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar3.a)) << 32));
                    case 5:
                        long j2 = ((xl0) obj).a;
                        return new pb((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 6:
                        pb pbVar4 = (pb) obj;
                        return new xl0((((long) Math.round(pbVar4.b)) & 4294967295L) | (((long) Math.round(pbVar4.a)) << 32));
                    case 7:
                        long j3 = ((fm0) obj).a;
                        return new pb((int) (j3 >> 32), (int) (4294967295L & j3));
                    case EstadoUi.Error.$stable /* 8 */:
                        pb pbVar5 = (pb) obj;
                        int iRound = Math.round(pbVar5.a);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(pbVar5.b);
                        return new fm0((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case 9:
                        rl1 rl1Var = (rl1) obj;
                        return new rb(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
                    case 10:
                        rb rbVar = (rb) obj;
                        return new rl1(rbVar.a, rbVar.b, rbVar.c, rbVar.d);
                    case 11:
                        return Float.valueOf(((ob) obj).a);
                    default:
                        bi2 bi2Var = (bi2) obj;
                        bi2Var.getClass();
                        return bi2Var;
                }
            }
        });
        final byte b5 = 1;
        final byte b6 = 2;
        w = new va2(new kd0() { // from class: od2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                switch (b5) {
                    case 0:
                        pb pbVar = (pb) obj;
                        return new j20((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
                    case 1:
                        hx1 hx1Var = (hx1) obj;
                        return new pb(Float.intBitsToFloat((int) (hx1Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hx1Var.a)));
                    case 2:
                        pb pbVar2 = (pb) obj;
                        return new hx1((((long) Float.floatToRawIntBits(pbVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar2.a)) << 32));
                    case 3:
                        x71 x71Var = (x71) obj;
                        return new pb(Float.intBitsToFloat((int) (x71Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & x71Var.a)));
                    case 4:
                        pb pbVar3 = (pb) obj;
                        return new x71((((long) Float.floatToRawIntBits(pbVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar3.a)) << 32));
                    case 5:
                        long j2 = ((xl0) obj).a;
                        return new pb((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 6:
                        pb pbVar4 = (pb) obj;
                        return new xl0((((long) Math.round(pbVar4.b)) & 4294967295L) | (((long) Math.round(pbVar4.a)) << 32));
                    case 7:
                        long j3 = ((fm0) obj).a;
                        return new pb((int) (j3 >> 32), (int) (4294967295L & j3));
                    case EstadoUi.Error.$stable /* 8 */:
                        pb pbVar5 = (pb) obj;
                        int iRound = Math.round(pbVar5.a);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(pbVar5.b);
                        return new fm0((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case 9:
                        rl1 rl1Var = (rl1) obj;
                        return new rb(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
                    case 10:
                        rb rbVar = (rb) obj;
                        return new rl1(rbVar.a, rbVar.b, rbVar.c, rbVar.d);
                    case 11:
                        return Float.valueOf(((ob) obj).a);
                    default:
                        bi2 bi2Var = (bi2) obj;
                        bi2Var.getClass();
                        return bi2Var;
                }
            }
        }, new kd0() { // from class: od2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                switch (b6) {
                    case 0:
                        pb pbVar = (pb) obj;
                        return new j20((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
                    case 1:
                        hx1 hx1Var = (hx1) obj;
                        return new pb(Float.intBitsToFloat((int) (hx1Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hx1Var.a)));
                    case 2:
                        pb pbVar2 = (pb) obj;
                        return new hx1((((long) Float.floatToRawIntBits(pbVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar2.a)) << 32));
                    case 3:
                        x71 x71Var = (x71) obj;
                        return new pb(Float.intBitsToFloat((int) (x71Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & x71Var.a)));
                    case 4:
                        pb pbVar3 = (pb) obj;
                        return new x71((((long) Float.floatToRawIntBits(pbVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar3.a)) << 32));
                    case 5:
                        long j2 = ((xl0) obj).a;
                        return new pb((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 6:
                        pb pbVar4 = (pb) obj;
                        return new xl0((((long) Math.round(pbVar4.b)) & 4294967295L) | (((long) Math.round(pbVar4.a)) << 32));
                    case 7:
                        long j3 = ((fm0) obj).a;
                        return new pb((int) (j3 >> 32), (int) (4294967295L & j3));
                    case EstadoUi.Error.$stable /* 8 */:
                        pb pbVar5 = (pb) obj;
                        int iRound = Math.round(pbVar5.a);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(pbVar5.b);
                        return new fm0((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case 9:
                        rl1 rl1Var = (rl1) obj;
                        return new rb(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
                    case 10:
                        rb rbVar = (rb) obj;
                        return new rl1(rbVar.a, rbVar.b, rbVar.c, rbVar.d);
                    case 11:
                        return Float.valueOf(((ob) obj).a);
                    default:
                        bi2 bi2Var = (bi2) obj;
                        bi2Var.getClass();
                        return bi2Var;
                }
            }
        });
        final byte b7 = 3;
        final byte b8 = 4;
        x = new va2(new kd0() { // from class: od2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                switch (b7) {
                    case 0:
                        pb pbVar = (pb) obj;
                        return new j20((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
                    case 1:
                        hx1 hx1Var = (hx1) obj;
                        return new pb(Float.intBitsToFloat((int) (hx1Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hx1Var.a)));
                    case 2:
                        pb pbVar2 = (pb) obj;
                        return new hx1((((long) Float.floatToRawIntBits(pbVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar2.a)) << 32));
                    case 3:
                        x71 x71Var = (x71) obj;
                        return new pb(Float.intBitsToFloat((int) (x71Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & x71Var.a)));
                    case 4:
                        pb pbVar3 = (pb) obj;
                        return new x71((((long) Float.floatToRawIntBits(pbVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar3.a)) << 32));
                    case 5:
                        long j2 = ((xl0) obj).a;
                        return new pb((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 6:
                        pb pbVar4 = (pb) obj;
                        return new xl0((((long) Math.round(pbVar4.b)) & 4294967295L) | (((long) Math.round(pbVar4.a)) << 32));
                    case 7:
                        long j3 = ((fm0) obj).a;
                        return new pb((int) (j3 >> 32), (int) (4294967295L & j3));
                    case EstadoUi.Error.$stable /* 8 */:
                        pb pbVar5 = (pb) obj;
                        int iRound = Math.round(pbVar5.a);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(pbVar5.b);
                        return new fm0((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case 9:
                        rl1 rl1Var = (rl1) obj;
                        return new rb(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
                    case 10:
                        rb rbVar = (rb) obj;
                        return new rl1(rbVar.a, rbVar.b, rbVar.c, rbVar.d);
                    case 11:
                        return Float.valueOf(((ob) obj).a);
                    default:
                        bi2 bi2Var = (bi2) obj;
                        bi2Var.getClass();
                        return bi2Var;
                }
            }
        }, new kd0() { // from class: od2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                switch (b8) {
                    case 0:
                        pb pbVar = (pb) obj;
                        return new j20((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
                    case 1:
                        hx1 hx1Var = (hx1) obj;
                        return new pb(Float.intBitsToFloat((int) (hx1Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hx1Var.a)));
                    case 2:
                        pb pbVar2 = (pb) obj;
                        return new hx1((((long) Float.floatToRawIntBits(pbVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar2.a)) << 32));
                    case 3:
                        x71 x71Var = (x71) obj;
                        return new pb(Float.intBitsToFloat((int) (x71Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & x71Var.a)));
                    case 4:
                        pb pbVar3 = (pb) obj;
                        return new x71((((long) Float.floatToRawIntBits(pbVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar3.a)) << 32));
                    case 5:
                        long j2 = ((xl0) obj).a;
                        return new pb((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 6:
                        pb pbVar4 = (pb) obj;
                        return new xl0((((long) Math.round(pbVar4.b)) & 4294967295L) | (((long) Math.round(pbVar4.a)) << 32));
                    case 7:
                        long j3 = ((fm0) obj).a;
                        return new pb((int) (j3 >> 32), (int) (4294967295L & j3));
                    case EstadoUi.Error.$stable /* 8 */:
                        pb pbVar5 = (pb) obj;
                        int iRound = Math.round(pbVar5.a);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(pbVar5.b);
                        return new fm0((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case 9:
                        rl1 rl1Var = (rl1) obj;
                        return new rb(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
                    case 10:
                        rb rbVar = (rb) obj;
                        return new rl1(rbVar.a, rbVar.b, rbVar.c, rbVar.d);
                    case 11:
                        return Float.valueOf(((ob) obj).a);
                    default:
                        bi2 bi2Var = (bi2) obj;
                        bi2Var.getClass();
                        return bi2Var;
                }
            }
        });
        final byte b9 = 5;
        final byte b10 = 6;
        y = new va2(new kd0() { // from class: od2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                switch (b9) {
                    case 0:
                        pb pbVar = (pb) obj;
                        return new j20((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
                    case 1:
                        hx1 hx1Var = (hx1) obj;
                        return new pb(Float.intBitsToFloat((int) (hx1Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hx1Var.a)));
                    case 2:
                        pb pbVar2 = (pb) obj;
                        return new hx1((((long) Float.floatToRawIntBits(pbVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar2.a)) << 32));
                    case 3:
                        x71 x71Var = (x71) obj;
                        return new pb(Float.intBitsToFloat((int) (x71Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & x71Var.a)));
                    case 4:
                        pb pbVar3 = (pb) obj;
                        return new x71((((long) Float.floatToRawIntBits(pbVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar3.a)) << 32));
                    case 5:
                        long j2 = ((xl0) obj).a;
                        return new pb((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 6:
                        pb pbVar4 = (pb) obj;
                        return new xl0((((long) Math.round(pbVar4.b)) & 4294967295L) | (((long) Math.round(pbVar4.a)) << 32));
                    case 7:
                        long j3 = ((fm0) obj).a;
                        return new pb((int) (j3 >> 32), (int) (4294967295L & j3));
                    case EstadoUi.Error.$stable /* 8 */:
                        pb pbVar5 = (pb) obj;
                        int iRound = Math.round(pbVar5.a);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(pbVar5.b);
                        return new fm0((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case 9:
                        rl1 rl1Var = (rl1) obj;
                        return new rb(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
                    case 10:
                        rb rbVar = (rb) obj;
                        return new rl1(rbVar.a, rbVar.b, rbVar.c, rbVar.d);
                    case 11:
                        return Float.valueOf(((ob) obj).a);
                    default:
                        bi2 bi2Var = (bi2) obj;
                        bi2Var.getClass();
                        return bi2Var;
                }
            }
        }, new kd0() { // from class: od2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                switch (b10) {
                    case 0:
                        pb pbVar = (pb) obj;
                        return new j20((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
                    case 1:
                        hx1 hx1Var = (hx1) obj;
                        return new pb(Float.intBitsToFloat((int) (hx1Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hx1Var.a)));
                    case 2:
                        pb pbVar2 = (pb) obj;
                        return new hx1((((long) Float.floatToRawIntBits(pbVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar2.a)) << 32));
                    case 3:
                        x71 x71Var = (x71) obj;
                        return new pb(Float.intBitsToFloat((int) (x71Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & x71Var.a)));
                    case 4:
                        pb pbVar3 = (pb) obj;
                        return new x71((((long) Float.floatToRawIntBits(pbVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar3.a)) << 32));
                    case 5:
                        long j2 = ((xl0) obj).a;
                        return new pb((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 6:
                        pb pbVar4 = (pb) obj;
                        return new xl0((((long) Math.round(pbVar4.b)) & 4294967295L) | (((long) Math.round(pbVar4.a)) << 32));
                    case 7:
                        long j3 = ((fm0) obj).a;
                        return new pb((int) (j3 >> 32), (int) (4294967295L & j3));
                    case EstadoUi.Error.$stable /* 8 */:
                        pb pbVar5 = (pb) obj;
                        int iRound = Math.round(pbVar5.a);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(pbVar5.b);
                        return new fm0((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case 9:
                        rl1 rl1Var = (rl1) obj;
                        return new rb(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
                    case 10:
                        rb rbVar = (rb) obj;
                        return new rl1(rbVar.a, rbVar.b, rbVar.c, rbVar.d);
                    case 11:
                        return Float.valueOf(((ob) obj).a);
                    default:
                        bi2 bi2Var = (bi2) obj;
                        bi2Var.getClass();
                        return bi2Var;
                }
            }
        });
        final byte b11 = 7;
        z = new va2(new kd0() { // from class: od2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                switch (b11) {
                    case 0:
                        pb pbVar = (pb) obj;
                        return new j20((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
                    case 1:
                        hx1 hx1Var = (hx1) obj;
                        return new pb(Float.intBitsToFloat((int) (hx1Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hx1Var.a)));
                    case 2:
                        pb pbVar2 = (pb) obj;
                        return new hx1((((long) Float.floatToRawIntBits(pbVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar2.a)) << 32));
                    case 3:
                        x71 x71Var = (x71) obj;
                        return new pb(Float.intBitsToFloat((int) (x71Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & x71Var.a)));
                    case 4:
                        pb pbVar3 = (pb) obj;
                        return new x71((((long) Float.floatToRawIntBits(pbVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar3.a)) << 32));
                    case 5:
                        long j2 = ((xl0) obj).a;
                        return new pb((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 6:
                        pb pbVar4 = (pb) obj;
                        return new xl0((((long) Math.round(pbVar4.b)) & 4294967295L) | (((long) Math.round(pbVar4.a)) << 32));
                    case 7:
                        long j3 = ((fm0) obj).a;
                        return new pb((int) (j3 >> 32), (int) (4294967295L & j3));
                    case EstadoUi.Error.$stable /* 8 */:
                        pb pbVar5 = (pb) obj;
                        int iRound = Math.round(pbVar5.a);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(pbVar5.b);
                        return new fm0((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case 9:
                        rl1 rl1Var = (rl1) obj;
                        return new rb(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
                    case 10:
                        rb rbVar = (rb) obj;
                        return new rl1(rbVar.a, rbVar.b, rbVar.c, rbVar.d);
                    case 11:
                        return Float.valueOf(((ob) obj).a);
                    default:
                        bi2 bi2Var = (bi2) obj;
                        bi2Var.getClass();
                        return bi2Var;
                }
            }
        }, new kd0() { // from class: od2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                switch (b3) {
                    case 0:
                        pb pbVar = (pb) obj;
                        return new j20((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
                    case 1:
                        hx1 hx1Var = (hx1) obj;
                        return new pb(Float.intBitsToFloat((int) (hx1Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hx1Var.a)));
                    case 2:
                        pb pbVar2 = (pb) obj;
                        return new hx1((((long) Float.floatToRawIntBits(pbVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar2.a)) << 32));
                    case 3:
                        x71 x71Var = (x71) obj;
                        return new pb(Float.intBitsToFloat((int) (x71Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & x71Var.a)));
                    case 4:
                        pb pbVar3 = (pb) obj;
                        return new x71((((long) Float.floatToRawIntBits(pbVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar3.a)) << 32));
                    case 5:
                        long j2 = ((xl0) obj).a;
                        return new pb((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 6:
                        pb pbVar4 = (pb) obj;
                        return new xl0((((long) Math.round(pbVar4.b)) & 4294967295L) | (((long) Math.round(pbVar4.a)) << 32));
                    case 7:
                        long j3 = ((fm0) obj).a;
                        return new pb((int) (j3 >> 32), (int) (4294967295L & j3));
                    case EstadoUi.Error.$stable /* 8 */:
                        pb pbVar5 = (pb) obj;
                        int iRound = Math.round(pbVar5.a);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(pbVar5.b);
                        return new fm0((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case 9:
                        rl1 rl1Var = (rl1) obj;
                        return new rb(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
                    case 10:
                        rb rbVar = (rb) obj;
                        return new rl1(rbVar.a, rbVar.b, rbVar.c, rbVar.d);
                    case 11:
                        return Float.valueOf(((ob) obj).a);
                    default:
                        bi2 bi2Var = (bi2) obj;
                        bi2Var.getClass();
                        return bi2Var;
                }
            }
        });
        final byte b12 = 9;
        final byte b13 = 10;
        A = new va2(new kd0() { // from class: od2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                switch (b12) {
                    case 0:
                        pb pbVar = (pb) obj;
                        return new j20((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
                    case 1:
                        hx1 hx1Var = (hx1) obj;
                        return new pb(Float.intBitsToFloat((int) (hx1Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hx1Var.a)));
                    case 2:
                        pb pbVar2 = (pb) obj;
                        return new hx1((((long) Float.floatToRawIntBits(pbVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar2.a)) << 32));
                    case 3:
                        x71 x71Var = (x71) obj;
                        return new pb(Float.intBitsToFloat((int) (x71Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & x71Var.a)));
                    case 4:
                        pb pbVar3 = (pb) obj;
                        return new x71((((long) Float.floatToRawIntBits(pbVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar3.a)) << 32));
                    case 5:
                        long j2 = ((xl0) obj).a;
                        return new pb((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 6:
                        pb pbVar4 = (pb) obj;
                        return new xl0((((long) Math.round(pbVar4.b)) & 4294967295L) | (((long) Math.round(pbVar4.a)) << 32));
                    case 7:
                        long j3 = ((fm0) obj).a;
                        return new pb((int) (j3 >> 32), (int) (4294967295L & j3));
                    case EstadoUi.Error.$stable /* 8 */:
                        pb pbVar5 = (pb) obj;
                        int iRound = Math.round(pbVar5.a);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(pbVar5.b);
                        return new fm0((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case 9:
                        rl1 rl1Var = (rl1) obj;
                        return new rb(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
                    case 10:
                        rb rbVar = (rb) obj;
                        return new rl1(rbVar.a, rbVar.b, rbVar.c, rbVar.d);
                    case 11:
                        return Float.valueOf(((ob) obj).a);
                    default:
                        bi2 bi2Var = (bi2) obj;
                        bi2Var.getClass();
                        return bi2Var;
                }
            }
        }, new kd0() { // from class: od2
            @Override // defpackage.kd0
            public final Object k(Object obj) {
                switch (b13) {
                    case 0:
                        pb pbVar = (pb) obj;
                        return new j20((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
                    case 1:
                        hx1 hx1Var = (hx1) obj;
                        return new pb(Float.intBitsToFloat((int) (hx1Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & hx1Var.a)));
                    case 2:
                        pb pbVar2 = (pb) obj;
                        return new hx1((((long) Float.floatToRawIntBits(pbVar2.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar2.a)) << 32));
                    case 3:
                        x71 x71Var = (x71) obj;
                        return new pb(Float.intBitsToFloat((int) (x71Var.a >> 32)), Float.intBitsToFloat((int) (4294967295L & x71Var.a)));
                    case 4:
                        pb pbVar3 = (pb) obj;
                        return new x71((((long) Float.floatToRawIntBits(pbVar3.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar3.a)) << 32));
                    case 5:
                        long j2 = ((xl0) obj).a;
                        return new pb((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 6:
                        pb pbVar4 = (pb) obj;
                        return new xl0((((long) Math.round(pbVar4.b)) & 4294967295L) | (((long) Math.round(pbVar4.a)) << 32));
                    case 7:
                        long j3 = ((fm0) obj).a;
                        return new pb((int) (j3 >> 32), (int) (4294967295L & j3));
                    case EstadoUi.Error.$stable /* 8 */:
                        pb pbVar5 = (pb) obj;
                        int iRound = Math.round(pbVar5.a);
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        int iRound2 = Math.round(pbVar5.b);
                        return new fm0((((long) iRound) << 32) | (4294967295L & ((long) (iRound2 >= 0 ? iRound2 : 0))));
                    case 9:
                        rl1 rl1Var = (rl1) obj;
                        return new rb(rl1Var.a, rl1Var.b, rl1Var.c, rl1Var.d);
                    case 10:
                        rb rbVar = (rb) obj;
                        return new rl1(rbVar.a, rbVar.b, rbVar.c, rbVar.d);
                    case 11:
                        return Float.valueOf(((ob) obj).a);
                    default:
                        bi2 bi2Var = (bi2) obj;
                        bi2Var.getClass();
                        return bi2Var;
                }
            }
        });
    }

    public static final Paint A(s7 s7Var) {
        if (s7Var == null) {
            jk0.a("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + bm1.a(s7Var.getClass()).b());
        }
        return (Paint) s7Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void B(v30 v30Var) {
        if (((o01) v30Var).f.s) {
            to1.O(v30Var, 1).Y0();
        }
    }

    public static List C(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    public static List D(Object... objArr) {
        if (objArr.length <= 0) {
            return t50.f;
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    public static iw E(gw gwVar, hw hwVar) {
        hwVar.getClass();
        return sm.d(gwVar.getKey(), hwVar) ? r50.f : gwVar;
    }

    public static ArrayList F(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new xe(objArr, true));
    }

    public static final String G(tn tnVar) {
        tnVar.getClass();
        String strC = tnVar.c();
        if (strC == null) {
            strC = "<local class name not available>";
        }
        return hz1.m("Serializer for class '", strC, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n");
    }

    public static final p01 J(kd0 kd0Var) {
        return new pp0(kd0Var, null);
    }

    public static final p01 K(p01 p01Var, kd0 kd0Var) {
        return p01Var.c(new pp0(null, kd0Var));
    }

    public static final List L(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : C(list.get(0));
        }
        return t50.f;
    }

    public static iw M(gw gwVar, iw iwVar) {
        iwVar.getClass();
        return iwVar == r50.f ? gwVar : (iw) iwVar.y(new re((byte) 5), gwVar);
    }

    public static final long N(long j2, long j3) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) + ((int) (j3 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) + ((int) (j3 & 4294967295L)))) & 4294967295L);
    }

    public static final void O(Object[] objArr, int i2, int i3) {
        objArr.getClass();
        while (i2 < i3) {
            objArr[i2] = null;
            i2++;
        }
    }

    public static final long P(long j2) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j2 >> 32)));
        return (((long) Math.round(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32);
    }

    public static final long Q(float f2, long j2) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j2 >> 32)) - f2);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j2 & 4294967295L)) - f2);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }

    public static final p01 R(boolean z2, boolean z3, zc0 zc0Var) {
        p01 c12Var = m01.a;
        if (!z2 || !b12.a) {
            return c12Var;
        }
        if (z3) {
            c12Var = new c12(r);
        }
        return c12Var.c(new z02(zc0Var));
    }

    public static final String S(Object[] objArr, int i2, int i3, e0 e0Var) {
        StringBuilder sb = new StringBuilder((i3 * 3) + 2);
        sb.append("[");
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i2 + i4];
            if (obj == e0Var) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static void T() {
        throw new ArithmeticException("Index overflow has happened.");
    }

    public static final Object[] U(Collection collection) {
        collection.getClass();
        int size = collection.size();
        Object[] objArr = l;
        if (size == 0) {
            return objArr;
        }
        Iterator it = collection.iterator();
        if (!it.hasNext()) {
            return objArr;
        }
        Object[] objArrCopyOf = new Object[size];
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            objArrCopyOf[i2] = it.next();
            if (i3 >= objArrCopyOf.length) {
                if (!it.hasNext()) {
                    return objArrCopyOf;
                }
                int i4 = ((i3 * 3) + 1) >>> 1;
                if (i4 <= i3) {
                    i4 = 2147483645;
                    if (i3 >= 2147483645) {
                        throw new OutOfMemoryError();
                    }
                }
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
            } else if (!it.hasNext()) {
                return Arrays.copyOf(objArrCopyOf, i3);
            }
            i2 = i3;
        }
    }

    public static final Object[] V(Collection collection, Object[] objArr) {
        Object[] objArrCopyOf;
        collection.getClass();
        objArr.getClass();
        int size = collection.size();
        int i2 = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArrCopyOf = objArr;
                } else {
                    Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    objNewInstance.getClass();
                    objArrCopyOf = (Object[]) objNewInstance;
                }
                while (true) {
                    int i3 = i2 + 1;
                    objArrCopyOf[i2] = it.next();
                    if (i3 >= objArrCopyOf.length) {
                        if (!it.hasNext()) {
                            return objArrCopyOf;
                        }
                        int i4 = ((i3 * 3) + 1) >>> 1;
                        if (i4 <= i3) {
                            i4 = 2147483645;
                            if (i3 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, i4);
                    } else if (!it.hasNext()) {
                        if (objArrCopyOf != objArr) {
                            return Arrays.copyOf(objArrCopyOf, i3);
                        }
                        objArr[i3] = null;
                        return objArr;
                    }
                    i2 = i3;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
            return objArr;
        }
        return objArr;
    }

    public static final lz1 W(d11 d11Var, he0 he0Var) {
        c11 c11Var = (c11) he0Var.j(uy0.a);
        int iOrdinal = d11Var.ordinal();
        if (iOrdinal == 0) {
            c11Var.getClass();
            lz1 lz1Var = c11.b;
            lz1Var.getClass();
            return lz1Var;
        }
        if (iOrdinal == 1) {
            c11Var.getClass();
            lz1 lz1Var2 = c11.c;
            lz1Var2.getClass();
            return lz1Var2;
        }
        if (iOrdinal == 2) {
            c11Var.getClass();
            lz1 lz1Var3 = c11.d;
            lz1Var3.getClass();
            return lz1Var3;
        }
        if (iOrdinal == 3) {
            c11Var.getClass();
            lz1 lz1Var4 = c11.e;
            lz1Var4.getClass();
            return lz1Var4;
        }
        if (iOrdinal == 4) {
            c11Var.getClass();
            lz1 lz1Var5 = c11.f;
            lz1Var5.getClass();
            return lz1Var5;
        }
        if (iOrdinal != 5) {
            dk.n();
            return null;
        }
        c11Var.getClass();
        lz1 lz1Var6 = c11.g;
        lz1Var6.getClass();
        return lz1Var6;
    }

    public static final void c(p01 p01Var, jw1 jw1Var, km kmVar, lm lmVar, uq uqVar, he0 he0Var, int i2) {
        uq uqVar2;
        jw1 jw1Var2;
        km kmVar2;
        lm lmVar2;
        km kmVar3;
        jw1 jw1Var3;
        lm lmVar3;
        he0Var.X(1359693790);
        int i3 = i2 | 25744;
        byte b = 0;
        if (he0Var.O(i3 & 1, (74899 & i3) != 74898)) {
            he0Var.T();
            if ((i2 & 1) == 0 || he0Var.y()) {
                jw1 jw1VarA = ow1.a(vy0.g, he0Var);
                ap apVar = (ap) he0Var.j(cp.a);
                km kmVar4 = apVar.Y;
                if (kmVar4 == null) {
                    bp bpVar = vy0.f;
                    kmVar3 = new km(cp.c(apVar, bpVar), cp.a(apVar, cp.c(apVar, bpVar)), to1.u(vo.b(vy0.i, cp.c(apVar, vy0.h)), cp.c(apVar, bpVar)), vo.b(0.38f, cp.a(apVar, cp.c(apVar, bpVar))));
                    apVar.Y = kmVar3;
                } else {
                    kmVar3 = kmVar4;
                }
                jw1Var3 = jw1VarA;
                lmVar3 = new lm(vy0.k, vy0.j);
            } else {
                he0Var.R();
                jw1Var3 = jw1Var;
                kmVar3 = kmVar;
                lmVar3 = lmVar;
            }
            he0Var.q();
            long j2 = kmVar3.a;
            long j3 = kmVar3.b;
            lmVar3.getClass();
            he0Var.W(-1763481333);
            he0Var.W(167751211);
            Object objL = he0Var.L();
            if (objL == fs.a) {
                objL = u71.m(new h20(0.0f));
                he0Var.g0(objL);
            }
            he0Var.p(false);
            he0Var.p(false);
            uqVar2 = uqVar;
            h22.a(p01Var, jw1Var3, j2, j3, ((h20) ((d31) objL).getValue()).f, tm0.R(-97109725, new nm(uqVar2, b), he0Var), he0Var, 14155782, 16);
            jw1Var2 = jw1Var3;
            kmVar2 = kmVar3;
            lmVar2 = lmVar3;
        } else {
            uqVar2 = uqVar;
            he0Var.R();
            jw1Var2 = jw1Var;
            kmVar2 = kmVar;
            lmVar2 = lmVar;
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new mm(p01Var, jw1Var2, kmVar2, lmVar2, uqVar2, i2, (byte) 0);
        }
    }

    public static final long d(float f2, boolean z2, boolean z3) {
        return (((z2 ? 1L : 0L) | (z3 ? 2L : 0L)) & 4294967295L) | (((long) Float.floatToRawIntBits(f2)) << 32);
    }

    public static final void e(final p01 p01Var, mt0 mt0Var, ac1 ac1Var, we weVar, nh nhVar, jy jyVar, boolean z2, t6 t6Var, final kd0 kd0Var, he0 he0Var, final int i2) {
        final mt0 mt0Var2;
        final ac1 ac1Var2;
        final we weVar2;
        final nh nhVar2;
        final jy jyVar2;
        final boolean z3;
        final t6 t6Var2;
        mt0 mt0Var3;
        t6 t6Var3;
        int i3;
        we weVar3;
        ac1 ac1Var3;
        jy jyVar3;
        t6 t6Var4;
        boolean z4;
        he0Var.X(53695811);
        int i4 = i2 | 46869904 | (he0Var.h(kd0Var) ? 536870912 : 268435456);
        if (he0Var.O(i4 & 1, (306783379 & i4) != 306783378)) {
            he0Var.T();
            if ((i2 & 1) == 0 || he0Var.y()) {
                gt0 gt0Var = ot0.a;
                Object[] objArr = new Object[0];
                c81 c81Var = mt0.x;
                boolean zD = he0Var.d(0) | he0Var.d(0);
                Object objL = he0Var.L();
                Object obj = fs.a;
                if (zD || objL == obj) {
                    objL = new z2((byte) 23);
                    he0Var.g0(objL);
                }
                mt0Var3 = (mt0) na1.q(objArr, c81Var, (zc0) objL, he0Var, 0);
                cc1 cc1Var = new cc1(0.0f, 0.0f, 0.0f, 0.0f);
                te teVar = wi2.h;
                nh nhVar3 = o3.r;
                float f2 = jz1.a;
                yz yzVar = (yz) he0Var.j(xs.h);
                boolean zC = he0Var.c(yzVar.b());
                Object objL2 = he0Var.L();
                if (zC || objL2 == obj) {
                    objL2 = new vx(new gh1(yzVar));
                    he0Var.g0(objL2);
                }
                vx vxVar = (vx) objL2;
                boolean zF = he0Var.f(vxVar);
                Object objL3 = he0Var.L();
                if (zF || objL3 == obj) {
                    objL3 = new jy(vxVar);
                    he0Var.g0(objL3);
                }
                jy jyVar4 = (jy) objL3;
                ys ysVar = nb1.a;
                he0Var.W(282942128);
                u6 u6Var = (u6) he0Var.j(nb1.a);
                if (u6Var == null) {
                    he0Var.p(false);
                    t6Var3 = null;
                    cc1Var = cc1Var;
                } else {
                    boolean zF2 = he0Var.f(u6Var);
                    Object objL4 = he0Var.L();
                    if (zF2 || objL4 == obj) {
                        objL4 = new t6(u6Var.a, u6Var.b, u6Var.c, u6Var.d);
                        he0Var.g0(objL4);
                    }
                    t6Var3 = (t6) objL4;
                    he0Var.p(false);
                }
                i3 = i4 & (-238608497);
                weVar3 = teVar;
                nhVar2 = nhVar3;
                ac1Var3 = cc1Var;
                jyVar3 = jyVar4;
                t6Var4 = t6Var3;
                z4 = true;
            } else {
                he0Var.R();
                i3 = i4 & (-238608497);
                mt0Var3 = mt0Var;
                ac1Var3 = ac1Var;
                weVar3 = weVar;
                nhVar2 = nhVar;
                jyVar3 = jyVar;
                z4 = z2;
                t6Var4 = t6Var;
            }
            he0Var.q();
            qk.h(p01Var, mt0Var3, ac1Var3, jyVar3, z4, t6Var4, nhVar2, weVar3, kd0Var, he0Var, 806907270, (i3 >> 18) & 7168);
            z3 = z4;
            t6Var2 = t6Var4;
            weVar2 = weVar3;
            ac1Var2 = ac1Var3;
            jyVar2 = jyVar3;
            mt0Var2 = mt0Var3;
        } else {
            he0Var.R();
            mt0Var2 = mt0Var;
            ac1Var2 = ac1Var;
            weVar2 = weVar;
            nhVar2 = nhVar;
            jyVar2 = jyVar;
            z3 = z2;
            t6Var2 = t6Var;
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0(mt0Var2, ac1Var2, weVar2, nhVar2, jyVar2, z3, t6Var2, kd0Var, i2) { // from class: ur0
                public final /* synthetic */ mt0 g;
                public final /* synthetic */ ac1 h;
                public final /* synthetic */ we i;
                public final /* synthetic */ nh j;
                public final /* synthetic */ jy k;
                public final /* synthetic */ boolean l;
                public final /* synthetic */ t6 m;
                public final /* synthetic */ kd0 n;

                @Override // defpackage.od0
                public final Object g(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iV = ib1.v(7);
                    d91.e(this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, (he0) obj2, iV);
                    return nc2.a;
                }
            };
        }
    }

    public static final s7 h() {
        return new s7(new Paint(7));
    }

    public static void i(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = hn0.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = wf1.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static ArrayList j(Object... objArr) {
        return objArr.length == 0 ? new ArrayList() : new ArrayList(new xe(objArr, true));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void k(hv hvVar) {
        mz mzVar;
        if (hvVar instanceof mz) {
            mzVar = (mz) hvVar;
            int i2 = mzVar.j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mzVar.j = i2 - Integer.MIN_VALUE;
            } else {
                mzVar = new mz(hvVar);
            }
        } else {
            mzVar = new mz(hvVar);
        }
        Object obj = mzVar.i;
        int i3 = mzVar.j;
        if (i3 == 0) {
            oa1.s(obj);
            mzVar.j = 1;
            zl zlVar = new zl(1, p5.E(mzVar));
            zlVar.v();
            if (zlVar.u() == sw.f) {
                return;
            }
        } else {
            if (i3 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            oa1.s(obj);
        }
        dk.d();
    }

    public static int l(ArrayList arrayList, Comparable comparable) {
        int size = arrayList.size();
        arrayList.getClass();
        int size2 = arrayList.size();
        int i2 = 0;
        if (size < 0) {
            dk.i(hz1.j(size, "fromIndex (0) is greater than toIndex (", ")."));
            return 0;
        }
        if (size > size2) {
            h81.d(size, size2, ") is greater than size (", "toIndex (");
            return 0;
        }
        int i3 = size - 1;
        while (i2 <= i3) {
            int i4 = (i2 + i3) >>> 1;
            int iU = qk.u((Comparable) arrayList.get(i4), comparable);
            if (iU < 0) {
                i2 = i4 + 1;
            } else {
                if (iU <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static sv0 m(sv0 sv0Var) {
        sv0Var.f();
        sv0Var.h = true;
        return sv0Var.g > 0 ? sv0Var : sv0.i;
    }

    public static final Set n(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (serialDescriptor instanceof il) {
            return ((il) serialDescriptor).g();
        }
        HashSet hashSet = new HashSet(serialDescriptor.d());
        int iD = serialDescriptor.d();
        for (int i2 = 0; i2 < iD; i2++) {
            hashSet.add(serialDescriptor.e(i2));
        }
        return hashSet;
    }

    public static final SerialDescriptor[] o(List list) {
        SerialDescriptor[] serialDescriptorArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (serialDescriptorArr = (SerialDescriptor[]) list.toArray(new SerialDescriptor[0])) == null) ? p : serialDescriptorArr;
    }

    public static final void p(int i2, int i3) {
        if (i2 <= i3) {
            return;
        }
        h81.d(i2, i3, ") is greater than size (", "toIndex (");
    }

    public static sv0 q() {
        return new sv0(10);
    }

    public static final Object r(long j2, hv hvVar) {
        if (j2 > 0) {
            zl zlVar = new zl(1, p5.E(hvVar));
            zlVar.v();
            if (j2 < Long.MAX_VALUE) {
                y(zlVar.j).k(j2, zlVar);
            }
            Object objU = zlVar.u();
            if (objU == sw.f) {
                return objU;
            }
        }
        return nc2.a;
    }

    public static boolean s(mp0 mp0Var, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (mp0Var != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                return mp0Var.c(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window = activity.getWindow();
                if (window.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!B) {
                            try {
                                C = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            B = true;
                        }
                        Method method = C;
                        if (method != null) {
                            try {
                                Object objInvoke = method.invoke(actionBar, keyEvent);
                                if (objInvoke != null) {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                        if (zBooleanValue) {
                            return true;
                        }
                    }
                }
                if (window.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window.getDecorView();
                if (we2.c(decorView, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (callback instanceof Dialog) {
                Dialog dialog = (Dialog) callback;
                if (!D) {
                    try {
                        Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                        E = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused3) {
                    }
                    D = true;
                }
                Field field = E;
                if (field != null) {
                    try {
                        onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                    } catch (IllegalAccessException unused4) {
                        onKeyListener = null;
                    }
                } else {
                    onKeyListener = null;
                }
                if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                    return true;
                }
                Window window2 = dialog.getWindow();
                if (window2.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView2 = window2.getDecorView();
                if (we2.c(decorView2, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
            }
            if ((view != null && we2.c(view, keyEvent)) || mp0Var.c(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    public static final r80 t(r80 r80Var) {
        return ((r80Var instanceof xz1) || (r80Var instanceof a20)) ? r80Var : new a20(r80Var);
    }

    public static final int u(View view, int i2) {
        int i3 = 0;
        int i4 = Integer.MAX_VALUE;
        Object obj = null;
        while (view != null) {
            Object tag = view.getTag(i2);
            if (tag != null) {
                if (obj != null) {
                    if (!tag.equals(obj)) {
                        break;
                    }
                } else {
                    obj = tag;
                }
                i4 = i3;
            }
            i3++;
            Object objO = dw1.o(view);
            view = objO instanceof View ? (View) objO : null;
        }
        return i4;
    }

    public static final View v(View view) {
        if (!view.isAttachedToWindow()) {
            return view;
        }
        int iMin = Math.min(u(view, R.id.view_tree_lifecycle_owner), u(view, R.id.view_tree_saved_state_registry_owner));
        View view2 = view;
        int i2 = 0;
        View view3 = view2;
        while (view != null) {
            if (i2 == iMin) {
                if (!(view.getParent() instanceof ViewGroup)) {
                    return view2;
                }
            } else if (x(view) == null) {
                i2++;
                Object objO = dw1.o(view);
                View view4 = view2;
                view2 = view;
                view = objO instanceof View ? (View) objO : null;
                view3 = view4;
            }
            return view;
        }
        return view3;
    }

    public static gw w(gw gwVar, hw hwVar) {
        hwVar.getClass();
        if (sm.d(gwVar.getKey(), hwVar)) {
            return gwVar;
        }
        return null;
    }

    public static final ds x(View view) {
        Object tag = view.getTag(R.id.androidx_compose_ui_view_compose_view_context);
        WeakReference weakReference = tag instanceof WeakReference ? (WeakReference) tag : null;
        if (weakReference != null) {
            return (ds) weakReference.get();
        }
        return null;
    }

    public static final lz y(iw iwVar) {
        gw gwVarU = iwVar.u(o3.F);
        lz lzVar = gwVarU instanceof lz ? (lz) gwVarU : null;
        return lzVar == null ? hy.a : lzVar;
    }

    public static int z(List list) {
        list.getClass();
        return list.size() - 1;
    }

    public abstract View H(int i2);

    public abstract boolean I();
}
