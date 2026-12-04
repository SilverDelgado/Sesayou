package defpackage;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.Bundle;
import java.util.Arrays;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class s7 {
    public final /* synthetic */ byte a;
    public int b;
    public final Object c;
    public Object d;
    public Object e;

    public s7(Bundle bundle) {
        this.a = (byte) 2;
        bundle.getClass();
        String string = bundle.getString("nav-entry-state:id");
        if (string == null) {
            oa1.p("nav-entry-state:id");
            throw null;
        }
        this.c = string;
        int i = bundle.getInt("nav-entry-state:destination-id", Integer.MIN_VALUE);
        if (i == Integer.MIN_VALUE && bundle.getInt("nav-entry-state:destination-id", Integer.MAX_VALUE) == Integer.MAX_VALUE) {
            oa1.p("nav-entry-state:destination-id");
            throw null;
        }
        this.b = i;
        Bundle bundle2 = bundle.getBundle("nav-entry-state:args");
        if (bundle2 == null) {
            oa1.p("nav-entry-state:args");
            throw null;
        }
        this.d = bundle2;
        Bundle bundle3 = bundle.getBundle("nav-entry-state:saved-state");
        if (bundle3 != null) {
            this.e = bundle3;
        } else {
            oa1.p("nav-entry-state:saved-state");
            throw null;
        }
    }

    public String a() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.d)[i2];
            if (obj instanceof SerialDescriptor) {
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                boolean zD = sm.d(serialDescriptor.c(), y02.c);
                int[] iArr = (int[]) this.e;
                if (!zD) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(serialDescriptor.e(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.e)[i2]);
                    sb.append("]");
                }
            } else if (obj == o3.W) {
                sb.append("[<debug info disabled>]");
            } else if (obj != o3.X) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public int b() {
        Paint.Cap strokeCap = ((Paint) this.c).getStrokeCap();
        int i = strokeCap == null ? -1 : t7.a[strokeCap.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public int c() {
        Paint.Join strokeJoin = ((Paint) this.c).getStrokeJoin();
        int i = strokeJoin == null ? -1 : t7.b[strokeJoin.ordinal()];
        if (i == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return 2;
    }

    public void d() {
        int i = this.b * 2;
        this.d = Arrays.copyOf((Object[]) this.d, i);
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = -1;
        }
        kf.d0(0, 0, 14, (int[]) this.e, iArr);
        this.e = iArr;
    }

    public void e(float f) {
        ((Paint) this.c).setAlpha((int) Math.rint(f * 255.0f));
    }

    public void f(int i) {
        if (this.b == i) {
            return;
        }
        this.b = i;
        Paint paint = (Paint) this.c;
        if (Build.VERSION.SDK_INT >= 29) {
            paint.setBlendMode(wa2.E(i));
        } else {
            paint.setXfermode(new PorterDuffXfermode(wa2.F(i)));
        }
    }

    public void g(long j) {
        ((Paint) this.c).setColor(to1.T(j));
    }

    public void h(ii iiVar) {
        this.e = iiVar;
        ((Paint) this.c).setColorFilter(iiVar != null ? iiVar.a : null);
    }

    public void i(int i) {
        Paint.Cap cap;
        Paint paint = (Paint) this.c;
        if (i == 2) {
            cap = Paint.Cap.SQUARE;
        } else if (i == 1) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = i == 0 ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    public void j(int i) {
        Paint.Join join;
        Paint paint = (Paint) this.c;
        if (i == 0) {
            join = Paint.Join.MITER;
        } else if (i == 2) {
            join = Paint.Join.BEVEL;
        } else {
            join = i == 1 ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    public void k(int i) {
        ((Paint) this.c).setStyle(i == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return a();
            default:
                return super.toString();
        }
    }

    public s7(w31 w31Var, int i) {
        this.a = (byte) 2;
        this.c = w31Var.k;
        this.b = i;
        this.d = w31Var.a();
        Bundle bundleM = p5.m((ic1[]) Arrays.copyOf(new ic1[0], 0));
        this.e = bundleM;
        w31Var.m.q(bundleM);
    }

    public s7(co0 co0Var) {
        this.a = (byte) 1;
        this.c = co0Var;
        this.d = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        this.e = iArr;
        this.b = -1;
    }

    public s7(Paint paint) {
        this.a = (byte) 0;
        this.c = paint;
        this.b = 3;
    }
}
