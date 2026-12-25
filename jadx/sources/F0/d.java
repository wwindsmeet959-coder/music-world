package F0;

import java.text.BreakIterator;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p000a.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final BreakIterator f1000l;

    public d(CharSequence charSequence) {
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(charSequence.toString());
        this.f1000l = characterInstance;
    }

    @Override // p000a.a
    public final int v0(int i4) {
        return this.f1000l.following(i4);
    }

    @Override // p000a.a
    public final int w0(int i4) {
        return this.f1000l.preceding(i4);
    }
}
