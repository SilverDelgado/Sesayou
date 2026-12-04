package es.uma.seguridad.appbase;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import defpackage.as;
import defpackage.by0;
import defpackage.c81;
import defpackage.co0;
import defpackage.dc0;
import defpackage.dk;
import defpackage.es0;
import defpackage.fq;
import defpackage.g70;
import defpackage.gh1;
import defpackage.gq;
import defpackage.hc;
import defpackage.hi0;
import defpackage.hu;
import defpackage.hu0;
import defpackage.i81;
import defpackage.ii0;
import defpackage.iu0;
import defpackage.iz0;
import defpackage.ke;
import defpackage.mg;
import defpackage.mo0;
import defpackage.mq;
import defpackage.na1;
import defpackage.nq;
import defpackage.o61;
import defpackage.oa1;
import defpackage.ob0;
import defpackage.p02;
import defpackage.p1;
import defpackage.q7;
import defpackage.qa1;
import defpackage.qb0;
import defpackage.qk;
import defpackage.qk1;
import defpackage.rb0;
import defpackage.rk;
import defpackage.sk0;
import defpackage.sn;
import defpackage.so1;
import defpackage.su0;
import defpackage.sw0;
import defpackage.tf1;
import defpackage.uq;
import defpackage.uu;
import defpackage.vn0;
import defpackage.vy0;
import defpackage.wg;
import defpackage.wn0;
import defpackage.wn1;
import defpackage.xv1;
import defpackage.zz1;
import es.uma.seguridad.appbase.MainActivity;
import es.uma.seguridad.appbase.datos.BaseDatos;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Proxy;
import java.security.MessageDigest;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends mq {
    public static final /* synthetic */ int E = 0;
    public boolean B;
    public boolean C;
    public final p1 z = new p1((Object) new qb0(this), (byte) 16);
    public final su0 A = new su0(this, true);
    public boolean D = true;

    public MainActivity() {
        final byte b = 1;
        ((c81) this.i.h).r("android:support:lifecycle", new fq(this, b));
        final byte b2 = 0;
        this.n.add(new hu(this) { // from class: pb0
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.hu
            public final void accept(Object obj) {
                byte b3 = b2;
                MainActivity mainActivity = this.b;
                switch (b3) {
                    case 0:
                        mainActivity.z.t();
                        break;
                    default:
                        mainActivity.z.t();
                        break;
                }
            }
        });
        this.p.add(new hu(this) { // from class: pb0
            public final /* synthetic */ MainActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.hu
            public final void accept(Object obj) {
                byte b3 = b;
                MainActivity mainActivity = this.b;
                switch (b3) {
                    case 0:
                        mainActivity.z.t();
                        break;
                    default:
                        mainActivity.z.t();
                        break;
                }
            }
        });
        gq gqVar = new gq(this, b);
        uu uuVar = this.g;
        uuVar.getClass();
        mq mqVar = uuVar.b;
        if (mqVar != null) {
            gqVar.a(mqVar);
        }
        uuVar.a.add(gqVar);
    }

    public static boolean k(dc0 dc0Var) {
        boolean zK = false;
        for (ob0 ob0Var : dc0Var.c.u()) {
            if (ob0Var != null) {
                qb0 qb0Var = ob0Var.z;
                if ((qb0Var == null ? null : qb0Var.J) != null) {
                    zK |= k(ob0Var.i());
                }
                if (ob0Var.S.h.compareTo(iu0.i) >= 0) {
                    ob0Var.S.g(iu0.h);
                    zK = true;
                }
            }
        }
        return zK;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x003f  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill")) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.B);
        printWriter.print(" mResumed=");
        printWriter.print(this.C);
        printWriter.print(" mStopped=");
        printWriter.print(this.D);
        if (getApplication() != null) {
            sk0.E(this).C(str3, printWriter);
        }
        ((qb0) this.z.g).I.v(str, fileDescriptor, printWriter, strArr);
    }

    public final void l(Bundle bundle) {
        super.onCreate(bundle);
        this.A.d(hu0.ON_CREATE);
        dc0 dc0Var = ((qb0) this.z.g).I;
        dc0Var.H = false;
        dc0Var.I = false;
        dc0Var.O.g = false;
        dc0Var.u(1);
    }

    @Override // defpackage.mq, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        this.z.t();
        super.onActivityResult(i, i2, intent);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0086  */
    @Override // defpackage.mq, defpackage.lq, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String string;
        Signature[] apkContentsSigners;
        l(bundle);
        byte b = 0;
        try {
            PackageManager packageManager = getPackageManager();
            String packageName = getPackageName();
            if (Build.VERSION.SDK_INT >= 28) {
                SigningInfo signingInfo = packageManager.getPackageInfo(packageName, 134217728).signingInfo;
                apkContentsSigners = signingInfo != null ? signingInfo.getApkContentsSigners() : null;
            } else {
                apkContentsSigners = packageManager.getPackageInfo(packageName, 64).signatures;
            }
            if (apkContentsSigners == null) {
                string = null;
            } else {
                Signature signature = apkContentsSigners.length == 0 ? null : apkContentsSigners[0];
                if (signature != null) {
                    byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(signature.toByteArray());
                    bArrDigest.getClass();
                    StringBuilder sb = new StringBuilder();
                    sb.append((CharSequence) "");
                    int i = 0;
                    for (byte b2 : bArrDigest) {
                        i++;
                        if (i > 1) {
                            sb.append((CharSequence) "");
                        }
                        sb.append((CharSequence) String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b2)}, 1)));
                    }
                    sb.append((CharSequence) "");
                    string = sb.toString();
                } else {
                    string = null;
                }
            }
        } catch (Exception e) {
            Log.w("RESILIENCIA", "Error al leer la firma: ".concat(e.getClass().getSimpleName()));
        }
        if (string == null) {
            Log.w("RESILIENCIA", "No se ha podido leer la firma del artefacto");
        } else if (string.equalsIgnoreCase("b02cb2d0969833fbd82aa61c7a0dd924b0b6d3e8c11afa6e5771dfef6c9455c0")) {
            Log.w("RESILIENCIA", "Firma correcta");
        } else {
            Log.w("RESILIENCIA", "FIRMA DISTINTA DE LA ESPERADA");
            Log.w("RESILIENCIA", "  esperada: b02cb2d0969833fbd82aa61c7a0dd924b0b6d3e8c11afa6e5771dfef6c9455c0");
            Log.w("RESILIENCIA", "  real:     ".concat(string));
        }
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        mg mgVar = new mg();
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("sesion", 0);
        sharedPreferences.getClass();
        mgVar.a = sharedPreferences;
        zz1 zz1VarA = vy0.a(sharedPreferences.contains("datos") ? xv1.h : xv1.f);
        mgVar.b = zz1VarA;
        mgVar.c = new qk1(zz1VarA);
        i81 i81Var = new i81(new es0((byte) 1));
        vn0 vn0Var = wn0.d;
        vn0Var.getClass();
        co0 co0Var = vn0Var.a;
        sn snVar = co0Var.b;
        sw0 sw0Var = vn0Var.b;
        co0 co0Var2 = new co0(true, snVar, co0Var.c);
        sw0Var.getClass();
        mo0 mo0Var = new mo0(co0Var2, sw0Var);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        hi0 hi0Var = new hi0();
        hi0Var.c(null, "https://192.168.1.40:8443/");
        ii0 ii0VarA = hi0Var.a();
        ArrayList arrayList3 = ii0VarA.f;
        if (!"".equals(arrayList3.get(arrayList3.size() - 1))) {
            throw new IllegalArgumentException("baseUrl must end in /: " + ii0VarA);
        }
        Pattern pattern = iz0.d;
        arrayList.add(new g70(qk.B("application/json"), new gh1((Object) mo0Var, (byte) 6)));
        q7 q7Var = tf1.a;
        wg wgVar = tf1.c;
        ArrayList arrayList4 = new ArrayList(arrayList2);
        List listC = wgVar.c(q7Var);
        arrayList4.addAll(listC);
        List listD = wgVar.d();
        ArrayList arrayList5 = new ArrayList(arrayList.size() + 1 + listD.size());
        arrayList5.add(new rk(b));
        arrayList5.addAll(arrayList);
        arrayList5.addAll(listD);
        List listUnmodifiableList = Collections.unmodifiableList(arrayList5);
        List listUnmodifiableList2 = Collections.unmodifiableList(arrayList4);
        listC.size();
        mg mgVar2 = new mg();
        mgVar2.a = new ConcurrentHashMap();
        mgVar2.b = i81Var;
        mgVar2.c = ii0VarA;
        mgVar2.d = listUnmodifiableList;
        mgVar2.e = listUnmodifiableList2;
        if (!hc.class.isInterface()) {
            dk.i("API declarations must be interfaces.");
            return;
        }
        ArrayDeque arrayDeque = new ArrayDeque(1);
        arrayDeque.add(hc.class);
        while (!arrayDeque.isEmpty()) {
            Class cls = (Class) arrayDeque.removeFirst();
            if (cls.getTypeParameters().length != 0) {
                StringBuilder sb2 = new StringBuilder("Type parameters are unsupported on ");
                sb2.append(cls.getName());
                if (cls != hc.class) {
                    sb2.append(" which is an interface of ");
                    sb2.append(hc.class.getName());
                }
                throw new IllegalArgumentException(sb2.toString());
            }
            Collections.addAll(arrayDeque, cls.getInterfaces());
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(hc.class.getClassLoader(), new Class[]{hc.class}, new wn1(mgVar2));
        objNewProxyInstance.getClass();
        hc hcVar = (hc) objNewProxyInstance;
        wg wgVar2 = BaseDatos.k;
        Context applicationContext2 = getApplicationContext();
        applicationContext2.getClass();
        BaseDatos baseDatos = BaseDatos.l;
        if (baseDatos == null) {
            synchronized (wgVar2) {
                try {
                    baseDatos = BaseDatos.l;
                    if (baseDatos == null) {
                        Context applicationContext3 = applicationContext2.getApplicationContext();
                        applicationContext3.getClass();
                        if (p02.O("appbase.db")) {
                            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
                        }
                        so1 so1VarA = new o61(applicationContext3).a();
                        BaseDatos.l = (BaseDatos) so1VarA;
                        baseDatos = (BaseDatos) so1VarA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        uq uqVar = new uq(-1761379149, true, new by0(new ke(hcVar, mgVar, baseDatos.k()), this, mgVar, b));
        ViewGroup.LayoutParams layoutParams = nq.a;
        View childAt = ((ViewGroup) getWindow().getDecorView().findViewById(android.R.id.content)).getChildAt(0);
        as asVar = childAt instanceof as ? (as) childAt : null;
        if (asVar != null) {
            asVar.setParentCompositionContext(null);
            asVar.setContent(uqVar);
            return;
        }
        as asVar2 = new as(this);
        asVar2.setParentCompositionContext(null);
        asVar2.setContent(uqVar);
        View decorView = getWindow().getDecorView();
        if (na1.f(decorView) == null) {
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        }
        if (qa1.j(decorView) == null) {
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
        }
        if (oa1.f(decorView) == null) {
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
        setContentView(asVar2, nq.a);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        rb0 rb0Var = (rb0) ((qb0) this.z.g).I.f.onCreateView(null, str, context, attributeSet);
        return rb0Var == null ? super.onCreateView(str, context, attributeSet) : rb0Var;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ((qb0) this.z.g).I.l();
        this.A.d(hu0.ON_DESTROY);
    }

    @Override // defpackage.mq, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((qb0) this.z.g).I.j();
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.C = false;
        ((qb0) this.z.g).I.u(5);
        this.A.d(hu0.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.A.d(hu0.ON_RESUME);
        dc0 dc0Var = ((qb0) this.z.g).I;
        dc0Var.H = false;
        dc0Var.I = false;
        dc0Var.O.g = false;
        dc0Var.u(7);
    }

    @Override // defpackage.mq, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.z.t();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final void onResume() {
        p1 p1Var = this.z;
        p1Var.t();
        super.onResume();
        this.C = true;
        ((qb0) p1Var.g).I.z(true);
    }

    @Override // android.app.Activity
    public final void onStart() {
        p1 p1Var = this.z;
        p1Var.t();
        qb0 qb0Var = (qb0) p1Var.g;
        super.onStart();
        this.D = false;
        if (!this.B) {
            this.B = true;
            dc0 dc0Var = qb0Var.I;
            dc0Var.H = false;
            dc0Var.I = false;
            dc0Var.O.g = false;
            dc0Var.u(4);
        }
        qb0Var.I.z(true);
        this.A.d(hu0.ON_START);
        dc0 dc0Var2 = qb0Var.I;
        dc0Var2.H = false;
        dc0Var2.I = false;
        dc0Var2.O.g = false;
        dc0Var2.u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.z.t();
    }

    @Override // android.app.Activity
    public final void onStop() {
        p1 p1Var;
        super.onStop();
        this.D = true;
        do {
            p1Var = this.z;
        } while (k(((qb0) p1Var.g).I));
        dc0 dc0Var = ((qb0) p1Var.g).I;
        dc0Var.I = true;
        dc0Var.O.g = true;
        dc0Var.u(4);
        this.A.d(hu0.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        rb0 rb0Var = (rb0) ((qb0) this.z.g).I.f.onCreateView(view, str, context, attributeSet);
        return rb0Var == null ? super.onCreateView(view, str, context, attributeSet) : rb0Var;
    }
}
