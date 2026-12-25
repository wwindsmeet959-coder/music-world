package E0;

import java.text.CharacterIterator;

/* JADX INFO: loaded from: classes.dex */
public final class k implements CharacterIterator {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CharSequence f788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f790f = 0;

    public k(CharSequence charSequence, int i4) {
        this.f788d = charSequence;
        this.f789e = i4;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i4 = this.f790f;
        if (i4 == this.f789e) {
            return (char) 65535;
        }
        return this.f788d.charAt(i4);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.f790f = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.f789e;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.f790f;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i4 = this.f789e;
        if (i4 == 0) {
            this.f790f = i4;
            return (char) 65535;
        }
        int i5 = i4 - 1;
        this.f790f = i5;
        return this.f788d.charAt(i5);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i4 = this.f790f + 1;
        this.f790f = i4;
        int i5 = this.f789e;
        if (i4 < i5) {
            return this.f788d.charAt(i4);
        }
        this.f790f = i5;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i4 = this.f790f;
        if (i4 <= 0) {
            return (char) 65535;
        }
        int i5 = i4 - 1;
        this.f790f = i5;
        return this.f788d.charAt(i5);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i4) {
        if (i4 > this.f789e || i4 < 0) {
            throw new IllegalArgumentException("invalid position");
        }
        this.f790f = i4;
        return current();
    }
}
