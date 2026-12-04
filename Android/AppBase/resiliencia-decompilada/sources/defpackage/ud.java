package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ud implements AdapterView.OnItemClickListener {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ud(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                wd wdVar = (wd) obj;
                zd zdVar = wdVar.K;
                zdVar.setSelection(i);
                if (zdVar.getOnItemClickListener() != null) {
                    zdVar.performItemClick(view, i, wdVar.H.getItemId(i));
                }
                wdVar.dismiss();
                break;
            default:
                ((SearchView) obj).m(i);
                break;
        }
    }
}
