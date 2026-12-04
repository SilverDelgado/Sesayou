package defpackage;

import java.text.BreakIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ze0 extends wi2 {
    public final BreakIterator s;

    public ze0(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.s = characterInstance;
    }

    @Override // defpackage.wi2
    public final int C(int i) {
        return this.s.preceding(i);
    }

    @Override // defpackage.wi2
    public final int x(int i) {
        return this.s.following(i);
    }
}
