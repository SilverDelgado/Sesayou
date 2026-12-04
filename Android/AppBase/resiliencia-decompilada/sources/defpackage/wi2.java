package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Binder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import android.view.View;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wi2 implements ut1 {
    public static final se f = new se((byte) 3);
    public static final se g = new se((byte) 2);
    public static final te h = new te();
    public static final v01 i = new v01((byte) 28);
    public static final uq j = new uq(636288403, false, new dr(0));
    public static final uq k = new uq(-1357803046, false, new dr(1));
    public static final Class[] l = {Serializable.class, Parcelable.class, String.class, SparseArray.class, Binder.class, Size.class, SizeF.class};
    public static final s8 m = new s8(3);
    public static final au0 n = new au0((byte) 21);
    public static final dr o = new dr(2);
    public static final bp p = bp.i;
    public static final float q = 0.38f;
    public static final a80 r = new a80();

    public static void A(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float f2 = (i2 - i4) / 2.0f;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i3 < length) {
                int i7 = iArr[i3];
                iArr2[i6] = Math.round(f2);
                f2 += i7;
                i3++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = Math.round(f2);
            f2 += i8;
        }
    }

    public static final q9 B(zc0 zc0Var, he0 he0Var, int i2) {
        View view = (View) he0Var.j(r5.f);
        boolean zF = he0Var.f(view);
        Object objL = he0Var.L();
        Object obj = fs.a;
        if (zF || objL == obj) {
            objL = new q9(view, null, zc0Var);
            he0Var.g0(objL);
        }
        q9 q9Var = (q9) objL;
        boolean zH = he0Var.h(q9Var);
        Object objL2 = he0Var.L();
        if (zH || objL2 == obj) {
            objL2 = new i9(q9Var, (byte) 3);
            he0Var.g0(objL2);
        }
        qk.c(q9Var, (kd0) objL2, he0Var);
        return q9Var;
    }

    public static p01 D(p01 p01Var, mt0 mt0Var, ua1 ua1Var, t6 t6Var, boolean z, jy jyVar, f21 f21Var) {
        ua1 ua1Var2 = ua1.f;
        m01 m01Var = m01.a;
        return p01Var.c(ua1Var == ua1Var2 ? tm0.l(m01Var, ug0.c) : tm0.l(m01Var, ug0.b)).c(new zr1(t6Var, jyVar, f21Var, ua1Var, mt0Var, z, false));
    }

    /* JADX WARN: Failed to calculate best type for var: r0v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v10 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v7 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v9 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r5v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r5v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v7 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v8 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r8v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v9 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r9v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r8v5 ??, new type: float
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final long E(float r50, long r51) {
        /*
            Method dump skipped, instruction units count: 1421
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wi2.E(float, long):long");
    }

    public static String F(int i2) {
        if (i2 == 0) {
            return "Unspecified";
        }
        if (i2 == 1) {
            return "Text";
        }
        if (i2 == 2) {
            return "Ascii";
        }
        if (i2 == 3) {
            return "Number";
        }
        if (i2 == 4) {
            return "Phone";
        }
        if (i2 == 5) {
            return "Uri";
        }
        if (i2 == 6) {
            return "Email";
        }
        if (i2 == 7) {
            return "Password";
        }
        if (i2 == 8) {
            return "NumberPassword";
        }
        return i2 == 9 ? "Decimal" : "Invalid";
    }

    public static final Object G(iw iwVar, od0 od0Var, gv gvVar) {
        Unsafe unsafe;
        long j2;
        iw iwVarF = gvVar.f();
        iw iwVarQ = !((Boolean) iwVar.y(new re((byte) 8), Boolean.FALSE)).booleanValue() ? iwVarF.q(iwVar) : to1.y(iwVarF, iwVar, false);
        qk.z(iwVarQ);
        if (iwVarQ == iwVarF) {
            lr1 lr1Var = new lr1(gvVar, iwVarQ);
            return t61.n(lr1Var, lr1Var, od0Var);
        }
        o3 o3Var = o3.F;
        if (sm.d(iwVarQ.u(o3Var), iwVarF.u(o3Var))) {
            kc2 kc2Var = new kc2(gvVar, iwVarQ);
            iw iwVar2 = kc2Var.h;
            Object objP = sm.P(iwVar2, null);
            try {
                return t61.n(kc2Var, kc2Var, od0Var);
            } finally {
                sm.G(iwVar2, objP);
            }
        }
        h10 h10Var = new h10(gvVar, iwVarQ);
        try {
            wa2.B(p5.E(p5.t(h10Var, h10Var, od0Var)), nc2.a);
            do {
                unsafe = lf.a;
                j2 = h10.j;
                int intVolatile = unsafe.getIntVolatile(h10Var, j2);
                if (intVolatile != 0) {
                    if (intVolatile != 2) {
                        dk.t("Already suspended");
                        return null;
                    }
                    Object objQ = np0.Q(h10Var.L());
                    if (objQ instanceof zp) {
                        throw ((zp) objQ).a;
                    }
                    return objQ;
                }
            } while (!unsafe.compareAndSwapInt(h10Var, j2, 0, 1));
            return sw.f;
        } catch (Throwable th) {
            h10Var.h(new rn1(th));
            throw th;
        }
    }

    public static final Object H(iw iwVar, Object obj, Object obj2, od0 od0Var, gv gvVar) {
        Object objP = sm.P(iwVar, obj2);
        try {
            mz1 mz1Var = new mz1(gvVar, iwVar);
            wa2.f(2, od0Var);
            Object objG = od0Var.g(obj, mz1Var);
            sm.G(iwVar, objP);
            if (objG == sw.f) {
                gvVar.getClass();
            }
            return objG;
        } catch (Throwable th) {
            sm.G(iwVar, objP);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(sc scVar, od0 od0Var, he0 he0Var, int i2) {
        kd2 kd2Var;
        boolean z;
        el1 el1VarR;
        he0Var.X(-149765515);
        gm0 gm0Var = he0Var.x;
        xe1 xe1VarL = he0Var.l();
        he0Var.U(201, ks.b);
        Object objL = he0Var.L();
        if (sm.d(objL, fs.a)) {
            kd2Var = null;
        } else {
            objL.getClass();
            kd2Var = (kd2) objL;
        }
        ak1 ak1Var = (ak1) scVar.d;
        kd2 kd2VarC = ak1Var.c(scVar, kd2Var);
        boolean zEquals = kd2VarC.equals(kd2Var);
        if (!zEquals) {
            he0Var.g0(kd2VarC);
        }
        byte b = 1;
        if (!he0Var.S) {
            ox1 ox1Var = he0Var.G;
            Object objB = ox1Var.b(ox1Var.b, ox1Var.g);
            objB.getClass();
            xe1 xe1Var = (xe1) objB;
            if (!(he0Var.A() && zEquals) && (scVar.c || !xe1VarL.containsKey(ak1Var))) {
                xe1VarL = xe1VarL.b(ak1Var, kd2VarC);
            } else if ((zEquals && !he0Var.w) || !he0Var.w) {
                xe1VarL = xe1Var;
            }
            if (he0Var.y || xe1Var != xe1VarL) {
                z = true;
            }
            if (z && !he0Var.S) {
                he0Var.J(xe1VarL);
            }
            gm0Var.c(he0Var.w ? 1 : 0);
            he0Var.w = z;
            he0Var.K = xe1VarL;
            he0Var.S(202, 0, ks.c, xe1VarL);
            od0Var.g(he0Var, Integer.valueOf((i2 >> 3) & 14));
            he0Var.p(false);
            he0Var.p(false);
            he0Var.w = gm0Var.b() != 0;
            he0Var.K = null;
            el1VarR = he0Var.r();
            if (el1VarR != null) {
                el1VarR.d = new sq(b, i2, scVar, od0Var);
            }
        }
        if (scVar.c || !xe1VarL.containsKey(ak1Var)) {
            xe1VarL = xe1VarL.b(ak1Var, kd2VarC);
        }
        he0Var.J = true;
        z = false;
        if (z) {
            he0Var.J(xe1VarL);
        }
        gm0Var.c(he0Var.w ? 1 : 0);
        he0Var.w = z;
        he0Var.K = xe1VarL;
        he0Var.S(202, 0, ks.c, xe1VarL);
        od0Var.g(he0Var, Integer.valueOf((i2 >> 3) & 14));
        he0Var.p(false);
        he0Var.p(false);
        he0Var.w = gm0Var.b() != 0;
        he0Var.K = null;
        el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new sq(b, i2, scVar, od0Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:29:0x00af  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void d(sc[] scVarArr, uq uqVar, he0 he0Var, int i2) {
        xe1 xe1VarF0;
        boolean z;
        el1 el1VarR;
        he0Var.X(415205898);
        gm0 gm0Var = he0Var.x;
        xe1 xe1VarL = he0Var.l();
        he0Var.U(201, ks.b);
        if (he0Var.S) {
            xe1VarF0 = he0Var.f0(xe1VarL, p5.a0(scVarArr, xe1VarL, xe1.i));
            he0Var.J = true;
        } else {
            ox1 ox1Var = he0Var.G;
            Object objH = ox1Var.h(ox1Var.g, 0);
            objH.getClass();
            xe1 xe1Var = (xe1) objH;
            ox1 ox1Var2 = he0Var.G;
            Object objH2 = ox1Var2.h(ox1Var2.g, 1);
            objH2.getClass();
            xe1 xe1Var2 = (xe1) objH2;
            xe1 xe1VarA0 = p5.a0(scVarArr, xe1VarL, xe1Var2);
            if (!he0Var.A() || he0Var.y || !xe1Var2.equals(xe1VarA0)) {
                xe1VarF0 = he0Var.f0(xe1VarL, xe1VarA0);
                if (he0Var.y || !sm.d(xe1VarF0, xe1Var)) {
                    z = true;
                }
                if (z && !he0Var.S) {
                    he0Var.J(xe1VarF0);
                }
                gm0Var.c(he0Var.w ? 1 : 0);
                he0Var.w = z;
                he0Var.K = xe1VarF0;
                he0Var.S(202, 0, ks.c, xe1VarF0);
                uqVar.g(he0Var, Integer.valueOf((i2 >> 3) & 14));
                he0Var.p(false);
                he0Var.p(false);
                he0Var.w = gm0Var.b() != 0;
                he0Var.K = null;
                el1VarR = he0Var.r();
                if (el1VarR != null) {
                    el1VarR.d = new sq(scVarArr, uqVar, i2);
                }
            }
            he0Var.l = he0Var.G.s() + he0Var.l;
            xe1VarF0 = xe1Var;
        }
        z = false;
        if (z) {
            he0Var.J(xe1VarF0);
        }
        gm0Var.c(he0Var.w ? 1 : 0);
        he0Var.w = z;
        he0Var.K = xe1VarF0;
        he0Var.S(202, 0, ks.c, xe1VarF0);
        uqVar.g(he0Var, Integer.valueOf((i2 >> 3) & 14));
        he0Var.p(false);
        he0Var.p(false);
        he0Var.w = gm0Var.b() != 0;
        he0Var.K = null;
        el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new sq(scVarArr, uqVar, i2);
        }
    }

    public static b00 e() {
        return new b00(1.0f, 1.0f);
    }

    public static final void h(p01 p01Var, uq uqVar, he0 he0Var, int i2) {
        int i3;
        he0Var.X(2064964257);
        if ((i2 & 6) == 0) {
            i3 = (he0Var.f(p01Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= he0Var.h(uqVar) ? 32 : 16;
        }
        byte b = 0;
        if (he0Var.O(i3 & 1, (i3 & 19) != 18)) {
            i(p01Var, uqVar, he0Var, ((i3 << 3) & 896) | (i3 & 14) | 48);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new r9(p01Var, uqVar, i2, b);
        }
    }

    public static final void i(p01 p01Var, uq uqVar, he0 he0Var, int i2) {
        int i3;
        he0Var.X(771959668);
        if ((i2 & 6) == 0) {
            i3 = (he0Var.f(p01Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= he0Var.h(null) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= he0Var.h(uqVar) ? 256 : 128;
        }
        byte b = 0;
        byte b2 = 1;
        if (he0Var.O(i3 & 1, (i3 & 147) != 146)) {
            Object objL = he0Var.L();
            wg wgVar = fs.a;
            if (objL == wgVar) {
                jd1 jd1Var = new jd1(null, v01.i);
                he0Var.g0(jd1Var);
                objL = jd1Var;
            }
            d31 d31Var = (d31) objL;
            Object objL2 = he0Var.L();
            if (objL2 == wgVar) {
                objL2 = new s9(d31Var, b);
                he0Var.g0(objL2);
            }
            a(l42.b.a(B((zc0) objL2, he0Var, 0)), tm0.R(-291176396, new t9(p01Var, d31Var, uqVar, b), he0Var), he0Var, 56);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new r9(p01Var, uqVar, i2, b2);
        }
    }

    public static final int j(int i2, f31 f31Var) {
        int i3 = f31Var.h - 1;
        int i4 = 0;
        while (i4 < i3) {
            int i5 = ((i3 - i4) / 2) + i4;
            Object[] objArr = f31Var.f;
            int i6 = ((mm0) objArr[i5]).a;
            if (i6 != i2) {
                if (i6 < i2) {
                    i4 = i5 + 1;
                    if (i2 < ((mm0) objArr[i4]).a) {
                    }
                } else {
                    i3 = i5 - 1;
                }
            }
            return i5;
        }
        return i4;
    }

    public static final boolean k(Object obj) {
        if (obj instanceof hy1) {
            hy1 hy1Var = (hy1) obj;
            if (hy1Var.d() == v01.i || hy1Var.d() == v01.w || hy1Var.d() == v01.o) {
                Object value = hy1Var.getValue();
                if (value == null) {
                    return true;
                }
                return k(value);
            }
        } else if (!(obj instanceof wd0) || !(obj instanceof Serializable)) {
            for (int i2 = 0; i2 < 7; i2++) {
                if (l[i2].isInstance(obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(mp1 mp1Var, Throwable th) {
        boolean zIsTerminated;
        if (mp1Var != 0) {
            if (th != null) {
                try {
                    hz1.v(mp1Var);
                    return;
                } catch (Throwable th2) {
                    d91.i(th, th2);
                    return;
                }
            }
            if (mp1Var instanceof AutoCloseable) {
                mp1Var.close();
                return;
            }
            if (!(mp1Var instanceof ExecutorService)) {
                if (mp1Var instanceof TypedArray) {
                    ((TypedArray) mp1Var).recycle();
                    return;
                } else if (mp1Var instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) mp1Var).release();
                    return;
                } else {
                    if (!(mp1Var instanceof MediaDrm)) {
                        throw new IllegalArgumentException();
                    }
                    ((MediaDrm) mp1Var).release();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) mp1Var;
            if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z = false;
            while (!zIsTerminated) {
                try {
                    zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z) {
                        executorService.shutdownNow();
                        z = true;
                    }
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static final m82 m(Context context) {
        q(context, R.color.system_neutral1_0);
        q(context, R.color.system_neutral1_10);
        E(98.0f, q(context, R.color.system_neutral1_600));
        E(96.0f, q(context, R.color.system_neutral1_600));
        q(context, R.color.system_neutral1_50);
        E(94.0f, q(context, R.color.system_neutral1_600));
        E(92.0f, q(context, R.color.system_neutral1_600));
        q(context, R.color.system_neutral1_100);
        E(87.0f, q(context, R.color.system_neutral1_600));
        q(context, R.color.system_neutral1_200);
        q(context, R.color.system_neutral1_300);
        q(context, R.color.system_neutral1_400);
        q(context, R.color.system_neutral1_500);
        q(context, R.color.system_neutral1_600);
        q(context, R.color.system_neutral1_700);
        E(24.0f, q(context, R.color.system_neutral1_600));
        E(22.0f, q(context, R.color.system_neutral1_600));
        q(context, R.color.system_neutral1_800);
        E(17.0f, q(context, R.color.system_neutral1_600));
        E(12.0f, q(context, R.color.system_neutral1_600));
        q(context, R.color.system_neutral1_900);
        E(6.0f, q(context, R.color.system_neutral1_600));
        E(4.0f, q(context, R.color.system_neutral1_600));
        q(context, R.color.system_neutral1_1000);
        long jQ = q(context, R.color.system_neutral2_0);
        q(context, R.color.system_neutral2_10);
        long jE = E(98.0f, q(context, R.color.system_neutral2_600));
        long jE2 = E(96.0f, q(context, R.color.system_neutral2_600));
        long jQ2 = q(context, R.color.system_neutral2_50);
        long jE3 = E(94.0f, q(context, R.color.system_neutral2_600));
        long jE4 = E(92.0f, q(context, R.color.system_neutral2_600));
        long jQ3 = q(context, R.color.system_neutral2_100);
        long jE5 = E(87.0f, q(context, R.color.system_neutral2_600));
        long jQ4 = q(context, R.color.system_neutral2_200);
        q(context, R.color.system_neutral2_300);
        long jQ5 = q(context, R.color.system_neutral2_400);
        long jQ6 = q(context, R.color.system_neutral2_500);
        q(context, R.color.system_neutral2_600);
        long jQ7 = q(context, R.color.system_neutral2_700);
        long jE6 = E(24.0f, q(context, R.color.system_neutral2_600));
        long jE7 = E(22.0f, q(context, R.color.system_neutral2_600));
        long jQ8 = q(context, R.color.system_neutral2_800);
        long jE8 = E(17.0f, q(context, R.color.system_neutral2_600));
        long jE9 = E(12.0f, q(context, R.color.system_neutral2_600));
        long jQ9 = q(context, R.color.system_neutral2_900);
        long jE10 = E(6.0f, q(context, R.color.system_neutral2_600));
        long jE11 = E(4.0f, q(context, R.color.system_neutral2_600));
        long jQ10 = q(context, R.color.system_neutral2_1000);
        long jQ11 = q(context, R.color.system_accent1_0);
        q(context, R.color.system_accent1_10);
        q(context, R.color.system_accent1_50);
        long jQ12 = q(context, R.color.system_accent1_100);
        long jQ13 = q(context, R.color.system_accent1_200);
        q(context, R.color.system_accent1_300);
        q(context, R.color.system_accent1_400);
        q(context, R.color.system_accent1_500);
        long jQ14 = q(context, R.color.system_accent1_600);
        long jQ15 = q(context, R.color.system_accent1_700);
        long jQ16 = q(context, R.color.system_accent1_800);
        long jQ17 = q(context, R.color.system_accent1_900);
        q(context, R.color.system_accent1_1000);
        long jQ18 = q(context, R.color.system_accent2_0);
        q(context, R.color.system_accent2_10);
        q(context, R.color.system_accent2_50);
        long jQ19 = q(context, R.color.system_accent2_100);
        long jQ20 = q(context, R.color.system_accent2_200);
        q(context, R.color.system_accent2_300);
        q(context, R.color.system_accent2_400);
        q(context, R.color.system_accent2_500);
        long jQ21 = q(context, R.color.system_accent2_600);
        long jQ22 = q(context, R.color.system_accent2_700);
        long jQ23 = q(context, R.color.system_accent2_800);
        long jQ24 = q(context, R.color.system_accent2_900);
        q(context, R.color.system_accent2_1000);
        long jQ25 = q(context, R.color.system_accent3_0);
        q(context, R.color.system_accent3_10);
        q(context, R.color.system_accent3_50);
        long jQ26 = q(context, R.color.system_accent3_100);
        long jQ27 = q(context, R.color.system_accent3_200);
        q(context, R.color.system_accent3_300);
        q(context, R.color.system_accent3_400);
        q(context, R.color.system_accent3_500);
        long jQ28 = q(context, R.color.system_accent3_600);
        long jQ29 = q(context, R.color.system_accent3_700);
        long jQ30 = q(context, R.color.system_accent3_800);
        long jQ31 = q(context, R.color.system_accent3_900);
        q(context, R.color.system_accent3_1000);
        return new m82(jQ, jE, jE2, jQ2, jE3, jE4, jQ3, jE5, jQ4, jQ5, jQ6, jQ7, jE6, jE7, jQ8, jE8, jE9, jQ9, jE10, jE11, jQ10, jQ11, jQ12, jQ13, jQ14, jQ15, jQ16, jQ17, jQ18, jQ19, jQ20, jQ21, jQ22, jQ23, jQ24, jQ25, jQ26, jQ27, jQ28, jQ29, jQ30, jQ31);
    }

    public static final int n(int i2, bt0 bt0Var, Object obj) {
        int iB;
        return (obj == null || bt0Var.c() == 0 || (i2 < bt0Var.c() && obj.equals(bt0Var.d(i2))) || (iB = bt0Var.d.b(obj)) == -1) ? i2 : iB;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [od0] */
    /* JADX WARN: Type inference failed for: r5v0, types: [r80] */
    /* JADX WARN: Type inference failed for: r6v0, types: [od0] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.StringBuilder] */
    public static final Object o(r80 r80Var, od0 od0Var, hv hvVar) {
        y80 y80Var;
        ?? r1;
        yl1 yl1Var;
        c e;
        z10 z10Var;
        ?? r2;
        l50 l50Var = wa2.g;
        if (hvVar instanceof y80) {
            y80Var = (y80) hvVar;
            int i2 = y80Var.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y80Var.m = i2 - Integer.MIN_VALUE;
            } else {
                y80Var = new y80(hvVar);
            }
        } else {
            y80Var = new y80(hvVar);
        }
        Object obj = y80Var.l;
        int i3 = y80Var.m;
        if (i3 == 0) {
            oa1.s(obj);
            yl1 yl1Var2 = new yl1();
            yl1Var2.f = l50Var;
            z10 z10Var2 = new z10(od0Var, yl1Var2);
            try {
                y80Var.i = (m22) od0Var;
                y80Var.j = yl1Var2;
                y80Var.k = z10Var2;
                y80Var.m = 1;
                Object objC = r80Var.c(z10Var2, y80Var);
                sw swVar = sw.f;
                if (objC == swVar) {
                    return swVar;
                }
                r2 = od0Var;
                yl1Var = yl1Var2;
            } catch (c e2) {
                r1 = od0Var;
                yl1Var = yl1Var2;
                e = e2;
                z10Var = z10Var2;
                r2 = r1;
                if (e.f != z10Var) {
                    throw e;
                }
            }
        } else {
            if (i3 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z10Var = y80Var.k;
            yl1Var = y80Var.j;
            r1 = (od0) y80Var.i;
            try {
                oa1.s(obj);
                r2 = r1;
            } catch (c e3) {
                e = e3;
                r2 = r1;
                if (e.f != z10Var) {
                    throw e;
                }
            }
        }
        Object obj2 = yl1Var.f;
        if (obj2 != l50Var) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + r2);
    }

    public static final p01 p(p01 p01Var, boolean z, f21 f21Var) {
        return p01Var.c(z ? new v90(f21Var) : m01.a);
    }

    public static long q(Context context, int i2) {
        return to1.b(context.getResources().getColor(i2, context.getTheme()));
    }

    public static boolean r() {
        try {
            if (b5.R0 == null) {
                b5.R0 = Class.forName("android.os.SystemProperties");
            }
            Method declaredMethod = b5.S0;
            if (declaredMethod == null) {
                Class cls = b5.R0;
                declaredMethod = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                b5.S0 = declaredMethod;
            }
            Object objInvoke = declaredMethod != null ? declaredMethod.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return sm.d(objInvoke instanceof Boolean ? (Boolean) objInvoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    public static String s(Class cls) {
        LinkedHashMap linkedHashMap = w51.b;
        String strValue = (String) linkedHashMap.get(cls);
        if (strValue == null) {
            u51 u51Var = (u51) cls.getAnnotation(u51.class);
            strValue = u51Var != null ? u51Var.value() : null;
            if (strValue == null || strValue.length() <= 0) {
                dk.e("No @Navigator.Name annotation found for ".concat(cls.getSimpleName()));
                return null;
            }
            linkedHashMap.put(cls, strValue);
        }
        strValue.getClass();
        return strValue;
    }

    public static final void t(iw iwVar, Throwable th) {
        try {
            lw lwVar = (lw) iwVar.u(o3.G);
            if (lwVar != null) {
                lwVar.v(iwVar, th);
            } else {
                wa2.t(iwVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                d91.i(runtimeException, th);
                th = runtimeException;
            }
            wa2.t(iwVar, th);
        }
    }

    public static final pz1 u(rw rwVar, iw iwVar, uw uwVar, od0 od0Var) {
        iw iwVarY = to1.y(rwVar.k(), iwVar, true);
        uy uyVar = l10.a;
        if (iwVarY != uyVar && iwVarY.u(o3.F) == null) {
            iwVarY = iwVarY.q(uyVar);
        }
        uwVar.getClass();
        pz1 qt0Var = uwVar == uw.g ? new qt0(iwVarY, od0Var) : new pz1(iwVarY, true);
        qt0Var.h0(uwVar, qt0Var, od0Var);
        return qt0Var;
    }

    public static pz1 v(rw rwVar, iw iwVar, od0 od0Var, int i2) {
        if ((i2 & 1) != 0) {
            iwVar = r50.f;
        }
        return u(rwVar, iwVar, (i2 & 2) != 0 ? uw.f : uw.i, od0Var);
    }

    public static final ArrayList w(Map map, kd0 kd0Var) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = map.entrySet().iterator();
        if (it.hasNext()) {
            ((Map.Entry) it.next()).getValue().getClass();
            h81.m();
            return null;
        }
        Set setKeySet = linkedHashMap.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            if (((Boolean) kd0Var.k((String) obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final p01 y(p01 p01Var, kd0 kd0Var) {
        return p01Var.c(new v81(kd0Var));
    }

    public static final boolean z(String str) {
        str.getClass();
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public abstract int C(int i2);

    @Override // defpackage.ut1
    public int b(int i2) {
        return C(i2);
    }

    @Override // defpackage.ut1
    public int c(int i2) {
        return x(i2);
    }

    @Override // defpackage.ut1
    public int f(int i2) {
        int iX = x(i2);
        if (iX == -1 || x(iX) == -1) {
            return -1;
        }
        return iX;
    }

    @Override // defpackage.ut1
    public int g(int i2) {
        int iC = C(i2);
        if (iC == -1 || C(iC) == -1) {
            return -1;
        }
        return iC;
    }

    public abstract int x(int i2);
}
