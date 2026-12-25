package V2;

import Q2.J;
import Q2.K;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5136b = AtomicIntegerFieldUpdater.newUpdater(w.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J[] f5137a;

    public final void a(J j4) {
        j4.d((K) this);
        J[] jArr = this.f5137a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f5136b;
        if (jArr == null) {
            jArr = new J[4];
            this.f5137a = jArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= jArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(jArr, atomicIntegerFieldUpdater.get(this) * 2);
            E2.l.d("copyOf(...)", objArrCopyOf);
            jArr = (J[]) objArrCopyOf;
            this.f5137a = jArr;
        }
        int i4 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i4 + 1);
        jArr[i4] = j4;
        j4.f2919e = i4;
        c(i4);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final J b(int i4) {
        int i5;
        int i6;
        Object[] objArr;
        int i7;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f5137a;
        E2.l.b(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f5136b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i4 < atomicIntegerFieldUpdater.get(this)) {
            d(i4, atomicIntegerFieldUpdater.get(this));
            int i8 = (i4 - 1) / 2;
            if (i4 > 0) {
                J j4 = objArr2[i4];
                E2.l.b(j4);
                Object obj2 = objArr2[i8];
                E2.l.b(obj2);
                if (j4.compareTo(obj2) < 0) {
                    d(i4, i8);
                    c(i8);
                } else {
                    while (true) {
                        i5 = i4 * 2;
                        i6 = i5 + 1;
                        if (i6 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f5137a;
                        E2.l.b(objArr);
                        i7 = i5 + 2;
                        if (i7 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i7];
                            E2.l.b(comparable3);
                            obj = objArr[i6];
                            E2.l.b(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i7 = i6;
                            }
                        } else {
                            i7 = i6;
                        }
                        comparable = objArr[i4];
                        E2.l.b(comparable);
                        comparable2 = objArr[i7];
                        E2.l.b(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i4, i7);
                        i4 = i7;
                    }
                }
            } else {
                while (true) {
                    i5 = i4 * 2;
                    i6 = i5 + 1;
                    if (i6 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f5137a;
                    E2.l.b(objArr);
                    i7 = i5 + 2;
                    if (i7 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i7];
                        E2.l.b(comparable3);
                        obj = objArr[i6];
                        E2.l.b(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i7 = i6;
                        }
                    } else {
                        i7 = i6;
                    }
                    comparable = objArr[i4];
                    E2.l.b(comparable);
                    comparable2 = objArr[i7];
                    E2.l.b(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i4, i7);
                    i4 = i7;
                }
            }
        }
        J j5 = objArr2[atomicIntegerFieldUpdater.get(this)];
        E2.l.b(j5);
        j5.d(null);
        j5.f2919e = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return j5;
    }

    public final void c(int i4) {
        while (i4 > 0) {
            J[] jArr = this.f5137a;
            E2.l.b(jArr);
            int i5 = (i4 - 1) / 2;
            J j4 = jArr[i5];
            E2.l.b(j4);
            J j5 = jArr[i4];
            E2.l.b(j5);
            if (j4.compareTo(j5) <= 0) {
                return;
            }
            d(i4, i5);
            i4 = i5;
        }
    }

    public final void d(int i4, int i5) {
        J[] jArr = this.f5137a;
        E2.l.b(jArr);
        J j4 = jArr[i5];
        E2.l.b(j4);
        J j5 = jArr[i4];
        E2.l.b(j5);
        jArr[i4] = j4;
        jArr[i5] = j5;
        j4.f2919e = i4;
        j5.f2919e = i5;
    }
}
