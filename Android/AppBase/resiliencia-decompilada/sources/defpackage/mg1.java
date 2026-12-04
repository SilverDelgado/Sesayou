package defpackage;

import android.content.Context;
import android.os.LocaleList;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mg1 implements ig1 {
    public final iw a;
    public final Context b;
    public final xt1 c;
    public final ow0 d;
    public TextClassifier f;
    public final s31 e = new s31();
    public final jd1 g = u71.m(null);
    public final Object h = new Object();

    public mg1(iw iwVar, Context context, xt1 xt1Var, ow0 ow0Var) {
        this.a = iwVar;
        this.b = context;
        this.c = xt1Var;
        this.d = ow0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(CharSequence charSequence, long j, TextClassifier textClassifier, hv hvVar) throws Throwable {
        jg1 jg1Var;
        long j2;
        CharSequence charSequence2;
        TextClassifier textClassifier2;
        s31 s31Var;
        Object obj;
        Object obj2;
        TextClassification textClassificationClassifyText;
        s31 s31Var2;
        long j3;
        CharSequence charSequence3;
        if (hvVar instanceof jg1) {
            jg1Var = (jg1) hvVar;
            int i = jg1Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                jg1Var.o = i - Integer.MIN_VALUE;
            } else {
                jg1Var = new jg1(this, hvVar);
            }
        } else {
            jg1Var = new jg1(this, hvVar);
        }
        Object obj3 = jg1Var.m;
        int i2 = jg1Var.o;
        jd1 jd1Var = this.g;
        nc2 nc2Var = nc2.a;
        s31 s31Var3 = this.e;
        sw swVar = sw.f;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    j2 = jg1Var.l;
                    s31Var = jg1Var.k;
                    textClassifier2 = (TextClassifier) jg1Var.j;
                    charSequence2 = jg1Var.i;
                    oa1.s(obj3);
                } else {
                    if (i2 != 2) {
                        dk.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j3 = jg1Var.l;
                    s31 s31Var4 = jg1Var.k;
                    textClassificationClassifyText = (TextClassification) jg1Var.j;
                    charSequence3 = jg1Var.i;
                    oa1.s(obj3);
                    s31Var2 = s31Var4;
                }
                try {
                    jd1Var.setValue(new x32(charSequence3, j3, textClassificationClassifyText));
                    return nc2Var;
                } finally {
                    s31Var2.b(null);
                }
            }
            oa1.s(obj3);
            jg1Var.i = charSequence;
            jg1Var.j = textClassifier;
            jg1Var.k = s31Var3;
            j2 = j;
            jg1Var.l = j2;
            jg1Var.o = 1;
            if (s31Var3.d(jg1Var) == swVar) {
                return swVar;
            }
            charSequence2 = charSequence;
            textClassifier2 = textClassifier;
            s31Var = s31Var3;
            x32 x32Var = (x32) jd1Var.getValue();
            if (x32Var != null) {
                try {
                    if (d72.b(j2, x32Var.b) && sm.d(charSequence2, x32Var.a)) {
                        s31Var.b(null);
                        return nc2Var;
                    }
                    obj2 = null;
                } catch (Throwable th) {
                    th = th;
                    obj = null;
                    s31Var.b(obj);
                    throw th;
                }
            } else {
                obj2 = null;
            }
            s31Var.b(obj2);
            textClassificationClassifyText = textClassifier2.classifyText(new TextClassification.Request.Builder(charSequence2, d72.f(j2), d72.e(j2)).setDefaultLocales(b()).build());
            jg1Var.i = charSequence2;
            jg1Var.j = textClassificationClassifyText;
            jg1Var.k = s31Var3;
            jg1Var.l = j2;
            jg1Var.o = 2;
            if (s31Var3.d(jg1Var) == swVar) {
                return swVar;
            }
            s31Var2 = s31Var3;
            j3 = j2;
            charSequence3 = charSequence2;
            jd1Var.setValue(new x32(charSequence3, j3, textClassificationClassifyText));
            return nc2Var;
        } catch (Throwable th2) {
            th = th2;
            obj = null;
        }
    }

    public final LocaleList b() {
        ow0 ow0Var = this.d;
        if (ow0Var == null) {
            return new LocaleList(((nw0) xf1.a.j().f.get(0)).a);
        }
        ArrayList arrayList = new ArrayList(po.X(ow0Var, 10));
        Iterator it = ow0Var.f.iterator();
        while (it.hasNext()) {
            arrayList.add(((nw0) it.next()).a);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
    }
}
