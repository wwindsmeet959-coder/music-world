package Y1;

import A.G;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Iterator {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f5310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f5311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f5312g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ G f5315j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5309d = 2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5313h = 0;

    public h(G g4, i iVar, CharSequence charSequence) {
        this.f5315j = g4;
        this.f5312g = iVar.f5316a;
        this.f5314i = iVar.f5318c;
        this.f5311f = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        int i4 = this.f5309d;
        if (i4 == 4) {
            throw new IllegalStateException();
        }
        int iB = AbstractC0649j.b(i4);
        if (iB == 0) {
            return true;
        }
        if (iB == 2) {
            return false;
        }
        this.f5309d = 4;
        int i5 = this.f5313h;
        while (true) {
            int length = this.f5313h;
            if (length == -1) {
                this.f5309d = 3;
                string = null;
                break;
            }
            b bVar = (b) this.f5315j.f30e;
            CharSequence charSequence = this.f5311f;
            int length2 = charSequence.length();
            android.support.v4.media.session.b.z(length, length2);
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (bVar.a(charSequence.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = charSequence.length();
                this.f5313h = -1;
            } else {
                this.f5313h = length + 1;
            }
            int i6 = this.f5313h;
            if (i6 != i5) {
                c cVar = this.f5312g;
                if (i5 < length) {
                    charSequence.charAt(i5);
                    cVar.getClass();
                }
                if (length > i5) {
                    charSequence.charAt(length - 1);
                    cVar.getClass();
                }
                int i7 = this.f5314i;
                if (i7 == 1) {
                    length = charSequence.length();
                    this.f5313h = -1;
                    if (length > i5) {
                        charSequence.charAt(length - 1);
                        cVar.getClass();
                    }
                } else {
                    this.f5314i = i7 - 1;
                }
                string = charSequence.subSequence(i5, length).toString();
                break;
            }
            int i8 = i6 + 1;
            this.f5313h = i8;
            if (i8 > charSequence.length()) {
                this.f5313h = -1;
            }
        }
        this.f5310e = string;
        if (this.f5309d == 3) {
            return false;
        }
        this.f5309d = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f5309d = 2;
        String str = this.f5310e;
        this.f5310e = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
