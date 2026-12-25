package E2;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class b implements Iterator, F2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f859f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ b(int i4, Object obj) {
        this.f857d = i4;
        this.f859f = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f857d) {
            case 0:
                return this.f858e < ((Object[]) this.f859f).length;
            case 1:
                return this.f858e < ((byte[]) this.f859f).length;
            case 2:
                return this.f858e < ((int[]) this.f859f).length;
            case 3:
                return this.f858e < ((long[]) this.f859f).length;
            case 4:
                return this.f858e < ((short[]) this.f859f).length;
            default:
                return this.f858e < ((p067r2.d) this.f859f).a();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f857d) {
            case 0:
                try {
                    Object[] objArr = (Object[]) this.f859f;
                    int i4 = this.f858e;
                    this.f858e = i4 + 1;
                    return objArr[i4];
                } catch (ArrayIndexOutOfBoundsException e4) {
                    this.f858e--;
                    throw new NoSuchElementException(e4.getMessage());
                }
            case 1:
                int i5 = this.f858e;
                byte[] bArr = (byte[]) this.f859f;
                if (i5 >= bArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f858e));
                }
                this.f858e = i5 + 1;
                return new p064q2.p(bArr[i5]);
            case 2:
                int i6 = this.f858e;
                int[] iArr = (int[]) this.f859f;
                if (i6 >= iArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f858e));
                }
                this.f858e = i6 + 1;
                return new p064q2.r(iArr[i6]);
            case 3:
                int i7 = this.f858e;
                long[] jArr = (long[]) this.f859f;
                if (i7 >= jArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f858e));
                }
                this.f858e = i7 + 1;
                return new p064q2.t(jArr[i7]);
            case 4:
                int i8 = this.f858e;
                short[] sArr = (short[]) this.f859f;
                if (i8 >= sArr.length) {
                    throw new NoSuchElementException(String.valueOf(this.f858e));
                }
                this.f858e = i8 + 1;
                return new p064q2.w(sArr[i8]);
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i9 = this.f858e;
                this.f858e = i9 + 1;
                return ((p067r2.d) this.f859f).get(i9);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f857d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public b(Object[] objArr) {
        this.f857d = 0;
        l.e("array", objArr);
        this.f859f = objArr;
    }
}
