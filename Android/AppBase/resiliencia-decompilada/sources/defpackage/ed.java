package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import es.uma.seguridad.appbase.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ed {
    public final /* synthetic */ byte a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public ed() {
        this.a = (byte) 0;
        this.b = new int[]{R.drawable.abc_textfield_search_default_mtrl_alpha, R.drawable.abc_textfield_default_mtrl_alpha, R.drawable.abc_ab_share_pack_mtrl_alpha};
        this.c = new int[]{R.drawable.abc_ic_commit_search_api_mtrl_alpha, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
        this.d = new int[]{R.drawable.abc_textfield_activated_mtrl_alpha, R.drawable.abc_textfield_search_activated_mtrl_alpha, R.drawable.abc_cab_background_top_mtrl_alpha, R.drawable.abc_text_cursor_material, R.drawable.abc_text_select_handle_left_mtrl_dark, R.drawable.abc_text_select_handle_middle_mtrl_dark, R.drawable.abc_text_select_handle_right_mtrl_dark, R.drawable.abc_text_select_handle_left_mtrl_light, R.drawable.abc_text_select_handle_middle_mtrl_light, R.drawable.abc_text_select_handle_right_mtrl_light};
        this.e = new int[]{R.drawable.abc_popup_background_mtrl_mult, R.drawable.abc_cab_background_internal_bg, R.drawable.abc_menu_hardkey_panel_mtrl_mult};
        this.f = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
        this.g = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
    }

    public static boolean a(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList b(Context context, int i) {
        int iC = s72.c(context, R.attr.colorControlHighlight);
        int iB = s72.b(context, R.attr.colorButtonNormal);
        int[] iArr = s72.b;
        int[] iArr2 = s72.d;
        int iB2 = ip.b(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, s72.c, s72.f}, new int[]{iB, iB2, ip.b(iC, i), i});
    }

    public static void e(Drawable drawable, int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterF;
        if (c40.a(drawable)) {
            drawable = drawable.mutate();
        }
        if (mode == null) {
            mode = fd.b;
        }
        PorterDuff.Mode mode2 = fd.b;
        synchronized (fd.class) {
            porterDuffColorFilterF = jn1.f(i, mode);
        }
        drawable.setColorFilter(porterDuffColorFilterF);
    }

    public ColorStateList c(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            int i2 = nd.a;
            return context.getColorStateList(R.color.abc_tint_edittext);
        }
        if (i == R.drawable.abc_switch_track_mtrl_alpha) {
            int i3 = nd.a;
            return context.getColorStateList(R.color.abc_tint_switch_track);
        }
        if (i == R.drawable.abc_switch_thumb_material) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListD = s72.d(context, R.attr.colorSwitchThumbNormal);
            if (colorStateListD == null || !colorStateListD.isStateful()) {
                iArr[0] = s72.b;
                iArr2[0] = s72.b(context, R.attr.colorSwitchThumbNormal);
                iArr[1] = s72.e;
                iArr2[1] = s72.c(context, R.attr.colorControlActivated);
                iArr[2] = s72.f;
                iArr2[2] = s72.c(context, R.attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = s72.b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
                iArr[1] = s72.e;
                iArr2[1] = s72.c(context, R.attr.colorControlActivated);
                iArr[2] = s72.f;
                iArr2[2] = colorStateListD.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }
        if (i == R.drawable.abc_btn_default_mtrl_shape) {
            return b(context, s72.c(context, R.attr.colorButtonNormal));
        }
        if (i == R.drawable.abc_btn_borderless_material) {
            return b(context, 0);
        }
        if (i == R.drawable.abc_btn_colored_material) {
            return b(context, s72.c(context, R.attr.colorAccent));
        }
        if (i == R.drawable.abc_spinner_mtrl_am_alpha || i == R.drawable.abc_spinner_textfield_background_material) {
            int i4 = nd.a;
            return context.getColorStateList(R.color.abc_tint_spinner);
        }
        if (a((int[]) this.c, i)) {
            return s72.d(context, R.attr.colorControlNormal);
        }
        if (a((int[]) this.f, i)) {
            int i5 = nd.a;
            return context.getColorStateList(R.color.abc_tint_default);
        }
        if (a((int[]) this.g, i)) {
            int i6 = nd.a;
            return context.getColorStateList(R.color.abc_tint_btn_checkable);
        }
        if (i != R.drawable.abc_seekbar_thumb_material) {
            return null;
        }
        int i7 = nd.a;
        return context.getColorStateList(R.color.abc_tint_seek_thumb);
    }

    public mg d() {
        mg mgVar = new mg();
        mgVar.e = new LinkedHashMap();
        mgVar.a = (ii0) this.b;
        mgVar.b = (String) this.c;
        mgVar.d = (xm1) this.e;
        Map map = (Map) this.f;
        mgVar.e = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        mgVar.c = ((gg0) this.d).c();
        return mgVar;
    }

    public String toString() {
        switch (this.a) {
            case 2:
                Map map = (Map) this.f;
                StringBuilder sb = new StringBuilder("Request{method=");
                sb.append((String) this.c);
                sb.append(", url=");
                sb.append((ii0) this.b);
                gg0 gg0Var = (gg0) this.d;
                if (gg0Var.size() != 0) {
                    sb.append(", headers=[");
                    Iterator it = gg0Var.iterator();
                    int i = 0;
                    while (true) {
                        z zVar = (z) it;
                        if (zVar.hasNext()) {
                            Object next = zVar.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                d91.T();
                                throw null;
                            }
                            ic1 ic1Var = (ic1) next;
                            String str = (String) ic1Var.f;
                            String str2 = (String) ic1Var.g;
                            if (i > 0) {
                                sb.append(", ");
                            }
                            sb.append(str);
                            sb.append(':');
                            sb.append(str2);
                            i = i2;
                        } else {
                            sb.append(']');
                        }
                    }
                }
                if (!map.isEmpty()) {
                    sb.append(", tags=");
                    sb.append(map);
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public ed(ii0 ii0Var, String str, gg0 gg0Var, xm1 xm1Var, Map map) {
        this.a = (byte) 2;
        ii0Var.getClass();
        str.getClass();
        this.b = ii0Var;
        this.c = str;
        this.d = gg0Var;
        this.e = xm1Var;
        this.f = map;
    }

    public ed(s32 s32Var) {
        this.a = (byte) 1;
        s32Var.getClass();
        this.b = s32Var;
        this.g = lh0.a;
    }
}
