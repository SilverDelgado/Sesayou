package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.autofill.AutofillId;
import android.view.inputmethod.InputMethodManager;
import android.widget.AbsSeekBar;
import android.widget.ImageView;
import es.uma.seguridad.appbase.MainActivity;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class sk0 implements lp1, ol, rl, jv, j50, r80, m12 {
    public static final int[] i = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public final /* synthetic */ byte f;
    public Object g;
    public Object h;

    public sk0(byte b) {
        this.f = b;
        switch (b) {
            case 27:
                this.g = new ee2(0);
                this.h = new ee2(0);
                break;
            case 28:
            default:
                this.g = new ArrayList();
                this.h = new ArrayList();
                break;
            case 29:
                this.g = new x21();
                this.h = new x21();
                break;
        }
    }

    public static sk0 E(pu0 pu0Var) {
        return new sk0(pu0Var, ((lf2) pu0Var).f());
    }

    public void A(ob0 ob0Var, boolean z) {
        ob0 ob0Var2 = ((dc0) this.g).y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.A(ob0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void B(ob0 ob0Var, boolean z) {
        ob0 ob0Var2 = ((dc0) this.g).y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.B(ob0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void C(String str, PrintWriter printWriter) {
        ez1 ez1Var = ((hw0) this.h).b;
        if (ez1Var.f() > 0) {
            printWriter.print(str);
            printWriter.println("Loaders:");
            if (ez1Var.f() <= 0) {
                return;
            }
            if (ez1Var.g(0) != null) {
                h81.m();
                return;
            }
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(ez1Var.c(0));
            printWriter.print(": ");
            throw null;
        }
    }

    public InputMethodManager D() {
        return (InputMethodManager) ((Lazy) this.h).getValue();
    }

    public cz0 F() {
        return (cz0) ((jd1) this.h).getValue();
    }

    public void G(AttributeSet attributeSet, int i2) {
        int resourceId;
        switch (this.f) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.g;
                ke keVarV = ke.v(absSeekBar.getContext(), attributeSet, i, i2);
                Drawable drawableL = keVarV.l(0);
                if (drawableL != null) {
                    if (drawableL instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableL;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i3 = 0; i3 < numberOfFrames; i3++) {
                            Drawable drawableN = N(animationDrawable.getFrame(i3), true);
                            drawableN.setLevel(10000);
                            animationDrawable2.addFrame(drawableN, animationDrawable.getDuration(i3));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableL = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableL);
                }
                Drawable drawableL2 = keVarV.l(1);
                if (drawableL2 != null) {
                    absSeekBar.setProgressDrawable(N(drawableL2, false));
                }
                keVarV.x();
                return;
            default:
                ImageView imageView = (ImageView) this.g;
                Context context = imageView.getContext();
                int[] iArr = kk1.f;
                ke keVarV2 = ke.v(context, attributeSet, iArr, i2);
                TypedArray typedArray = (TypedArray) keVarV2.g;
                we2.e(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) keVarV2.g, i2);
                try {
                    Drawable drawable = imageView.getDrawable();
                    if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = nd.a(imageView.getContext(), resourceId)) != null) {
                        imageView.setImageDrawable(drawable);
                    }
                    if (drawable != null) {
                        int i4 = c40.a;
                    }
                    if (typedArray.hasValue(2)) {
                        imageView.setImageTintList(keVarV2.i(2));
                    }
                    if (typedArray.hasValue(3)) {
                        imageView.setImageTintMode(c40.b(typedArray.getInt(3, -1), null));
                        break;
                    }
                    return;
                } finally {
                    keVarV2.x();
                }
        }
    }

    public void H() throws IOException {
        String str = (String) this.g;
        if (((FileChannel) this.h) != null) {
            return;
        }
        try {
            File file = new File(str);
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileChannel channel = new FileOutputStream(file).getChannel();
            this.h = channel;
            if (channel != null) {
                channel.lock();
            }
        } catch (Throwable th) {
            FileChannel fileChannel = (FileChannel) this.h;
            if (fileChannel != null) {
                fileChannel.close();
            }
            this.h = null;
            throw new IllegalStateException(hz1.m("Unable to lock file: '", str, "'."), th);
        }
    }

    public AutofillId I(long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            return le.c(e4.f(this.h), ((View) this.g).getAutofillId(), j);
        }
        return null;
    }

    public void J(o2 o2Var) {
        a4 a4Var = (a4) this.g;
        ((ActionMode.Callback) a4Var.f).onDestroyActionMode(a4Var.r(o2Var));
        cd cdVar = (cd) this.h;
        if (cdVar.s != null) {
            cdVar.j.getDecorView().removeCallbacks(cdVar.t);
        }
        if (cdVar.r != null) {
            pf2 pf2Var = cdVar.u;
            if (pf2Var != null) {
                pf2Var.b();
            }
            pf2 pf2VarA = we2.a(cdVar.r);
            pf2VarA.a(0.0f);
            cdVar.u = pf2VarA;
            pf2VarA.d(new wc(this, (byte) 2));
        }
        cdVar.q = null;
        ViewGroup viewGroup = cdVar.x;
        WeakHashMap weakHashMap = we2.a;
        viewGroup.requestApplyInsets();
    }

    public boolean K(o2 o2Var, Menu menu) {
        ViewGroup viewGroup = ((cd) this.h).x;
        WeakHashMap weakHashMap = we2.a;
        viewGroup.requestApplyInsets();
        a4 a4Var = (a4) this.g;
        ActionMode.Callback callback = (ActionMode.Callback) a4Var.f;
        t12 t12VarR = a4Var.r(o2Var);
        ax1 ax1Var = (ax1) a4Var.i;
        Menu d01Var = (Menu) ax1Var.get(menu);
        if (d01Var == null) {
            d01Var = new d01((Context) a4Var.g, (mz0) menu);
            ax1Var.put(menu, d01Var);
        }
        return callback.onPrepareActionMode(t12VarR, d01Var);
    }

    public void L(na0 na0Var) {
        q7 q7Var = (q7) this.h;
        gh1 gh1Var = (gh1) this.g;
        int i2 = na0Var.b;
        if (i2 == 0) {
            q7Var.execute(new i2(gh1Var, na0Var.a, (byte) 6, false));
        } else {
            q7Var.execute(new sl(gh1Var, i2));
        }
    }

    public void M() {
        if (((lj0) this.h) != null) {
            this.h = null;
            ((ao) this.g).I0(true);
        }
    }

    public Drawable N(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.h) == null) {
                this.h = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            int id = layerDrawable.getId(i2);
            drawableArr[i2] = N(layerDrawable.getDrawable(i2), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i3 = 0; i3 < numberOfLayers; i3++) {
            layerDrawable2.setId(i3, layerDrawable.getId(i3));
        }
        return layerDrawable2;
    }

    @Override // defpackage.j50
    public Object a() {
        return (sc2) this.g;
    }

    @Override // defpackage.rl
    public void b(ml mlVar, mn1 mn1Var) {
        ((zx) this.h).f.execute(new o9(this, (rl) this.g, mn1Var, (byte) 1));
    }

    @Override // defpackage.r80
    public Object c(s80 s80Var, gv gvVar) {
        Object objC = ((ym) this.g).c(new gb(new ul1(), s80Var, (il1) this.h, (byte) 1), gvVar);
        return objC == sw.f ? objC : nc2.a;
    }

    @Override // defpackage.lp1
    public kp1 d(String str) {
        FileChannel fileChannel;
        FileChannel fileChannel2;
        str.getClass();
        zy0 zy0Var = (zy0) this.h;
        if (!str.equals(":memory:")) {
            str = ((qx) zy0Var.c).a.getDatabasePath(str).getAbsolutePath();
            str.getClass();
        }
        boolean z = true;
        a70 a70Var = new a70(str, (zy0Var.a || zy0Var.b || str.equals(":memory:")) ? false : true);
        ReentrantLock reentrantLock = a70Var.a;
        reentrantLock.lock();
        sk0 sk0Var = a70Var.b;
        if (sk0Var != null) {
            try {
                sk0Var.H();
            } catch (Throwable th) {
                th = th;
                z = false;
            }
        }
        try {
            try {
                if (zy0Var.b) {
                    throw new IllegalStateException("Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?");
                }
                kp1 kp1VarD = ((lp1) this.g).d(str);
                if (zy0Var.a) {
                    zy0.a(kp1VarD);
                    if (((qx) zy0Var.c).f == ro1.g) {
                        rc1.g(kp1VarD, "PRAGMA synchronous = NORMAL");
                    } else {
                        rc1.g(kp1VarD, "PRAGMA synchronous = FULL");
                    }
                    ((uo1) zy0Var.d).d(kp1VarD);
                } else {
                    try {
                        zy0Var.b = true;
                        zy0Var.b(kp1VarD);
                        zy0Var.b = false;
                    } catch (Throwable th2) {
                        zy0Var.b = false;
                        throw th2;
                    }
                }
                if (sk0Var != null && (fileChannel2 = (FileChannel) sk0Var.h) != null) {
                    try {
                        fileChannel2.close();
                        sk0Var.h = null;
                    } catch (Throwable th3) {
                        sk0Var.h = null;
                        throw th3;
                    }
                }
                reentrantLock.unlock();
                return kp1VarD;
            } catch (Throwable th4) {
                if (sk0Var != null && (fileChannel = (FileChannel) sk0Var.h) != null) {
                    try {
                        fileChannel.close();
                    } finally {
                        sk0Var.h = null;
                    }
                }
                throw th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
        th = th5;
        try {
            if (z) {
                throw th;
            }
            throw new IllegalStateException("Unable to open database '" + str + "'. Was a proper path / name used in Room's database builder?", th);
        } catch (Throwable th6) {
            reentrantLock.unlock();
            throw th6;
        }
    }

    @Override // defpackage.rl
    public void e(ml mlVar, Throwable th) {
        ((zx) this.h).f.execute(new o9(this, (rl) this.g, th, (byte) 2));
    }

    @Override // defpackage.m12
    public void f(l12 l12Var) {
        m21 m21Var = (m21) this.h;
        m21Var.a();
        r21 r21Var = (r21) l12Var.g;
        Object[] objArr = r21Var.b;
        long[] jArr = r21Var.c;
        int i2 = r21Var.e;
        while (i2 != Integer.MAX_VALUE) {
            int i3 = (int) ((jArr[i2] >> 31) & 2147483647L);
            Object obj = objArr[i2];
            Object objB = ((gs0) this.g).b(obj);
            int iD = m21Var.d(objB);
            int i4 = iD >= 0 ? m21Var.c[iD] : 0;
            if (i4 == 7) {
                l12Var.remove(obj);
            } else {
                m21Var.g(i4 + 1, objB);
            }
            i2 = i3;
        }
    }

    @Override // defpackage.jv
    public Object g(Object obj) throws IllegalAccessException, IOException, InvocationTargetException {
        Charset charsetA;
        on1 on1Var = (on1) obj;
        on1Var.getClass();
        gh1 gh1Var = (gh1) this.h;
        KSerializer kSerializer = (KSerializer) this.g;
        mk mkVarK = on1Var.k();
        try {
            iz0 iz0VarD = on1Var.d();
            if (iz0VarD == null || (charsetA = iz0VarD.a(in.a)) == null) {
                charsetA = in.a;
            }
            String strS = mkVarK.S(cd2.n(mkVarK, charsetA));
            mkVarK.close();
            mo0 mo0Var = (mo0) gh1Var.g;
            mo0Var.getClass();
            strS.getClass();
            oc ocVar = new oc(strS, mo0Var.a);
            Object objL = new j02(mo0Var, vi2.OBJ, ocVar, kSerializer.getDescriptor()).l(kSerializer);
            if (ocVar.f() == 10) {
                return objL;
            }
            oc.m(ocVar, "Expected EOF after parsing, but had " + ((String) ocVar.g).charAt(ocVar.b - 1) + " instead", 0, null, 6);
            throw null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                np0.l(mkVarK, th);
                throw th2;
            }
        }
    }

    @Override // defpackage.ol
    public Type h() {
        return (Type) this.g;
    }

    @Override // defpackage.ol
    public Object i(g81 g81Var) {
        Executor executor = (Executor) this.h;
        return executor == null ? g81Var : new zx(executor, g81Var);
    }

    @Override // defpackage.j50
    public boolean j(CharSequence charSequence, int i2, int i3, eb2 eb2Var) {
        if ((eb2Var.c & 4) > 0) {
            return true;
        }
        if (((sc2) this.g) == null) {
            this.g = new sc2(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((wg) this.h).getClass();
        ((sc2) this.g).setSpan(new fb2(eb2Var), i2, i3, 33);
        return true;
    }

    @Override // defpackage.m12
    public boolean k(Object obj, Object obj2) {
        gs0 gs0Var = (gs0) this.g;
        return sm.d(gs0Var.b(obj), gs0Var.b(obj2));
    }

    public boolean l(long j) {
        Object obj;
        ArrayList arrayList = (ArrayList) ((c81) this.h).g;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            if (ab1.h(((hh1) obj).a, j)) {
                break;
            }
            i2++;
        }
        hh1 hh1Var = (hh1) obj;
        if (hh1Var != null) {
            return hh1Var.h;
        }
        return false;
    }

    @Override // defpackage.lp1
    public boolean m() {
        return ((lp1) this.g).m();
    }

    public i62 n(List list) {
        r40 r40Var;
        Exception e;
        try {
            int size = list.size();
            int i2 = 0;
            r40Var = null;
            while (i2 < size) {
                try {
                    r40 r40Var2 = (r40) list.get(i2);
                    try {
                        r40Var2.a((s40) this.h);
                        i2++;
                        r40Var = r40Var2;
                    } catch (Exception e2) {
                        e = e2;
                        r40Var = r40Var2;
                        StringBuilder sb = new StringBuilder();
                        StringBuilder sb2 = new StringBuilder("Error while applying EditCommand batch to buffer (length=");
                        sb2.append(((s40) this.h).a.c());
                        sb2.append(", composition=");
                        sb2.append(((s40) this.h).c());
                        sb2.append(", selection=");
                        s40 s40Var = (s40) this.h;
                        sb2.append((Object) d72.h(qa1.c(s40Var.b, s40Var.c)));
                        sb2.append("):");
                        sb.append(sb2.toString());
                        sb.append('\n');
                        oo.k0(list, sb, new q(r40Var, this, (byte) 10), 60);
                        throw new RuntimeException(sb.toString(), e);
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            s40 s40Var2 = (s40) this.h;
            s40Var2.getClass();
            xb xbVar = new xb(s40Var2.a.toString());
            s40 s40Var3 = (s40) this.h;
            long jC = qa1.c(s40Var3.b, s40Var3.c);
            d72 d72Var = d72.g(((i62) this.g).b) ? null : new d72(jC);
            i62 i62Var = new i62(xbVar, d72Var != null ? d72Var.a : qa1.c(d72.e(jC), d72.f(jC)), ((s40) this.h).c());
            this.g = i62Var;
            return i62Var;
        } catch (Exception e4) {
            r40Var = null;
            e = e4;
        }
    }

    public void o() {
        nt ntVar;
        ImageView imageView = (ImageView) this.g;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            int i2 = c40.a;
        }
        if (drawable == null || (ntVar = (nt) this.h) == null) {
            return;
        }
        int[] drawableState = imageView.getDrawableState();
        PorterDuff.Mode mode = fd.b;
        jn1.i(drawable, ntVar, drawableState);
    }

    public void p(ob0 ob0Var, boolean z) {
        ob0 ob0Var2 = ((dc0) this.g).y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.p(ob0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void q(ob0 ob0Var, boolean z) {
        dc0 dc0Var = (dc0) this.g;
        MainActivity mainActivity = dc0Var.w.G;
        ob0 ob0Var2 = dc0Var.y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.q(ob0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void r(ob0 ob0Var, boolean z) {
        ob0 ob0Var2 = ((dc0) this.g).y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.r(ob0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void s(ob0 ob0Var, boolean z) {
        ob0 ob0Var2 = ((dc0) this.g).y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.s(ob0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void t(ob0 ob0Var, boolean z) {
        ob0 ob0Var2 = ((dc0) this.g).y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.t(ob0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public String toString() {
        int iLastIndexOf;
        switch (this.f) {
            case 3:
                return "AnimationResult(endReason=" + ((kb) this.h) + ", endState=" + ((nb) this.g) + ')';
            case 26:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                pu0 pu0Var = (pu0) this.g;
                String simpleName = pu0Var.getClass().getSimpleName();
                if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = pu0Var.getClass().getName()).lastIndexOf(46)) > 0) {
                    simpleName = simpleName.substring(iLastIndexOf + 1);
                }
                sb.append(simpleName);
                sb.append('{');
                sb.append(Integer.toHexString(System.identityHashCode(pu0Var)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(ob0 ob0Var, boolean z) {
        ob0 ob0Var2 = ((dc0) this.g).y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.u(ob0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void v(ob0 ob0Var, boolean z) {
        dc0 dc0Var = (dc0) this.g;
        MainActivity mainActivity = dc0Var.w.G;
        ob0 ob0Var2 = dc0Var.y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.v(ob0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void w(ob0 ob0Var, boolean z) {
        ob0 ob0Var2 = ((dc0) this.g).y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.w(ob0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void x(ob0 ob0Var, boolean z) {
        ob0 ob0Var2 = ((dc0) this.g).y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.x(ob0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void y(ob0 ob0Var, Bundle bundle, boolean z) {
        ob0 ob0Var2 = ((dc0) this.g).y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.y(ob0Var, bundle, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public void z(ob0 ob0Var, boolean z) {
        ob0 ob0Var2 = ((dc0) this.g).y;
        if (ob0Var2 != null) {
            ob0Var2.l().o.z(ob0Var, true);
        }
        Iterator it = ((CopyOnWriteArrayList) this.h).iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                h81.m();
            } else {
                if (!z) {
                    throw null;
                }
                throw null;
            }
        }
    }

    public /* synthetic */ sk0(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    public /* synthetic */ sk0(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }

    public /* synthetic */ sk0(Object obj, Object obj2, byte b, boolean z) {
        this.f = b;
        this.h = obj;
        this.g = obj2;
    }

    public sk0(dc0 dc0Var) {
        this.f = (byte) 20;
        this.g = dc0Var;
        this.h = new CopyOnWriteArrayList();
    }

    public sk0(dr0 dr0Var, cz0 cz0Var) {
        this.f = (byte) 22;
        this.g = dr0Var;
        this.h = u71.m(cz0Var);
    }

    public sk0(String str) {
        this.f = (byte) 17;
        this.g = str.concat(".lck");
    }

    public sk0(pu0 pu0Var, kf2 kf2Var) {
        this.f = (byte) 26;
        this.g = pu0Var;
        kf2Var.getClass();
        ww wwVar = ww.b;
        wwVar.getClass();
        a4 a4Var = new a4(kf2Var, hw0.c, wwVar);
        tn tnVarA = bm1.a(hw0.class);
        String strB = tnVarA.b();
        if (strB != null) {
            this.h = (hw0) a4Var.w(tnVarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strB));
        } else {
            dk.i("Local and anonymous classes can not be ViewModels");
            throw null;
        }
    }

    public sk0(View view) {
        this.f = (byte) 0;
        this.g = view;
        this.h = to1.F(rt0.g, new v8((Object) this, (byte) 12));
    }

    public sk0(zy0 zy0Var, lp1 lp1Var) {
        this.f = (byte) 8;
        lp1Var.getClass();
        this.h = zy0Var;
        this.g = lp1Var;
    }

    public /* synthetic */ sk0(byte b, boolean z) {
        this.f = b;
    }

    public sk0(ei eiVar) {
        this.f = (byte) 7;
        this.h = eiVar;
    }

    public sk0(gs0 gs0Var) {
        this.f = (byte) 23;
        this.g = gs0Var;
        m21 m21Var = m71.a;
        this.h = new m21();
    }
}
