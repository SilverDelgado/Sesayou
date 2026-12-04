package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xv0 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ xv0(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        e40 e40Var;
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                if (i != -1 && (e40Var = ((bw0) obj).h) != null) {
                    e40Var.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) obj).n(i);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        byte b = this.f;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }
}
