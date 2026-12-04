package defpackage;

import android.graphics.PathMeasure;
import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ws extends fq0 implements zc0 {
    public static final ws h;
    public static final ws i;
    public static final ws j;
    public static final ws k;
    public static final ws l;
    public static final ws m;
    public static final ws n;
    public static final ws o;
    public static final ws p;
    public static final ws q;
    public static final ws r;
    public static final ws s;
    public final /* synthetic */ byte g;

    static {
        int i2 = 0;
        h = new ws(i2, (byte) 0);
        i = new ws(i2, (byte) 1);
        j = new ws(i2, (byte) 2);
        k = new ws(i2, (byte) 3);
        l = new ws(i2, (byte) 4);
        m = new ws(i2, (byte) 5);
        n = new ws(i2, (byte) 6);
        o = new ws(i2, (byte) 7);
        p = new ws(i2, (byte) 8);
        q = new ws(i2, (byte) 9);
        r = new ws(i2, (byte) 10);
        s = new ws(i2, (byte) 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ws(int i2, byte b) {
        super(i2);
        this.g = b;
    }

    @Override // defpackage.zc0
    public final Object a() {
        switch (this.g) {
            case 0:
                xs.b("LocalTextToolbar");
                throw null;
            case 1:
                xs.b("LocalUriHandler");
                throw null;
            case 2:
                xs.b("LocalViewConfiguration");
                throw null;
            case 3:
                xs.b("LocalWindowInfo");
                throw null;
            case 4:
                return Boolean.TRUE;
            case 5:
                return Boolean.FALSE;
            case 6:
                return Boolean.FALSE;
            case 7:
                return new dr0(3);
            case EstadoUi.Error.$stable /* 8 */:
                return new b8(new PathMeasure());
            case 9:
            case 10:
                return null;
            default:
                return nc2.a;
        }
    }
}
