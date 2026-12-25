package androidx.room;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class y implements p092y1.d, p092y1.c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final TreeMap f7041l = new TreeMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile String f7043e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f7044f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double[] f7045g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String[] f7046h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[][] f7047i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f7048j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7049k;

    public y(int i4) {
        this.f7042d = i4;
        int i5 = i4 + 1;
        this.f7048j = new int[i5];
        this.f7044f = new long[i5];
        this.f7045g = new double[i5];
        this.f7046h = new String[i5];
        this.f7047i = new byte[i5][];
    }

    public static final y b(int i4, String str) {
        E2.l.e("query", str);
        TreeMap treeMap = f7041l;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i4));
            if (entryCeilingEntry == null) {
                y yVar = new y(i4);
                yVar.f7043e = str;
                yVar.f7049k = i4;
                return yVar;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            y yVar2 = (y) entryCeilingEntry.getValue();
            yVar2.getClass();
            yVar2.f7043e = str;
            yVar2.f7049k = i4;
            return yVar2;
        }
    }

    @Override // p092y1.c
    public final void E(int i4, long j4) {
        this.f7048j[i4] = 2;
        this.f7044f[i4] = j4;
    }

    @Override // p092y1.c
    public final void J(int i4, byte[] bArr) {
        this.f7048j[i4] = 5;
        this.f7047i[i4] = bArr;
    }

    public final void c() {
        TreeMap treeMap = f7041l;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f7042d), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                E2.l.d("queryPool.descendingKeySet().iterator()", it);
                while (true) {
                    int i4 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i4;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // p092y1.d
    public final String f() {
        String str = this.f7043e;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // p092y1.c
    public final void h(int i4, String str) {
        E2.l.e("value", str);
        this.f7048j[i4] = 4;
        this.f7046h[i4] = str;
    }

    @Override // p092y1.d
    public final void i(p092y1.c cVar) {
        int i4 = this.f7049k;
        if (1 > i4) {
            return;
        }
        int i5 = 1;
        while (true) {
            int i6 = this.f7048j[i5];
            if (i6 == 1) {
                cVar.s(i5);
            } else if (i6 == 2) {
                cVar.E(i5, this.f7044f[i5]);
            } else if (i6 == 3) {
                cVar.t(i5, this.f7045g[i5]);
            } else if (i6 == 4) {
                String str = this.f7046h[i5];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                cVar.h(i5, str);
            } else if (i6 == 5) {
                byte[] bArr = this.f7047i[i5];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                cVar.J(i5, bArr);
            }
            if (i5 == i4) {
                return;
            } else {
                i5++;
            }
        }
    }

    @Override // p092y1.c
    public final void s(int i4) {
        this.f7048j[i4] = 1;
    }

    @Override // p092y1.c
    public final void t(int i4, double d4) {
        this.f7048j[i4] = 3;
        this.f7045g[i4] = d4;
    }
}
