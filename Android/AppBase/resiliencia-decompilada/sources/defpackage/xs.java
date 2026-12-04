package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xs {
    public static final k40 a = new k40(q5.r, (byte) 1);
    public static final k40 b = new k40(q5.s, (byte) 1);
    public static final k40 c = new k40(q5.u, (byte) 1);
    public static final k40 d = new k40(q5.t, (byte) 1);
    public static final k40 e = new k40(q5.w, (byte) 1);
    public static final k40 f = new k40(q5.v, (byte) 1);
    public static final k40 g = new k40(q5.C, (byte) 1);
    public static final k40 h = new k40(q5.y, (byte) 1);
    public static final k40 i = new k40(q5.z, (byte) 1);
    public static final k40 j = new k40(q5.B, (byte) 1);
    public static final k40 k = new k40(q5.A, (byte) 1);
    public static final k40 l = new k40(q5.D, (byte) 1);
    public static final k40 m = new k40(q5.E, (byte) 1);
    public static final k40 n = new k40(q5.F, (byte) 1);
    public static final k40 o = new k40(q5.H, (byte) 1);
    public static final k40 p;
    public static final k40 q;
    public static final k40 r;
    public static final k40 s;
    public static final k40 t;
    public static final k40 u;
    public static final k40 v;
    public static final k40 w;
    public static final k40 x;

    static {
        to1.E(new z2((byte) 7));
        p = new k40(q5.K, (byte) 1);
        q = new k40(q5.J, (byte) 1);
        r = new k40(ws.h, (byte) 1);
        s = new k40(ws.i, (byte) 1);
        t = new k40(ws.j, (byte) 1);
        u = new k40(ws.k, (byte) 1);
        v = new k40(q5.G, (byte) 1);
        w = new k40(q5.I, (byte) 0);
        x = new k40(q5.x, (byte) 1);
    }

    public static final void a(pb1 pb1Var, v01 v01Var, uq uqVar, he0 he0Var, int i2) {
        he0Var.X(1925803616);
        int i3 = i2 | (he0Var.f(pb1Var) ? 4 : 2) | (he0Var.f(v01Var) ? 32 : 16) | (he0Var.h(uqVar) ? 256 : 128);
        if (he0Var.O(i3 & 1, (i3 & 147) != 146)) {
            b5 b5Var = (b5) pb1Var;
            sc scVarA = a.a(b5Var.getAccessibilityManager());
            sc scVarA2 = b.a(b5Var.getAutofill());
            sc scVarA3 = d.a(b5Var.getAutofillManager());
            sc scVarA4 = c.a(b5Var.getAutofillTree());
            sc scVarA5 = e.a(b5Var.getClipboardManager());
            sc scVarA6 = f.a(b5Var.getClipboard());
            sc scVarA7 = h.a(b5Var.getDensity());
            sc scVarA8 = i.a(b5Var.getFocusOwner());
            sc scVarA9 = j.a(b5Var.getFontLoader());
            scVarA9.c = false;
            sc scVarA10 = k.a(b5Var.getFontFamilyResolver());
            scVarA10.c = false;
            wi2.d(new sc[]{scVarA, scVarA2, scVarA3, scVarA4, scVarA5, scVarA6, scVarA7, scVarA8, scVarA9, scVarA10, l.a(b5Var.getHapticFeedBack()), m.a(b5Var.getInputModeManager()), n.a(b5Var.getLayoutDirection()), p.a(b5Var.getTextInputService()), q.a(b5Var.getSoftwareKeyboardController()), r.a(b5Var.getTextToolbar()), s.a(v01Var), t.a(b5Var.getViewConfiguration()), u.a(b5Var.getWindowInfo()), v.a(b5Var.getPointerIconService()), g.a(b5Var.getGraphicsContext()), kw0.a.a(b5Var.getRetainedValuesStore()), o.a(b5Var.getLocaleList())}, uqVar, he0Var, ((i3 >> 3) & 112) | 8);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new j6(pb1Var, v01Var, uqVar, i2, (byte) 1);
        }
    }

    public static final void b(String str) {
        throw new IllegalStateException(("CompositionLocal " + str + " not present").toString());
    }
}
