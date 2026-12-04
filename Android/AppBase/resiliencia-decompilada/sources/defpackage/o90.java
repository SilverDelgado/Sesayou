package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o90 {
    public static final o90 b = new o90();
    public static final o90 c = new o90();
    public static final o90 d = new o90();
    public final f31 a = new f31(new q90[16]);

    public static void a(o90 o90Var) {
        o90Var.getClass();
        if (o90Var == b) {
            dk.t("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        if (o90Var == c) {
            dk.t("\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n");
            return;
        }
        f31 f31Var = o90Var.a;
        int i = f31Var.h;
        if (i == 0) {
            System.out.println((Object) "FocusRelatedWarning: \n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n");
            return;
        }
        Object[] objArr = f31Var.f;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = (q90) objArr[i2];
            if (!((o01) obj).f.s) {
                kk0.b("visitChildren called on an unattached node");
            }
            f31 f31Var2 = new f31(new o01[16]);
            o01 o01Var = ((o01) obj).f;
            o01 o01Var2 = o01Var.k;
            if (o01Var2 == null) {
                to1.i(f31Var2, o01Var);
            } else {
                f31Var2.b(o01Var2);
            }
            while (true) {
                int i3 = f31Var2.h;
                if (i3 == 0) {
                    break;
                }
                o01 o01VarM = (o01) f31Var2.k(i3 - 1);
                if ((o01VarM.i & 1024) == 0) {
                    to1.i(f31Var2, o01VarM);
                } else {
                    while (o01VarM != null) {
                        if ((o01VarM.h & 1024) != 0) {
                            f31 f31Var3 = null;
                            while (o01VarM != null) {
                                if (o01VarM instanceof t90) {
                                    if (((t90) o01VarM).L0(7)) {
                                        break;
                                    }
                                } else if ((o01VarM.h & 1024) != 0 && (o01VarM instanceof oz)) {
                                    int i4 = 0;
                                    for (o01 o01Var3 = ((oz) o01VarM).u; o01Var3 != null; o01Var3 = o01Var3.k) {
                                        if ((o01Var3.h & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                o01VarM = o01Var3;
                                            } else {
                                                if (f31Var3 == null) {
                                                    f31Var3 = new f31(new o01[16]);
                                                }
                                                if (o01VarM != null) {
                                                    f31Var3.b(o01VarM);
                                                    o01VarM = null;
                                                }
                                                f31Var3.b(o01Var3);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                o01VarM = to1.M(f31Var3);
                            }
                            break;
                        }
                        o01VarM = o01VarM.k;
                    }
                }
            }
        }
    }
}
