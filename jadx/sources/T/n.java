package T;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Iterable, F2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final n f3291h = new n(0, 0, 0, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f3293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f3295g;

    public n(long j4, long j5, int i4, int[] iArr) {
        this.f3292d = j4;
        this.f3293e = j5;
        this.f3294f = i4;
        this.f3295g = iArr;
    }

    public final n a(n nVar) {
        n nVarG;
        int[] iArr;
        n nVar2 = f3291h;
        if (nVar == nVar2) {
            return this;
        }
        if (this == nVar2) {
            return nVar2;
        }
        int i4 = nVar.f3294f;
        int[] iArr2 = nVar.f3295g;
        long j4 = nVar.f3293e;
        long j5 = nVar.f3292d;
        int i5 = this.f3294f;
        if (i4 == i5 && iArr2 == (iArr = this.f3295g)) {
            return new n(this.f3292d & (~j5), this.f3293e & (~j4), i5, iArr);
        }
        if (iArr2 != null) {
            nVarG = this;
            for (int i6 : iArr2) {
                nVarG = nVarG.g(i6);
            }
        } else {
            nVarG = this;
        }
        int i7 = nVar.f3294f;
        if (j4 != 0) {
            for (int i8 = 0; i8 < 64; i8++) {
                if (((1 << i8) & j4) != 0) {
                    nVarG = nVarG.g(i8 + i7);
                }
            }
        }
        if (j5 != 0) {
            for (int i9 = 0; i9 < 64; i9++) {
                if (((1 << i9) & j5) != 0) {
                    nVarG = nVarG.g(i9 + 64 + i7);
                }
            }
        }
        return nVarG;
    }

    public final n g(int i4) {
        int[] iArr;
        int iB;
        int i5 = this.f3294f;
        int i6 = i4 - i5;
        if (i6 >= 0 && i6 < 64) {
            long j4 = 1 << i6;
            long j5 = this.f3293e;
            if ((j5 & j4) != 0) {
                return new n(this.f3292d, j5 & (~j4), i5, this.f3295g);
            }
        } else if (i6 >= 64 && i6 < 128) {
            long j6 = 1 << (i6 - 64);
            long j7 = this.f3292d;
            if ((j7 & j6) != 0) {
                return new n(j7 & (~j6), this.f3293e, i5, this.f3295g);
            }
        } else if (i6 < 0 && (iArr = this.f3295g) != null && (iB = u.b(iArr, i4)) >= 0) {
            int length = iArr.length;
            int i7 = length - 1;
            if (i7 == 0) {
                return new n(this.f3292d, this.f3293e, this.f3294f, null);
            }
            int[] iArr2 = new int[i7];
            if (iB > 0) {
                p067r2.k.x(0, 0, iB, iArr, iArr2);
            }
            if (iB < i7) {
                p067r2.k.x(iB, iB + 1, length, iArr, iArr2);
            }
            return new n(this.f3292d, this.f3293e, this.f3294f, iArr2);
        }
        return this;
    }

    public final boolean h(int i4) {
        int[] iArr;
        int i5 = i4 - this.f3294f;
        if (i5 >= 0 && i5 < 64) {
            return ((1 << i5) & this.f3293e) != 0;
        }
        if (i5 >= 64 && i5 < 128) {
            return ((1 << (i5 - 64)) & this.f3292d) != 0;
        }
        if (i5 <= 0 && (iArr = this.f3295g) != null) {
            return u.b(iArr, i4) >= 0;
        }
        return false;
    }

    public final n i(n nVar) {
        n nVarJ;
        int[] iArr;
        n nVarJ2 = nVar;
        n nVar2 = f3291h;
        if (nVarJ2 == nVar2) {
            return this;
        }
        if (this == nVar2) {
            return nVarJ2;
        }
        int i4 = nVarJ2.f3294f;
        long j4 = this.f3293e;
        long j5 = this.f3292d;
        int[] iArr2 = nVarJ2.f3295g;
        long j6 = nVarJ2.f3293e;
        long j7 = nVarJ2.f3292d;
        int i5 = this.f3294f;
        if (i4 == i5 && iArr2 == (iArr = this.f3295g)) {
            return new n(j5 | j7, j4 | j6, i5, iArr);
        }
        int[] iArr3 = this.f3295g;
        if (iArr3 == null) {
            if (iArr3 != null) {
                for (int i6 : iArr3) {
                    nVarJ2 = nVarJ2.j(i6);
                }
            }
            int i7 = this.f3294f;
            if (j4 != 0) {
                for (int i8 = 0; i8 < 64; i8++) {
                    if (((1 << i8) & j4) != 0) {
                        nVarJ2 = nVarJ2.j(i8 + i7);
                    }
                }
            }
            if (j5 == 0) {
                return nVarJ2;
            }
            for (int i9 = 0; i9 < 64; i9++) {
                if (((1 << i9) & j5) != 0) {
                    nVarJ2 = nVarJ2.j(i9 + 64 + i7);
                }
            }
            return nVarJ2;
        }
        if (iArr2 != null) {
            nVarJ = this;
            for (int i10 : iArr2) {
                nVarJ = nVarJ.j(i10);
            }
        } else {
            nVarJ = this;
        }
        int i11 = nVarJ2.f3294f;
        if (j6 != 0) {
            for (int i12 = 0; i12 < 64; i12++) {
                if (((1 << i12) & j6) != 0) {
                    nVarJ = nVarJ.j(i12 + i11);
                }
            }
        }
        if (j7 != 0) {
            for (int i13 = 0; i13 < 64; i13++) {
                if (((1 << i13) & j7) != 0) {
                    nVarJ = nVarJ.j(i13 + 64 + i11);
                }
            }
        }
        return nVarJ;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return android.support.v4.media.session.b.U(new m(this, null));
    }

    public final n j(int i4) {
        long j4;
        int i5;
        int i6 = this.f3294f;
        int i7 = i4 - i6;
        long j5 = this.f3293e;
        if (i7 < 0 || i7 >= 64) {
            long j6 = this.f3292d;
            if (i7 < 64 || i7 >= 128) {
                int[] iArrX = this.f3295g;
                if (i7 < 128) {
                    if (iArrX == null) {
                        return new n(j6, j5, i6, new int[]{i4});
                    }
                    int iB = u.b(iArrX, i4);
                    if (iB < 0) {
                        int i8 = -(iB + 1);
                        int length = iArrX.length;
                        int[] iArr = new int[length + 1];
                        p067r2.k.x(0, 0, i8, iArrX, iArr);
                        p067r2.k.x(i8 + 1, i8, length, iArrX, iArr);
                        iArr[i8] = i4;
                        return new n(this.f3292d, this.f3293e, this.f3294f, iArr);
                    }
                } else if (!h(i4)) {
                    int i9 = ((i4 + 1) / 64) * 64;
                    int i10 = this.f3294f;
                    ArrayList arrayList = null;
                    long j7 = j6;
                    while (true) {
                        if (i10 >= i9) {
                            j4 = j5;
                            i5 = i10;
                            break;
                        }
                        if (j5 != 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (iArrX != null) {
                                    for (int i11 : iArrX) {
                                        arrayList.add(Integer.valueOf(i11));
                                    }
                                }
                            }
                            for (int i12 = 0; i12 < 64; i12++) {
                                if (((1 << i12) & j5) != 0) {
                                    arrayList.add(Integer.valueOf(i12 + i10));
                                }
                            }
                        }
                        if (j7 == 0) {
                            i5 = i9;
                            j4 = 0;
                            break;
                        }
                        i10 += 64;
                        j5 = j7;
                        j7 = 0;
                    }
                    if (arrayList != null) {
                        iArrX = p067r2.l.X(arrayList);
                    }
                    return new n(j7, j4, i5, iArrX).j(i4);
                }
            } else {
                long j8 = 1 << (i7 - 64);
                if ((j6 & j8) == 0) {
                    return new n(j6 | j8, j5, i6, this.f3295g);
                }
            }
        } else {
            long j9 = 1 << i7;
            if ((j5 & j9) == 0) {
                return new n(this.f3292d, j5 | j9, i6, this.f3295g);
            }
        }
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(p067r2.n.y(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            Object obj = arrayList.get(i5);
            i4++;
            if (i4 > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
