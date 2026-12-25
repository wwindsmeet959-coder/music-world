package Z1;

import androidx.media3.common.util.Log;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f5434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5436c;

    public S(int i4) {
        AbstractC0374y.b(i4, "initialCapacity");
        this.f5434a = new Object[i4];
        this.f5435b = 0;
    }

    public static int g(int i4, int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
        }
        if (i5 <= i4) {
            return i4;
        }
        int iHighestOneBit = i4 + (i4 >> 1) + 1;
        if (iHighestOneBit < i5) {
            iHighestOneBit = Integer.highestOneBit(i5 - 1) << 1;
        }
        return iHighestOneBit < 0 ? Log.LOG_LEVEL_OFF : iHighestOneBit;
    }

    public final void a(Object obj) {
        obj.getClass();
        f(1);
        Object[] objArr = this.f5434a;
        int i4 = this.f5435b;
        this.f5435b = i4 + 1;
        objArr[i4] = obj;
    }

    public abstract S b(Object obj);

    public void c(Object obj) {
        a(obj);
    }

    public void d(Y y3) {
        e(y3);
    }

    public final void e(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            f(collection.size());
            if (collection instanceof T) {
                this.f5435b = ((T) collection).g(this.f5434a, this.f5435b);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            b(it.next());
        }
    }

    public final void f(int i4) {
        Object[] objArr = this.f5434a;
        int iG = g(objArr.length, this.f5435b + i4);
        if (iG > objArr.length || this.f5436c) {
            this.f5434a = Arrays.copyOf(this.f5434a, iG);
            this.f5436c = false;
        }
    }
}
