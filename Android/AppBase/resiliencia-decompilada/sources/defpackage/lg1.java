package defpackage;

import android.os.Build;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextClassifier;
import android.view.textclassifier.TextSelection;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lg1 extends m22 implements od0 {
    public s31 j;
    public mg1 k;
    public CharSequence l;
    public long m;
    public byte n;
    public /* synthetic */ Object o;
    public final /* synthetic */ CharSequence p;
    public final /* synthetic */ long q;
    public final /* synthetic */ mg1 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lg1(long j, gv gvVar, mg1 mg1Var, CharSequence charSequence) {
        super(2, gvVar);
        this.p = charSequence;
        this.q = j;
        this.r = mg1Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((lg1) p((gv) obj2, (TextClassifier) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        lg1 lg1Var = new lg1(this.q, gvVar, this.r, this.p);
        lg1Var.o = obj;
        return lg1Var;
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        long j;
        mg1 mg1Var;
        TextSelection textSelection;
        CharSequence charSequence;
        s31 s31Var;
        byte b = this.n;
        if (b == 0) {
            oa1.s(obj);
            TextClassifier textClassifier = (TextClassifier) this.o;
            long j2 = this.q;
            int iF = d72.f(j2);
            int iE = d72.e(j2);
            CharSequence charSequence2 = this.p;
            TextSelection.Request.Builder builder = new TextSelection.Request.Builder(charSequence2, iF, iE);
            mg1 mg1Var2 = this.r;
            TextSelection.Request.Builder defaultLocales = builder.setDefaultLocales(mg1Var2.b());
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                defaultLocales.setIncludeTextClassification(true);
            }
            TextSelection textSelectionSuggestSelection = textClassifier.suggestSelection(defaultLocales.build());
            long jC = qa1.c(textSelectionSuggestSelection.getSelectionStartIndex(), textSelectionSuggestSelection.getSelectionEndIndex());
            sw swVar = sw.f;
            if (i < 31 || textSelectionSuggestSelection.getTextClassification() == null) {
                this.m = jC;
                this.n = (byte) 2;
                if (this.r.a(this.p, jC, textClassifier, this) != swVar) {
                    j = jC;
                }
            } else {
                s31 s31Var2 = mg1Var2.e;
                this.o = textSelectionSuggestSelection;
                this.j = s31Var2;
                this.k = mg1Var2;
                this.l = charSequence2;
                this.m = jC;
                this.n = (byte) 1;
                if (s31Var2.d(this) != swVar) {
                    mg1Var = mg1Var2;
                    textSelection = textSelectionSuggestSelection;
                    charSequence = charSequence2;
                    s31Var = s31Var2;
                    j = jC;
                    TextClassification textClassification = textSelection.getTextClassification();
                    textClassification.getClass();
                    mg1Var.g.setValue(new x32(charSequence, j, textClassification));
                }
            }
            return swVar;
        }
        if (b == 1) {
            j = this.m;
            charSequence = this.l;
            mg1Var = this.k;
            s31Var = this.j;
            textSelection = (TextSelection) this.o;
            oa1.s(obj);
            try {
                TextClassification textClassification2 = textSelection.getTextClassification();
                textClassification2.getClass();
                mg1Var.g.setValue(new x32(charSequence, j, textClassification2));
            } finally {
                s31Var.b(null);
            }
        } else {
            if (b != 2) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.m;
            oa1.s(obj);
        }
        return new d72(j);
    }
}
