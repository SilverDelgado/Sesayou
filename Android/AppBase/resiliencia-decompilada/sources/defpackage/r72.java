package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r72 {
    public static final ap a = cp.b(xo.a, 0, 0, 0, 0, xo.b, 0, 0, 0, xo.c, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -546, 65535);
    public static final ap b = cp.d(xo.d, 0, 0, 0, 0, xo.e, 0, 0, 0, xo.f, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -546, 65535);

    public static final void a(boolean z, boolean z2, final uq uqVar, he0 he0Var, final int i) {
        final boolean z3;
        final boolean z4;
        ap apVarD;
        int i2;
        he0Var.X(536606619);
        int i3 = i | 50;
        if (he0Var.O(i3 & 1, (i3 & 147) != 146)) {
            he0Var.T();
            if ((i & 1) == 0 || he0Var.y()) {
                z3 = (((Configuration) he0Var.j(r5.a)).uiMode & 48) == 32;
                z4 = true;
            } else {
                he0Var.R();
                z3 = z;
                z4 = z2;
            }
            he0Var.q();
            if (z4 && (i2 = Build.VERSION.SDK_INT) >= 31) {
                he0Var.W(179817292);
                Context context = (Context) he0Var.j(r5.b);
                if (z3) {
                    if (i2 >= 34) {
                        apVarD = cp.b(wi2.q(context, R.color.system_primary_dark), wi2.q(context, R.color.system_on_primary_dark), wi2.q(context, R.color.system_primary_container_dark), wi2.q(context, R.color.system_on_primary_container_dark), wi2.q(context, R.color.system_primary_light), wi2.q(context, R.color.system_secondary_dark), wi2.q(context, R.color.system_on_secondary_dark), wi2.q(context, R.color.system_secondary_container_dark), wi2.q(context, R.color.system_on_secondary_container_dark), wi2.q(context, R.color.system_tertiary_dark), wi2.q(context, R.color.system_on_tertiary_dark), wi2.q(context, R.color.system_tertiary_container_dark), wi2.q(context, R.color.system_on_tertiary_container_dark), wi2.q(context, R.color.system_background_dark), wi2.q(context, R.color.system_on_background_dark), wi2.q(context, R.color.system_surface_dark), wi2.q(context, R.color.system_on_surface_dark), wi2.q(context, R.color.system_surface_variant_dark), wi2.q(context, R.color.system_on_surface_variant_dark), wi2.q(context, R.color.system_primary_dark), wi2.q(context, R.color.system_surface_light), wi2.q(context, R.color.system_on_surface_light), wi2.q(context, R.color.system_outline_dark), wi2.q(context, R.color.system_outline_variant_dark), 0L, wi2.q(context, R.color.system_surface_bright_dark), wi2.q(context, R.color.system_surface_container_dark), wi2.q(context, R.color.system_surface_container_high_dark), wi2.q(context, R.color.system_surface_container_highest_dark), wi2.q(context, R.color.system_surface_container_low_dark), wi2.q(context, R.color.system_surface_container_lowest_dark), wi2.q(context, R.color.system_surface_dim_dark), wi2.q(context, R.color.system_primary_fixed), wi2.q(context, R.color.system_primary_fixed_dim), wi2.q(context, R.color.system_on_primary_fixed), wi2.q(context, R.color.system_on_primary_fixed_variant), wi2.q(context, R.color.system_secondary_fixed), wi2.q(context, R.color.system_secondary_fixed_dim), wi2.q(context, R.color.system_on_secondary_fixed), wi2.q(context, R.color.system_on_secondary_fixed_variant), wi2.q(context, R.color.system_tertiary_fixed), wi2.q(context, R.color.system_tertiary_fixed_dim), wi2.q(context, R.color.system_on_tertiary_fixed), wi2.q(context, R.color.system_on_tertiary_fixed_variant), 331350016, 0);
                    } else {
                        m82 m82VarM = wi2.m(context);
                        long j = m82VarM.x;
                        long j2 = m82VarM.A;
                        long j3 = m82VarM.z;
                        long j4 = m82VarM.w;
                        long j5 = m82VarM.y;
                        long j6 = m82VarM.E;
                        long j7 = m82VarM.H;
                        long j8 = m82VarM.G;
                        long j9 = m82VarM.D;
                        long j10 = m82VarM.L;
                        long j11 = m82VarM.O;
                        long j12 = m82VarM.N;
                        long j13 = m82VarM.K;
                        long j14 = m82VarM.s;
                        long j15 = m82VarM.g;
                        long j16 = m82VarM.l;
                        apVarD = cp.b(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12, j13, j14, j15, j14, j15, j16, m82VarM.i, j, j15, m82VarM.o, m82VarM.j, j16, m82VarM.u, m82VarM.m, m82VarM.q, m82VarM.p, m82VarM.n, m82VarM.r, m82VarM.t, j14, j4, j, m82VarM.B, j3, j9, j6, m82VarM.I, j8, j13, j10, m82VarM.P, j12, 62914560, 0);
                    }
                } else if (i2 >= 34) {
                    apVarD = cp.d(wi2.q(context, R.color.system_primary_light), wi2.q(context, R.color.system_on_primary_light), wi2.q(context, R.color.system_primary_container_light), wi2.q(context, R.color.system_on_primary_container_light), wi2.q(context, R.color.system_primary_dark), wi2.q(context, R.color.system_secondary_light), wi2.q(context, R.color.system_on_secondary_light), wi2.q(context, R.color.system_secondary_container_light), wi2.q(context, R.color.system_on_secondary_container_light), wi2.q(context, R.color.system_tertiary_light), wi2.q(context, R.color.system_on_tertiary_light), wi2.q(context, R.color.system_tertiary_container_light), wi2.q(context, R.color.system_on_tertiary_container_light), wi2.q(context, R.color.system_background_light), wi2.q(context, R.color.system_on_background_light), wi2.q(context, R.color.system_surface_light), wi2.q(context, R.color.system_on_surface_light), wi2.q(context, R.color.system_surface_variant_light), wi2.q(context, R.color.system_on_surface_variant_light), wi2.q(context, R.color.system_primary_light), wi2.q(context, R.color.system_surface_dark), wi2.q(context, R.color.system_on_surface_dark), wi2.q(context, R.color.system_outline_light), wi2.q(context, R.color.system_outline_variant_light), 0L, wi2.q(context, R.color.system_surface_bright_light), wi2.q(context, R.color.system_surface_container_light), wi2.q(context, R.color.system_surface_container_high_light), wi2.q(context, R.color.system_surface_container_highest_light), wi2.q(context, R.color.system_surface_container_low_light), wi2.q(context, R.color.system_surface_container_lowest_light), wi2.q(context, R.color.system_surface_dim_light), wi2.q(context, R.color.system_primary_fixed), wi2.q(context, R.color.system_primary_fixed_dim), wi2.q(context, R.color.system_on_primary_fixed), wi2.q(context, R.color.system_on_primary_fixed_variant), wi2.q(context, R.color.system_secondary_fixed), wi2.q(context, R.color.system_secondary_fixed_dim), wi2.q(context, R.color.system_on_secondary_fixed), wi2.q(context, R.color.system_on_secondary_fixed_variant), wi2.q(context, R.color.system_tertiary_fixed), wi2.q(context, R.color.system_tertiary_fixed_dim), wi2.q(context, R.color.system_on_tertiary_fixed), wi2.q(context, R.color.system_on_tertiary_fixed_variant), 331350016, 0);
                } else {
                    m82 m82VarM2 = wi2.m(context);
                    long j17 = m82VarM2.y;
                    long j18 = m82VarM2.v;
                    long j19 = m82VarM2.w;
                    long j20 = m82VarM2.B;
                    long j21 = m82VarM2.x;
                    long j22 = m82VarM2.F;
                    long j23 = m82VarM2.C;
                    long j24 = m82VarM2.D;
                    long j25 = m82VarM2.I;
                    long j26 = m82VarM2.M;
                    long j27 = m82VarM2.J;
                    long j28 = m82VarM2.K;
                    long j29 = m82VarM2.P;
                    long j30 = m82VarM2.b;
                    long j31 = m82VarM2.r;
                    long j32 = m82VarM2.g;
                    apVarD = cp.d(j17, j18, j19, j20, j21, j22, j23, j24, j25, j26, j27, j28, j29, j30, j31, j30, j31, j32, m82VarM2.l, j17, m82VarM2.o, m82VarM2.d, m82VarM2.k, m82VarM2.i, m82VarM2.u, j30, m82VarM2.e, m82VarM2.f, j32, m82VarM2.c, m82VarM2.a, m82VarM2.h, j19, j21, j20, m82VarM2.z, j24, m82VarM2.E, j25, m82VarM2.G, j28, m82VarM2.L, j29, m82VarM2.N, 62914560, 0);
                }
                he0Var.p(false);
            } else if (z3) {
                he0Var.W(282900778);
                he0Var.p(false);
                apVarD = a;
            } else {
                he0Var.W(282901803);
                he0Var.p(false);
                apVarD = b;
            }
            uy0.b(apVarD, null, xa2.a, uqVar, he0Var, 3456);
        } else {
            he0Var.R();
            z3 = z;
            z4 = z2;
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0(z3, z4, uqVar, i) { // from class: q72
                public final /* synthetic */ boolean f;
                public final /* synthetic */ boolean g;
                public final /* synthetic */ uq h;

                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iV = ib1.v(385);
                    r72.a(this.f, this.g, this.h, (he0) obj, iV);
                    return nc2.a;
                }
            };
        }
    }
}
