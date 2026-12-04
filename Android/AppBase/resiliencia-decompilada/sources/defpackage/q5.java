package defpackage;

import android.os.Looper;
import android.view.Choreographer;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class q5 extends fq0 implements zc0 {
    public static final q5 A;
    public static final q5 B;
    public static final q5 C;
    public static final q5 D;
    public static final q5 E;
    public static final q5 F;
    public static final q5 G;
    public static final q5 H;
    public static final q5 I;
    public static final q5 J;
    public static final q5 K;
    public static final q5 h;
    public static final q5 i;
    public static final q5 j;
    public static final q5 k;
    public static final q5 l;
    public static final q5 m;
    public static final q5 n;
    public static final q5 o;
    public static final q5 p;
    public static final q5 q;
    public static final q5 r;
    public static final q5 s;
    public static final q5 t;
    public static final q5 u;
    public static final q5 v;
    public static final q5 w;
    public static final q5 x;
    public static final q5 y;
    public static final q5 z;
    public final /* synthetic */ byte g;

    static {
        int i2 = 0;
        h = new q5(i2, (byte) 0);
        i = new q5(i2, (byte) 1);
        j = new q5(i2, (byte) 2);
        k = new q5(i2, (byte) 3);
        l = new q5(i2, (byte) 4);
        m = new q5(i2, (byte) 5);
        n = new q5(i2, (byte) 6);
        o = new q5(i2, (byte) 7);
        p = new q5(i2, (byte) 8);
        q = new q5(i2, (byte) 9);
        r = new q5(i2, (byte) 10);
        s = new q5(i2, (byte) 11);
        t = new q5(i2, (byte) 12);
        u = new q5(i2, (byte) 13);
        v = new q5(i2, (byte) 14);
        w = new q5(i2, (byte) 15);
        x = new q5(i2, (byte) 16);
        y = new q5(i2, (byte) 17);
        z = new q5(i2, (byte) 18);
        A = new q5(i2, (byte) 19);
        B = new q5(i2, (byte) 20);
        C = new q5(i2, (byte) 21);
        D = new q5(i2, (byte) 22);
        E = new q5(i2, (byte) 23);
        F = new q5(i2, (byte) 24);
        G = new q5(i2, (byte) 25);
        H = new q5(i2, (byte) 26);
        I = new q5(i2, (byte) 27);
        J = new q5(i2, (byte) 28);
        K = new q5(i2, (byte) 29);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q5(int i2, byte b) {
        super(i2);
        this.g = b;
    }

    @Override // defpackage.zc0
    public final Object a() {
        Choreographer choreographer;
        switch (this.g) {
            case 0:
                r5.a("LocalConfiguration");
                throw null;
            case 1:
                r5.a("LocalContext");
                throw null;
            case 2:
                r5.a("LocalImageVectorCache");
                throw null;
            case 3:
                r5.a("LocalResourceIdCache");
                throw null;
            case 4:
                r5.a("LocalView");
                throw null;
            case 5:
                return UUID.randomUUID();
            case 6:
                return Boolean.FALSE;
            case 7:
                return "DEFAULT_TEST_TAG";
            case EstadoUi.Error.$stable /* 8 */:
                return UUID.randomUUID();
            case 9:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    uy uyVar = l10.a;
                    choreographer = (Choreographer) wa2.C(cy0.a, new x9(2, null));
                }
                aa aaVar = new aa(choreographer, qk.x(Looper.getMainLooper()));
                return d91.M(aaVar, aaVar.q);
            case 10:
            case 11:
                return null;
            case 12:
                xs.b("LocalAutofillManager");
                throw null;
            case 13:
                xs.b("LocalAutofillTree");
                throw null;
            case 14:
                xs.b("LocalClipboard");
                throw null;
            case ab1.f /* 15 */:
                xs.b("LocalClipboardManager");
                throw null;
            case 16:
                return Boolean.TRUE;
            case 17:
                xs.b("LocalDensity");
                throw null;
            case 18:
                xs.b("LocalFocusManager");
                throw null;
            case 19:
                xs.b("LocalFontFamilyResolver");
                throw null;
            case 20:
                xs.b("LocalFontLoader");
                throw null;
            case 21:
                xs.b("LocalGraphicsContext");
                throw null;
            case 22:
                xs.b("LocalHapticFeedback");
                throw null;
            case 23:
                xs.b("LocalInputManager");
                throw null;
            case 24:
                xs.b("LocalLayoutDirection");
                throw null;
            case 25:
                return null;
            case 26:
                xs.b("LocalProvidableLocaleList");
                throw null;
            case 27:
                return Boolean.FALSE;
            case 28:
            default:
                return null;
        }
    }
}
