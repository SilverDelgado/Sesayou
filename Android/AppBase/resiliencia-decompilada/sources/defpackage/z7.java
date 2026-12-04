package defpackage;

import android.text.Layout;
import android.text.TextPaint;
import java.text.BreakIterator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class z7 implements qc1 {
    public final String a;
    public final k72 b;
    public final List c;
    public final List d;
    public final aa0 e;
    public final yz f;
    public final v9 g;
    public final CharSequence h;
    public final rq0 i;
    public ke j;
    public final boolean k;
    public final int l;

    /* JADX WARN: Not found block with instruction: 0x0813: MOVE (r18v3 ?? I:??[OBJECT, ARRAY]) A[DONT_GENERATE, REMOVE] */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 25141. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public z7(java.lang.String r41, defpackage.k72 r42, java.util.List r43, java.util.List r44, defpackage.aa0 r45, defpackage.yz r46) {
        /*
            Method dump skipped, instruction units count: 2514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z7.<init>(java.lang.String, k72, java.util.List, java.util.List, aa0, yz):void");
    }

    @Override // defpackage.qc1
    public final float a() {
        rq0 rq0Var = this.i;
        float f = rq0Var.e;
        TextPaint textPaint = rq0Var.b;
        if (!Float.isNaN(f)) {
            return rq0Var.e;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = rq0Var.a;
        lineInstance.setText(new gn(charSequence.length(), charSequence));
        PriorityQueue priorityQueue = new PriorityQueue(10, wi2.m);
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new am0(i, next, 1));
            } else {
                am0 am0Var = (am0) priorityQueue.peek();
                if (am0Var != null && am0Var.g - am0Var.f < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new am0(i, next, 1));
                }
            }
            i = next;
        }
        float desiredWidth = 0.0f;
        if (!priorityQueue.isEmpty()) {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                h81.b();
                return 0.0f;
            }
            am0 am0Var2 = (am0) it.next();
            desiredWidth = Layout.getDesiredWidth(rq0Var.b(), am0Var2.f, am0Var2.g, textPaint);
            while (it.hasNext()) {
                am0 am0Var3 = (am0) it.next();
                desiredWidth = Math.max(desiredWidth, Layout.getDesiredWidth(rq0Var.b(), am0Var3.f, am0Var3.g, textPaint));
            }
        }
        rq0Var.e = desiredWidth;
        return desiredWidth;
    }

    @Override // defpackage.qc1
    public final boolean b() {
        ke keVar = this.j;
        if (keVar != null ? keVar.t() : false) {
            return true;
        }
        if (!this.k && to1.z(this.b)) {
            p1 p1Var = h50.a;
            p1 p1Var2 = h50.a;
            wz1 wz1VarR = (wz1) p1Var2.g;
            if (wz1VarR == null) {
                if (d50.d()) {
                    wz1VarR = p1Var2.r();
                    p1Var2.g = wz1VarR;
                } else {
                    wz1VarR = tx.j;
                }
            }
            if (((Boolean) wz1VarR.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.qc1
    public final float c() {
        return this.i.c();
    }
}
