package defpackage;

import android.os.Build;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.EdgeEffect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ms1 extends oz implements qp0, ru1, ih1, uj0, ts {
    public m30 A;
    public boolean B;
    public boolean C;
    public q20 D;
    public t20 E;
    public s20 F;
    public r20 G;
    public vy0 H;
    public gh1 I;
    public long J;
    public hg0 K;
    public sj0 L;
    public long M;
    public t6 N;
    public jy O;
    public final a4 P;
    public final bs1 Q;
    public final jy R;
    public final us1 S;
    public final gs T;
    public final t90 U;
    public final pu V;
    public u7 W;
    public ks1 X;
    public j00 Y;
    public ua1 v;
    public kd0 w;
    public boolean x;
    public f21 y;
    public ik z;

    public ms1(t6 t6Var, jy jyVar, f21 f21Var, ua1 ua1Var, ns1 ns1Var, boolean z, boolean z2) {
        xq1 xq1Var = gs1.a;
        this.v = ua1Var;
        this.w = xq1Var;
        this.x = z;
        this.y = f21Var;
        this.J = 9205357640488583168L;
        this.M = 0L;
        this.N = t6Var;
        this.O = jyVar;
        a4 a4Var = new a4((byte) 6);
        this.P = a4Var;
        bs1 bs1Var = new bs1();
        bs1Var.t = z;
        E0(bs1Var);
        this.Q = bs1Var;
        jy jyVar2 = new jy(new vx(new gh1(gs1.d)));
        this.R = jyVar2;
        t6 t6Var2 = this.N;
        jy jyVar3 = this.O;
        us1 us1Var = new us1(ns1Var, t6Var2, jyVar3 == null ? jyVar2 : jyVar3, ua1Var, z2, a4Var, this, new is1(this, (byte) 0));
        this.S = us1Var;
        gs gsVar = new gs();
        gsVar.b = us1Var;
        gsVar.a = z;
        this.T = gsVar;
        t90 t90Var = new t90(2, null, 10);
        E0(t90Var);
        this.U = t90Var;
        pu puVar = new pu(ua1Var, us1Var, z2, new is1(this, (byte) 1));
        E0(puVar);
        this.V = puVar;
        E0(new e61(gsVar, a4Var));
        sj sjVar = new sj();
        sjVar.t = puVar;
        E0(sjVar);
    }

    public static void K0(ms1 ms1Var, eh1 eh1Var, long j, long j2, int i) {
        if ((i & 4) != 0) {
            j2 = 0;
        }
        s20 s20Var = ms1Var.F;
        if (s20Var == null) {
            s20Var = new s20();
            s20Var.z = null;
            s20Var.A = Long.MAX_VALUE;
            s20Var.B = false;
            ms1Var.F = s20Var;
        }
        s20Var.z = eh1Var;
        s20Var.A = j;
        hg0 hg0Var = ms1Var.K;
        ua1 ua1Var = ms1Var.v;
        if (hg0Var == null) {
            ms1Var.K = new hg0(ua1Var);
        } else {
            hg0Var.b = ua1Var;
            hg0Var.a = j2;
        }
        s20Var.B = false;
        ms1Var.H = s20Var;
    }

    @Override // defpackage.uj0
    public final void A() {
        sj0 sj0Var = this.L;
        if (sj0Var != null) {
            sj0Var.a();
            ms1 ms1Var = sj0Var.a;
            if (ms1Var.B) {
                ms1Var.L0(u20.a);
            }
            sj0Var.g = null;
            tj0 tj0Var = sj0Var.k;
            tj0Var.a = 0;
            tj0Var.b.clear();
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r14v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v10 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r14v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v11 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r14v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v8 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r14v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v9 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r1v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v27 ??, new type: hg0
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
    /* JADX WARN: Failed to calculate best type for var: r1v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v27 ??, new type: hg0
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
    /* JADX WARN: Failed to calculate best type for var: r23v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v3 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r9v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v11 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r9v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v12 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r9v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v13 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r9v14 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v14 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r9v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v15 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r9v16 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v16 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r9v17 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v17 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r9v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v7 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r9v7 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v7 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r9v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v8 ??, new type: long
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
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r9v7 ??, new type: long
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
    @Override // defpackage.uj0
    public final void D(defpackage.e7 r27, defpackage.yg1 r28) {
        /*
            Method dump skipped, instruction units count: 994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ms1.D(e7, yg1):void");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:102:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:103:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:105:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:229:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0151 A[EDGE_INSN: B:230:0x0151->B:82:0x0151 BREAK  A[LOOP:3: B:76:0x013f->B:80:0x014d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x012e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0134  */
    /* JADX WARN: Code duplicated, block: B:75:0x013a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0141  */
    /* JADX WARN: Code duplicated, block: B:80:0x014d A[LOOP:3: B:76:0x013f->B:80:0x014d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:84:0x0155  */
    /* JADX WARN: Code duplicated, block: B:85:0x0158  */
    /* JADX WARN: Code duplicated, block: B:86:0x015b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0160  */
    /* JADX WARN: Code duplicated, block: B:89:0x0172  */
    /* JADX WARN: Code duplicated, block: B:91:0x0190  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:96:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c7  */
    @Override // defpackage.ih1
    public final void H(xg1 xg1Var, yg1 yg1Var, long j) {
        yg1 yg1Var2;
        yg1 yg1Var3;
        Object obj;
        Object obj2;
        Object obj3;
        boolean z;
        Object obj4;
        s20 s20Var;
        eh1 eh1Var;
        long j2;
        hg0 hg0Var;
        float f;
        hg0 hg0Var2;
        long jA;
        t20 t20Var;
        int size;
        int i;
        Object obj5;
        eh1 eh1Var2;
        Object obj6;
        q20 q20Var;
        ms1 ms1Var = this;
        List list = xg1Var.a;
        List list2 = xg1Var.a;
        int size2 = list.size();
        int i2 = 0;
        while (true) {
            yg1Var2 = yg1.g;
            yg1Var3 = yg1.f;
            if (i2 >= size2) {
                break;
            }
            if (((Boolean) ms1Var.w.k(new lh1(((eh1) list.get(i2)).i))).booleanValue()) {
                ms1Var.C = true;
                if (!ms1Var.x) {
                    break;
                }
                vy0 vy0Var = ms1Var.H;
                if (vy0Var == null) {
                    q20 q20Var2 = ms1Var.D;
                    if (q20Var2 == null) {
                        obj = vy0Var;
                        q20Var = q20Var2;
                        q20 q20Var3 = new q20();
                        q20Var3.z = p20.h;
                        q20Var3.A = false;
                        ms1Var.D = q20Var3;
                        q20Var = q20Var3;
                    }
                    obj = vy0Var;
                    q20Var = q20Var2;
                    ms1Var.H = q20Var;
                    obj = q20Var;
                }
                obj = vy0Var;
                if (!(obj instanceof q20)) {
                    boolean z2 = obj instanceof s20;
                    yg1 yg1Var4 = yg1.h;
                    if (!z2) {
                        if (obj instanceof r20) {
                            r20 r20Var = (r20) obj;
                            if (yg1Var == yg1Var4) {
                                List list3 = xg1Var.a;
                                int size3 = list3.size();
                                int i3 = 0;
                                while (true) {
                                    if (i3 >= size3) {
                                        z = true;
                                        break;
                                    } else {
                                        if (((eh1) list3.get(i3)).b()) {
                                            z = false;
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                int size4 = list3.size();
                                int i4 = 0;
                                while (true) {
                                    if (i4 < size4) {
                                        if (((eh1) list3.get(i4)).d) {
                                            if (!list3.isEmpty()) {
                                                if (!z) {
                                                    break;
                                                }
                                                long j3 = ((eh1) oo.g0(list3)).c;
                                                eh1 eh1Var3 = r20Var.z;
                                                eh1Var3.getClass();
                                                long jD = x71.d(j3, eh1Var3.c);
                                                eh1 eh1Var4 = r20Var.z;
                                                if (eh1Var4 != null) {
                                                    K0(ms1Var, eh1Var4, r20Var.A, jD, 8);
                                                    break;
                                                } else {
                                                    dk.i("AwaitGesturePickup.initialDown was not initialized.");
                                                    break;
                                                }
                                            }
                                            break;
                                        }
                                        i4++;
                                    }
                                    ms1Var.I0();
                                    break;
                                }
                            }
                        } else {
                            if (!(obj instanceof t20)) {
                                dk.n();
                                break;
                            }
                            t20 t20Var2 = (t20) obj;
                            if (yg1Var != yg1Var2) {
                                break;
                            }
                            long j4 = t20Var2.z;
                            List list4 = xg1Var.a;
                            int size5 = list4.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size5) {
                                    obj2 = null;
                                    break;
                                }
                                obj2 = list4.get(i5);
                                if (ab1.h(((eh1) obj2).a, j4)) {
                                    break;
                                } else {
                                    i5++;
                                }
                            }
                            eh1 eh1Var5 = (eh1) obj2;
                            if (eh1Var5 == null) {
                                break;
                            }
                            boolean zJ = za1.j(eh1Var5);
                            u20 u20Var = u20.a;
                            if (!zJ) {
                                if (!eh1Var5.b()) {
                                    if (x71.c(za1.H(eh1Var5, true)) != 0.0f) {
                                        ms1Var.T0(eh1Var5, za1.H(eh1Var5, false));
                                        eh1Var5.a();
                                        break;
                                    }
                                    break;
                                }
                                ms1Var.R0().c(u20Var);
                            } else {
                                List list5 = xg1Var.a;
                                int size6 = list5.size();
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= size6) {
                                        obj3 = null;
                                        break;
                                    }
                                    obj3 = list5.get(i6);
                                    if (((eh1) obj3).d) {
                                        break;
                                    } else {
                                        i6++;
                                    }
                                }
                                eh1 eh1Var6 = (eh1) obj3;
                                if (eh1Var6 == null) {
                                    if (eh1Var5.b() || !za1.j(eh1Var5)) {
                                        ms1Var.R0().c(u20Var);
                                    } else {
                                        ab1.b(ms1Var.S0(), eh1Var5, 0L);
                                        float fA = ((ye2) wa2.i(ms1Var, xs.t)).a();
                                        long jG = ms1Var.S0().g(za1.d(fA, fA));
                                        hz hzVar = (hz) ms1Var.S0().g;
                                        ee2 ee2Var = hzVar.a;
                                        px[] pxVarArr = ee2Var.d;
                                        kf.g0(pxVarArr, 0, pxVarArr.length);
                                        ee2Var.e = 0;
                                        ee2 ee2Var2 = hzVar.b;
                                        px[] pxVarArr2 = ee2Var2.d;
                                        kf.g0(pxVarArr2, 0, pxVarArr2.length);
                                        ee2Var2.e = 0;
                                        hzVar.c = 0L;
                                        ms1Var.R0().c(new x20(p30.a(jG), false));
                                        ms1Var.C = false;
                                    }
                                    ms1Var.I0();
                                } else {
                                    t20Var2.z = eh1Var6.a;
                                }
                            }
                        }
                        break;
                        break;
                    }
                    s20 s20Var2 = (s20) obj;
                    if (yg1Var != yg1Var3) {
                        List list6 = xg1Var.a;
                        int size7 = list6.size();
                        int i7 = 0;
                        while (true) {
                            if (i7 >= size7) {
                                obj4 = null;
                                break;
                            }
                            obj4 = list6.get(i7);
                            int i8 = size7;
                            int i9 = i7;
                            if (ab1.h(((eh1) obj4).a, s20Var2.A)) {
                                break;
                            }
                            i7 = i9 + 1;
                            size7 = i8;
                        }
                        eh1 eh1Var7 = (eh1) obj4;
                        if (eh1Var7 != null) {
                            if (yg1Var != yg1Var2) {
                                s20Var = s20Var2;
                                if (yg1Var == yg1Var4) {
                                }
                            } else if (!eh1Var7.b()) {
                                s20Var = s20Var2;
                                eh1Var = s20Var.z;
                                if (eh1Var != null) {
                                    j2 = s20Var.A;
                                    hg0Var = ms1Var.K;
                                    if (hg0Var != null) {
                                        ms1Var.J0(eh1Var, j2, hg0Var);
                                        if (yg1Var == yg1Var4) {
                                        }
                                    } else {
                                        dk.i("AwaitTouchSlop.touchSlopDetector was not initialized");
                                    }
                                } else {
                                    dk.i("AwaitTouchSlop.initialDown was not initialized");
                                }
                            } else if (za1.j(eh1Var7)) {
                                size = list6.size();
                                i = 0;
                                while (true) {
                                    if (i < size) {
                                        obj5 = null;
                                        break;
                                    }
                                    obj5 = list6.get(i);
                                    if (((eh1) obj5).d) {
                                        break;
                                        break;
                                    }
                                    i++;
                                }
                                eh1Var2 = (eh1) obj5;
                                if (eh1Var2 == null) {
                                    ms1Var.I0();
                                } else {
                                    s20Var2.A = eh1Var2.a;
                                }
                                s20Var = s20Var2;
                                if (yg1Var == yg1Var4) {
                                }
                            } else {
                                f = f30.f((ye2) wa2.i(ms1Var, xs.t), eh1Var7.i);
                                hg0Var2 = ms1Var.K;
                                if (hg0Var2 != null) {
                                    s20Var = s20Var2;
                                    jA = hg0Var2.a(f, eh1Var7.c, eh1Var7.g);
                                    if ((9223372034707292159L & jA) != 9205357640488583168L) {
                                        eh1Var7.a();
                                        eh1 eh1Var8 = s20Var.z;
                                        eh1Var8.getClass();
                                        ms1Var.U0(eh1Var8, eh1Var7, jA);
                                        ms1Var.T0(eh1Var7, jA);
                                        long j5 = eh1Var7.a;
                                        t20Var = ms1Var.E;
                                        if (t20Var == null) {
                                            t20Var = new t20();
                                            t20Var.z = Long.MAX_VALUE;
                                            ms1Var.E = t20Var;
                                        }
                                        t20Var.z = j5;
                                        ms1Var.H = t20Var;
                                    } else {
                                        s20Var.B = true;
                                    }
                                    if (yg1Var == yg1Var4) {
                                    }
                                } else {
                                    dk.i("Touch slop detector not initialized.");
                                }
                            }
                            break;
                            break;
                        }
                        int size8 = list6.size();
                        int i10 = 0;
                        while (true) {
                            if (i10 >= size8) {
                                obj6 = null;
                                break;
                            }
                            obj6 = list6.get(i10);
                            if (((eh1) obj6).d) {
                                break;
                            } else {
                                i10++;
                            }
                        }
                        eh1Var7 = (eh1) obj6;
                        if (eh1Var7 == null) {
                            ms1Var.I0();
                        } else {
                            s20Var2.A = eh1Var7.a;
                            if (yg1Var != yg1Var2) {
                                s20Var = s20Var2;
                                if (yg1Var == yg1Var4 || !s20Var.B) {
                                    break;
                                }
                                if (!eh1Var7.b()) {
                                    s20Var.B = false;
                                    break;
                                }
                                eh1 eh1Var9 = s20Var.z;
                                if (eh1Var9 != null) {
                                    long j6 = s20Var.A;
                                    hg0 hg0Var3 = ms1Var.K;
                                    if (hg0Var3 != null) {
                                        ms1Var.J0(eh1Var9, j6, hg0Var3);
                                    } else {
                                        dk.i("AwaitTouchSlop.touchSlopDetector was not initialized");
                                    }
                                } else {
                                    dk.i("AwaitTouchSlop.initialDown was not initialized");
                                }
                            } else if (!eh1Var7.b()) {
                                s20Var = s20Var2;
                                eh1Var = s20Var.z;
                                if (eh1Var != null) {
                                    j2 = s20Var.A;
                                    hg0Var = ms1Var.K;
                                    if (hg0Var != null) {
                                        ms1Var.J0(eh1Var, j2, hg0Var);
                                        if (yg1Var == yg1Var4) {
                                        }
                                    } else {
                                        dk.i("AwaitTouchSlop.touchSlopDetector was not initialized");
                                    }
                                } else {
                                    dk.i("AwaitTouchSlop.initialDown was not initialized");
                                }
                            } else if (za1.j(eh1Var7)) {
                                size = list6.size();
                                i = 0;
                                while (true) {
                                    if (i < size) {
                                        obj5 = null;
                                        break;
                                    }
                                    obj5 = list6.get(i);
                                    if (((eh1) obj5).d) {
                                        break;
                                    } else {
                                        i++;
                                    }
                                }
                                eh1Var2 = (eh1) obj5;
                                if (eh1Var2 == null) {
                                    ms1Var.I0();
                                } else {
                                    s20Var2.A = eh1Var2.a;
                                }
                                s20Var = s20Var2;
                                if (yg1Var == yg1Var4) {
                                }
                            } else {
                                f = f30.f((ye2) wa2.i(ms1Var, xs.t), eh1Var7.i);
                                hg0Var2 = ms1Var.K;
                                if (hg0Var2 != null) {
                                    s20Var = s20Var2;
                                    jA = hg0Var2.a(f, eh1Var7.c, eh1Var7.g);
                                    if ((9223372034707292159L & jA) != 9205357640488583168L) {
                                        eh1Var7.a();
                                        eh1 eh1Var10 = s20Var.z;
                                        eh1Var10.getClass();
                                        ms1Var.U0(eh1Var10, eh1Var7, jA);
                                        ms1Var.T0(eh1Var7, jA);
                                        long j7 = eh1Var7.a;
                                        t20Var = ms1Var.E;
                                        if (t20Var == null) {
                                            t20Var = new t20();
                                            t20Var.z = Long.MAX_VALUE;
                                            ms1Var.E = t20Var;
                                        }
                                        t20Var.z = j7;
                                        ms1Var.H = t20Var;
                                    } else {
                                        s20Var.B = true;
                                    }
                                    if (yg1Var == yg1Var4) {
                                    }
                                } else {
                                    dk.i("Touch slop detector not initialized.");
                                }
                            }
                        }
                        break;
                        break;
                    }
                    break;
                    break;
                }
                q20 q20Var4 = (q20) obj;
                if (xg1Var.a.isEmpty() || !m32.c(xg1Var, false)) {
                    break;
                    break;
                }
                eh1 eh1Var11 = (eh1) oo.g0(xg1Var.a);
                int i11 = g30.a[q20Var4.z.ordinal()];
                p20 p20Var = p20.g;
                p20 p20Var2 = p20.f;
                p20 p20Var3 = i11 == 1 ? !ms1Var.V0() ? p20Var2 : p20Var : q20Var4.z;
                q20Var4.z = p20Var3;
                if (yg1Var == yg1Var3 && p20Var3 == p20Var) {
                    eh1Var11.a();
                    q20Var4.A = true;
                }
                if (yg1Var == yg1Var2) {
                    if (p20Var3 == p20Var2) {
                        K0(ms1Var, eh1Var11, eh1Var11.a, 0L, 12);
                    } else if (q20Var4.A) {
                        ms1Var.U0(eh1Var11, eh1Var11, 0L);
                        ms1Var.T0(eh1Var11, 0L);
                        long j8 = eh1Var11.a;
                        t20 t20Var3 = ms1Var.E;
                        if (t20Var3 == null) {
                            t20Var3 = new t20();
                            t20Var3.z = Long.MAX_VALUE;
                            ms1Var.E = t20Var3;
                        }
                        t20Var3.z = j8;
                        ms1Var.H = t20Var3;
                    }
                }
                break;
            }
            i2++;
        }
        if (ms1Var.x) {
            if (yg1Var == yg1Var3 && xg1Var.f == 6) {
                j00 j00Var = ms1Var.Y;
                byte b = 2;
                if (j00Var == null) {
                    ms1Var = this;
                    j00 j00Var2 = new j00(ms1Var.S, new p1(ViewConfiguration.get(wa2.A(ms1Var).getContext()), b), new tq(2, this, ms1.class, "onWheelScrollStopped", "onWheelScrollStopped-TH1AsA0(J)V", 4, (byte) 1), to1.Q(ms1Var).C);
                    ms1Var.Y = j00Var2;
                    j00Var = j00Var2;
                }
                rw rwVarS0 = ms1Var.s0();
                if (((pz1) j00Var.g) == null) {
                    j00Var.g = wi2.v(rwVarS0, null, new j7(j00Var, null, b), 3);
                }
            }
            j00 j00Var3 = ms1Var.Y;
            if (j00Var3 == null || xg1Var.f != 6) {
                return;
            }
            int size9 = list2.size();
            for (int i12 = 0; i12 < size9; i12++) {
                if (((eh1) list2.get(i12)).b()) {
                    return;
                }
            }
            if (yg1Var == yg1Var3 && j00Var3.a) {
                j00Var3.d(xg1Var);
                int size10 = list2.size();
                for (int i13 = 0; i13 < size10; i13++) {
                    ((eh1) list2.get(i13)).a();
                }
            }
            if (yg1Var == yg1Var2 && !j00Var3.a && j00Var3.d(xg1Var)) {
                int size11 = list2.size();
                for (int i14 = 0; i14 < size11; i14++) {
                    ((eh1) list2.get(i14)).a();
                }
            }
        }
    }

    public final void H0() {
        m30 m30Var = this.A;
        if (m30Var != null) {
            f21 f21Var = this.y;
            if (f21Var != null) {
                f21Var.b(new l30(m30Var));
            }
            this.A = null;
        }
    }

    public final void I0() {
        q20 q20Var = this.D;
        p20 p20Var = p20.h;
        if (q20Var == null) {
            q20Var = new q20();
            q20Var.z = p20Var;
            q20Var.A = false;
            this.D = q20Var;
        }
        q20Var.z = p20Var;
        q20Var.A = false;
        this.H = q20Var;
    }

    public final void J0(eh1 eh1Var, long j, hg0 hg0Var) {
        r20 r20Var = this.G;
        if (r20Var == null) {
            r20Var = new r20();
            r20Var.z = null;
            r20Var.A = Long.MAX_VALUE;
            this.G = r20Var;
        }
        r20Var.z = eh1Var;
        r20Var.A = j;
        hg0Var.a = 0L;
        this.H = r20Var;
    }

    public final void L0(y20 y20Var) {
        if ((y20Var instanceof w20) && !this.B) {
            this.B = true;
            W0();
        }
        R0().c(y20Var);
    }

    public final void N0(x20 x20Var) {
        rw rwVar = (rw) ((zc0) this.P.h).a();
        if (rwVar == null) {
            dk.t("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
        } else {
            wi2.v(rwVar, null, new i(x20Var, this, null, (byte) 21), 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O0(hv hvVar) throws Throwable {
        h30 h30Var;
        if (hvVar instanceof h30) {
            h30Var = (h30) hvVar;
            int i = h30Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                h30Var.k = i - Integer.MIN_VALUE;
            } else {
                h30Var = new h30(this, hvVar);
            }
        } else {
            h30Var = new h30(this, hvVar);
        }
        Object obj = h30Var.i;
        int i2 = h30Var.k;
        if (i2 == 0) {
            oa1.s(obj);
            m30 m30Var = this.A;
            if (m30Var != null) {
                f21 f21Var = this.y;
                if (f21Var != null) {
                    l30 l30Var = new l30(m30Var);
                    h30Var.k = 1;
                    Object objA = f21Var.a(l30Var, h30Var);
                    sw swVar = sw.f;
                    if (objA == swVar) {
                        return swVar;
                    }
                }
            }
            N0(new x20(0L, false));
            return nc2.a;
        }
        if (i2 != 1) {
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        oa1.s(obj);
        this.A = null;
        N0(new x20(0L, false));
        return nc2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object P0(w20 w20Var, hv hvVar) {
        i30 i30Var;
        f21 f21Var;
        m30 m30Var;
        w20 w20Var2;
        m30 m30Var2;
        if (hvVar instanceof i30) {
            i30Var = (i30) hvVar;
            int i = i30Var.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                i30Var.m = i - Integer.MIN_VALUE;
            } else {
                i30Var = new i30(this, hvVar);
            }
        } else {
            i30Var = new i30(this, hvVar);
        }
        Object obj = i30Var.k;
        int i2 = i30Var.m;
        sw swVar = sw.f;
        if (i2 == 0) {
            oa1.s(obj);
            m30 m30Var3 = this.A;
            if (m30Var3 != null && (f21Var = this.y) != null) {
                l30 l30Var = new l30(m30Var3);
                i30Var.i = w20Var;
                i30Var.m = 1;
                if (f21Var.a(l30Var, i30Var) != swVar) {
                }
                return swVar;
            }
            this.A = m30Var;
            long j = w20Var.a;
            return nc2.a;
        }
        if (i2 == 1) {
            w20Var = i30Var.i;
            oa1.s(obj);
        } else {
            if (i2 != 2) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m30Var2 = i30Var.j;
            w20Var2 = i30Var.i;
            oa1.s(obj);
        }
        m30Var = m30Var2;
        w20Var = w20Var2;
        this.A = m30Var;
        long j2 = w20Var.a;
        return nc2.a;
        m30Var = new m30();
        f21 f21Var2 = this.y;
        if (f21Var2 != null) {
            i30Var.i = w20Var;
            i30Var.j = m30Var;
            i30Var.m = 2;
            if (f21Var2.a(m30Var, i30Var) != swVar) {
                w20Var2 = w20Var;
                m30Var2 = m30Var;
                m30Var = m30Var2;
                w20Var = w20Var2;
            }
            return swVar;
        }
        this.A = m30Var;
        long j3 = w20Var.a;
        return nc2.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Q0(x20 x20Var, hv hvVar) throws Throwable {
        j30 j30Var;
        if (hvVar instanceof j30) {
            j30Var = (j30) hvVar;
            int i = j30Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                j30Var.l = i - Integer.MIN_VALUE;
            } else {
                j30Var = new j30(this, hvVar);
            }
        } else {
            j30Var = new j30(this, hvVar);
        }
        Object obj = j30Var.j;
        int i2 = j30Var.l;
        if (i2 == 0) {
            oa1.s(obj);
            m30 m30Var = this.A;
            if (m30Var != null) {
                f21 f21Var = this.y;
                if (f21Var != null) {
                    n30 n30Var = new n30(m30Var);
                    j30Var.i = x20Var;
                    j30Var.l = 1;
                    Object objA = f21Var.a(n30Var, j30Var);
                    sw swVar = sw.f;
                    if (objA == swVar) {
                        return swVar;
                    }
                }
            }
            N0(x20Var);
            return nc2.a;
        }
        if (i2 != 1) {
            dk.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        x20Var = j30Var.i;
        oa1.s(obj);
        this.A = null;
        N0(x20Var);
        return nc2.a;
    }

    public final um R0() {
        ik ikVar = this.z;
        if (ikVar != null) {
            return ikVar;
        }
        dk.i("Events channel not initialized.");
        return null;
    }

    @Override // defpackage.qp0
    public final boolean S(KeyEvent keyEvent) {
        long jFloatToRawIntBits;
        if (!this.x || ((!jp0.a(np0.t(keyEvent), jp0.D) && !jp0.a(to1.e(keyEvent.getKeyCode()), jp0.C)) || np0.y(keyEvent) != 2 || keyEvent.isCtrlPressed())) {
            return false;
        }
        boolean z = this.S.d == ua1.f;
        pu puVar = this.V;
        if (z) {
            int i = (int) (puVar.z & 4294967295L);
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(jp0.a(to1.e(keyEvent.getKeyCode()), jp0.C) ? i : -i)));
        } else {
            int i2 = (int) (puVar.z >> 32);
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(jp0.a(to1.e(keyEvent.getKeyCode()), jp0.C) ? i2 : -i2)) << 32);
        }
        wi2.v(s0(), null, new ks1(this, jFloatToRawIntBits, null, (byte) 0), 3);
        return true;
    }

    public final gh1 S0() {
        gh1 gh1Var = this.I;
        if (gh1Var != null) {
            return gh1Var;
        }
        dk.i("Velocity Tracker not initialized.");
        return null;
    }

    public final void T0(eh1 eh1Var, long j) {
        long jC = to1.P(this.f).c(0L);
        if (!x71.b(this.J, 9205357640488583168L) && !x71.b(jC, this.J)) {
            this.M = x71.e(this.M, x71.d(jC, this.J));
        }
        this.J = jC;
        ab1.b(S0(), eh1Var, this.M);
        R0().c(new v20(j, false));
    }

    public final void U0(eh1 eh1Var, eh1 eh1Var2, long j) {
        if (this.I == null) {
            this.I = new gh1((byte) 22);
        }
        ab1.b(S0(), eh1Var, 0L);
        long jD = x71.d(eh1Var2.c, j);
        this.M = 0L;
        if (((Boolean) this.w.k(new lh1(eh1Var.i))).booleanValue()) {
            if (!this.B) {
                if (this.z == null) {
                    this.z = p5.a(Integer.MAX_VALUE, 6, null);
                }
                W0();
            }
            this.J = to1.P(this).c(0L);
            R0().c(new w20(jD));
        }
    }

    public final boolean V0() {
        us1 us1Var = this.S;
        if (us1Var.a.b()) {
            return true;
        }
        t6 t6Var = us1Var.b;
        if (t6Var == null) {
            return false;
        }
        q40 q40Var = t6Var.c;
        EdgeEffect edgeEffect = q40Var.d;
        if (edgeEffect != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? u5.d(edgeEffect) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect2 = q40Var.e;
        if (edgeEffect2 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? u5.d(edgeEffect2) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect3 = q40Var.f;
        if (edgeEffect3 != null) {
            if ((Build.VERSION.SDK_INT >= 31 ? u5.d(edgeEffect3) : 0.0f) != 0.0f) {
                return true;
            }
        }
        EdgeEffect edgeEffect4 = q40Var.g;
        if (edgeEffect4 != null) {
            return (Build.VERSION.SDK_INT >= 31 ? u5.d(edgeEffect4) : 0.0f) != 0.0f;
        }
        return false;
    }

    public final void W0() {
        this.B = true;
        if (this.z == null) {
            this.z = p5.a(Integer.MAX_VALUE, 6, null);
        }
        wi2.v(s0(), null, new k30(this, null), 3);
    }

    public final void X0(t6 t6Var, jy jyVar, f21 f21Var, ua1 ua1Var, ns1 ns1Var, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5 = true;
        if (this.x != z) {
            this.T.a = z;
            this.Q.t = z;
            z3 = true;
        } else {
            z3 = false;
        }
        jy jyVar2 = jyVar == null ? this.R : jyVar;
        us1 us1Var = this.S;
        if (sm.d(us1Var.a, ns1Var)) {
            z4 = false;
        } else {
            us1Var.a = ns1Var;
            z4 = true;
        }
        us1Var.b = t6Var;
        ua1 ua1Var2 = us1Var.d;
        if (ua1Var2 != ua1Var) {
            us1Var.d = ua1Var;
            ua1Var2 = ua1Var;
            z4 = true;
        }
        if (us1Var.e != z2) {
            us1Var.e = z2;
            z4 = true;
        }
        us1Var.c = jyVar2;
        us1Var.f = this.P;
        pu puVar = this.V;
        puVar.t = ua1Var;
        puVar.v = z2;
        this.N = t6Var;
        this.O = jyVar;
        xq1 xq1Var = gs1.a;
        ua1 ua1Var3 = ua1.f;
        if (ua1Var2 != ua1Var3) {
            ua1Var3 = ua1.g;
        }
        this.w = xq1Var;
        if (this.x != z) {
            this.x = z;
            if (!z) {
                H0();
                this.L = null;
            }
            z4 = true;
        }
        if (!sm.d(this.y, f21Var)) {
            H0();
            this.y = f21Var;
        }
        if (this.v != ua1Var3) {
            this.v = ua1Var3;
        } else {
            z5 = z4;
        }
        if (z5) {
            boolean z6 = this.C;
            u20 u20Var = u20.a;
            if (z6) {
                I0();
                if (this.B) {
                    R0().c(u20Var);
                }
                this.I = null;
            }
            sj0 sj0Var = this.L;
            if (sj0Var != null) {
                sj0Var.a();
                ms1 ms1Var = sj0Var.a;
                if (ms1Var.B) {
                    ms1Var.L0(u20Var);
                }
                sj0Var.g = null;
                tj0 tj0Var = sj0Var.k;
                tj0Var.a = 0;
                tj0Var.b.clear();
            }
        }
        if (z3) {
            this.W = null;
            this.X = null;
            za1.z(this);
        }
    }

    @Override // defpackage.nz
    public final void a() {
        f0();
        if (this.s) {
            yz yzVar = to1.Q(this).C;
            jy jyVar = this.R;
            jyVar.getClass();
            jyVar.a = new vx(new gh1(yzVar));
        }
        j00 j00Var = this.Y;
        if (j00Var != null) {
            j00Var.e = to1.Q(this).C;
        }
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        if (this.x && (this.W == null || this.X == null)) {
            this.W = new u7(this, (byte) 15);
            this.X = new ks1(this, null);
        }
        u7 u7Var = this.W;
        if (u7Var != null) {
            hp0[] hp0VarArr = zu1.a;
            bv1Var.a(ou1.d, new t0(null, u7Var));
        }
        ks1 ks1Var = this.X;
        if (ks1Var != null) {
            hp0[] hp0VarArr2 = zu1.a;
            bv1Var.a(ou1.e, ks1Var);
        }
    }

    @Override // defpackage.ih1
    public final void f0() {
        if (this.C) {
            I0();
            if (this.B) {
                R0().c(u20.a);
            }
            this.I = null;
        }
        this.C = false;
    }

    @Override // defpackage.qp0
    public final boolean k(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }

    @Override // defpackage.o01
    public final void w0() {
        if (this.s) {
            yz yzVar = to1.Q(this).C;
            jy jyVar = this.R;
            jyVar.getClass();
            jyVar.a = new vx(new gh1(yzVar));
        }
        j00 j00Var = this.Y;
        if (j00Var != null) {
            j00Var.e = to1.Q(this).C;
        }
    }

    @Override // defpackage.o01
    public final void x0() {
        this.B = false;
        H0();
        this.M = 0L;
    }

    public final void M0(long j) {
    }
}
