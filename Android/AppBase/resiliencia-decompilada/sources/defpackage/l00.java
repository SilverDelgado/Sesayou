package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l00 extends RuntimeException {
    public final vr f;

    public l00(vr vrVar) {
        this.f = vrVar;
        if (vrVar.b) {
            return;
        }
        int[] iArr = {201, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = vrVar.a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            xr xrVar = (xr) list.get(i);
            if (!kf.X(iArr, xrVar.a)) {
                if (xrVar.a == 100) {
                    int i3 = i + 2;
                    if (i3 < size && ((xr) list.get(i3)).a == 1000) {
                        break;
                    } else {
                        to.c0(arrayList);
                    }
                } else {
                    arrayList.add(xrVar);
                }
            }
            i = i2;
        }
        int size2 = arrayList.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            stackTraceElementArr[i4] = new StackTraceElement("$$compose", "m$" + ((xr) arrayList.get(i4)).a, "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        vr vrVar = this.f;
        if (!vrVar.b) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        sv0 sv0VarQ = d91.q();
        List list = vrVar.a;
        list.getClass();
        ao1 ao1Var = new ao1(list);
        int iA = ao1Var.a();
        for (int i = 0; i < iA; i++) {
            ((xr) ao1Var.get(i)).getClass();
        }
        sv0 sv0VarM = d91.m(sv0VarQ);
        sv0VarM.getClass();
        ao1 ao1Var2 = new ao1(sv0VarM);
        int iA2 = ao1Var2.a();
        for (int i2 = 0; i2 < iA2; i2++) {
            String str = (String) ao1Var2.get(i2);
            sb.append("\tat ");
            sb.append(str);
            sb.append('\n');
        }
        return sb.toString();
    }
}
