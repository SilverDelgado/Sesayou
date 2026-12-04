package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import es.uma.seguridad.appbase.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vv0 extends BaseAdapter {
    public int f = -1;
    public final /* synthetic */ wv0 g;

    public vv0(wv0 wv0Var) {
        this.g = wv0Var;
        a();
    }

    public final void a() {
        mz0 mz0Var = this.g.h;
        pz0 pz0Var = mz0Var.v;
        if (pz0Var != null) {
            mz0Var.i();
            ArrayList arrayList = mz0Var.j;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((pz0) arrayList.get(i)) == pz0Var) {
                    this.f = i;
                    return;
                }
            }
        }
        this.f = -1;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final pz0 getItem(int i) {
        mz0 mz0Var = this.g.h;
        mz0Var.i();
        ArrayList arrayList = mz0Var.j;
        int i2 = this.f;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (pz0) arrayList.get(i);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        mz0 mz0Var = this.g.h;
        mz0Var.i();
        int size = mz0Var.j.size();
        return this.f < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.g.g.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((b01) view).a(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        a();
        super.notifyDataSetChanged();
    }
}
