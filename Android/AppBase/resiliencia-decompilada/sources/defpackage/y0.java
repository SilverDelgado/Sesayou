package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {
    public Object a;
    public Object b;

    public y0() {
        this.b = new int[2];
    }

    public void c() {
        zc zcVar = (zc) this.a;
        if (zcVar != null) {
            try {
                ((cd) this.b).i.unregisterReceiver(zcVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter d();

    public abstract int[] e(int i);

    public abstract int f();

    public MenuItem g(MenuItem menuItem) {
        if (!(menuItem instanceof x12)) {
            return menuItem;
        }
        x12 x12Var = (x12) menuItem;
        ax1 ax1Var = (ax1) this.b;
        if (ax1Var == null) {
            ax1Var = new ax1(0);
            this.b = ax1Var;
        }
        MenuItem menuItem2 = (MenuItem) ax1Var.get(menuItem);
        if (menuItem2 != null) {
            return menuItem2;
        }
        tz0 tz0Var = new tz0((Context) this.a, x12Var);
        ((ax1) this.b).put(x12Var, tz0Var);
        return tz0Var;
    }

    public int[] h(int i, int i2) {
        if (i < 0 || i2 < 0 || i == i2) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i;
        iArr[1] = i2;
        return iArr;
    }

    public String i() {
        String str = (String) this.a;
        if (str != null) {
            return str;
        }
        sm.L("text");
        throw null;
    }

    public abstract void j();

    public abstract int[] k(int i);

    public void l() {
        c();
        IntentFilter intentFilterD = d();
        if (intentFilterD.countActions() == 0) {
            return;
        }
        zc zcVar = (zc) this.a;
        if (zcVar == null) {
            zcVar = new zc(this);
            this.a = zcVar;
        }
        ((cd) this.b).i.registerReceiver(zcVar, intentFilterD);
    }

    public y0(Context context) {
        this.a = context;
    }

    public y0(cd cdVar) {
        this.b = cdVar;
    }
}
