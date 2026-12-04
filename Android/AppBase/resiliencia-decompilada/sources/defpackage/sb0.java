package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import es.uma.seguridad.appbase.MainActivity;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class sb0 implements LayoutInflater.Factory2 {
    public final dc0 f;

    public sb0(dc0 dc0Var) {
        this.f = dc0Var;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        jc0 jc0VarG;
        boolean zEquals = rb0.class.getName().equals(str);
        dc0 dc0Var = this.f;
        if (zEquals) {
            return new rb0(context, attributeSet, dc0Var);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jk1.a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = ob0.class.isAssignableFrom(xb0.b(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    ob0 ob0VarB = resourceId != -1 ? dc0Var.B(resourceId) : null;
                    if (ob0VarB == null && string != null) {
                        ob0VarB = dc0Var.C(string);
                    }
                    if (ob0VarB == null && id != -1) {
                        ob0VarB = dc0Var.B(id);
                    }
                    if (ob0VarB == null) {
                        xb0 xb0VarG = dc0Var.G();
                        context.getClassLoader();
                        ob0VarB = xb0VarG.a(attributeValue);
                        ob0VarB.s = true;
                        ob0VarB.C = resourceId != 0 ? resourceId : id;
                        ob0VarB.D = id;
                        ob0VarB.E = string;
                        ob0VarB.t = true;
                        ob0VarB.y = dc0Var;
                        qb0 qb0Var = dc0Var.w;
                        ob0VarB.z = qb0Var;
                        MainActivity mainActivity = qb0Var.G;
                        ob0VarB.J = true;
                        if ((qb0Var == null ? null : qb0Var.F) != null) {
                            ob0VarB.J = true;
                        }
                        jc0VarG = dc0Var.a(ob0VarB);
                        if (dc0.J(2)) {
                            Log.v("FragmentManager", "Fragment " + ob0VarB + " has been inflated via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    } else {
                        if (ob0VarB.t) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        ob0VarB.t = true;
                        ob0VarB.y = dc0Var;
                        qb0 qb0Var2 = dc0Var.w;
                        ob0VarB.z = qb0Var2;
                        MainActivity mainActivity2 = qb0Var2.G;
                        ob0VarB.J = true;
                        if ((qb0Var2 == null ? null : qb0Var2.F) != null) {
                            ob0VarB.J = true;
                        }
                        jc0VarG = dc0Var.g(ob0VarB);
                        if (dc0.J(2)) {
                            Log.v("FragmentManager", "Retained Fragment " + ob0VarB + " has been re-attached via the <fragment> tag: id=0x" + Integer.toHexString(resourceId));
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    kc0 kc0Var = lc0.a;
                    lc0.b(new hc0(ob0VarB, "Attempting to use <fragment> tag to add fragment " + ob0VarB + " to container " + viewGroup));
                    lc0.a(ob0VarB).getClass();
                    ob0VarB.K = viewGroup;
                    jc0VarG.j();
                    jc0VarG.i();
                    dk.t(hz1.m("Fragment ", attributeValue, " did not create a view."));
                    return null;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
