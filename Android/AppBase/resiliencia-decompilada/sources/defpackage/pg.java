package defpackage;

import android.util.Log;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pg implements ac0 {
    public final ArrayList a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public String h;
    public int i;
    public CharSequence j;
    public int k;
    public CharSequence l;
    public ArrayList m;
    public ArrayList n;
    public boolean o;
    public ArrayList p;
    public final dc0 q;
    public boolean r;
    public int s;

    public pg(dc0 dc0Var) {
        dc0Var.G();
        qb0 qb0Var = dc0Var.w;
        if (qb0Var != null) {
            qb0Var.G.getClassLoader();
        }
        this.a = new ArrayList();
        this.o = false;
        this.s = -1;
        this.q = dc0Var;
    }

    @Override // defpackage.ac0
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (dc0.J(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        this.q.d.add(this);
        return true;
    }

    public final void b(mc0 mc0Var) {
        this.a.add(mc0Var);
        mc0Var.d = this.b;
        mc0Var.e = this.c;
        mc0Var.f = this.d;
        mc0Var.g = this.e;
    }

    public final void c(int i) {
        if (this.g) {
            if (dc0.J(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                mc0 mc0Var = (mc0) arrayList.get(i2);
                ob0 ob0Var = mc0Var.b;
                if (ob0Var != null) {
                    ob0Var.x += i;
                    if (dc0.J(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + mc0Var.b + " to " + mc0Var.b.x);
                    }
                }
            }
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        int size = arrayList.size() - 1;
        while (size >= 0) {
            mc0 mc0Var = (mc0) arrayList.get(size);
            if (mc0Var.c) {
                if (mc0Var.a == 8) {
                    mc0Var.c = false;
                    arrayList.remove(size - 1);
                    size--;
                } else {
                    int i = mc0Var.b.D;
                    mc0Var.a = 2;
                    mc0Var.c = false;
                    for (int i2 = size - 1; i2 >= 0; i2--) {
                        mc0 mc0Var2 = (mc0) arrayList.get(i2);
                        if (mc0Var2.c && mc0Var2.b.D == i) {
                            arrayList.remove(i2);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    public final int e(boolean z, boolean z2) {
        if (this.r) {
            dk.t("commit already called");
            return 0;
        }
        if (dc0.J(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new xw0());
            g("  ", printWriter, true);
            printWriter.close();
        }
        this.r = true;
        boolean z3 = this.g;
        dc0 dc0Var = this.q;
        if (z3) {
            this.s = dc0Var.k.getAndIncrement();
        } else {
            this.s = -1;
        }
        if (z2) {
            dc0Var.x(this, z);
        }
        return this.s;
    }

    public final void f(int i, ob0 ob0Var, String str) {
        String str2 = ob0Var.Q;
        if (str2 != null) {
            lc0.c(ob0Var, str2);
        }
        Class<?> cls = ob0Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = ob0Var.E;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(ob0Var);
                String str4 = ob0Var.E;
                sb.append(": was ");
                sb.append(str4);
                sb.append(" now ");
                sb.append(str);
                throw new IllegalStateException(sb.toString());
            }
            ob0Var.E = str;
        }
        if (i != 0) {
            if (i == -1) {
                dk.l("Can't add fragment ", ob0Var, " with tag ", str, " to container view with no id");
                return;
            }
            int i2 = ob0Var.C;
            if (i2 != 0 && i2 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(ob0Var);
                int i3 = ob0Var.C;
                sb2.append(": was ");
                sb2.append(i3);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            ob0Var.C = i;
            ob0Var.D = i;
        }
        b(new mc0(1, ob0Var));
        ob0Var.y = this.q;
    }

    public final void g(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.r);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.e));
            }
            if (this.i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        ArrayList arrayList = this.a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            mc0 mc0Var = (mc0) arrayList.get(i);
            switch (mc0Var.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case EstadoUi.Error.$stable /* 8 */:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + mc0Var.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(mc0Var.b);
            if (z) {
                if (mc0Var.d != 0 || mc0Var.e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(mc0Var.d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(mc0Var.e));
                }
                if (mc0Var.f != 0 || mc0Var.g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(mc0Var.f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(mc0Var.g));
                }
            }
        }
    }

    public final void h(ob0 ob0Var) {
        dc0 dc0Var = ob0Var.y;
        if (dc0Var == null || dc0Var == this.q) {
            b(new mc0(3, ob0Var));
            return;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + ob0Var.toString() + " is already attached to a FragmentManager.");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.s >= 0) {
            sb.append(" #");
            sb.append(this.s);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }
}
