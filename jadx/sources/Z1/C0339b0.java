package Z1;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Z1.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0339b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f5451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5452b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0337a0 f5453c;

    public C0339b0(int i4) {
        this.f5451a = new Object[i4 * 2];
    }

    public final E0 a(boolean z3) {
        C0337a0 c0337a0;
        C0337a0 c0337a1;
        if (z3 && (c0337a1 = this.f5453c) != null) {
            throw c0337a1.a();
        }
        E0 e0H = E0.h(this.f5452b, this.f5451a, this);
        if (!z3 || (c0337a0 = this.f5453c) == null) {
            return e0H;
        }
        throw c0337a0.a();
    }

    public AbstractC0341c0 b() {
        return a(false);
    }

    public AbstractC0341c0 c() {
        return a(true);
    }

    public C0339b0 d(Object obj, Object obj2) {
        int i4 = (this.f5452b + 1) * 2;
        Object[] objArr = this.f5451a;
        if (i4 > objArr.length) {
            this.f5451a = Arrays.copyOf(objArr, S.g(objArr.length, i4));
        }
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 == null) {
            throw new NullPointerException("null value in entry: " + obj + "=null");
        }
        Object[] objArr2 = this.f5451a;
        int i5 = this.f5452b;
        int i6 = i5 * 2;
        objArr2[i6] = obj;
        objArr2[i6 + 1] = obj2;
        this.f5452b = i5 + 1;
        return this;
    }

    public C0339b0 e(Set set) {
        if (set instanceof Collection) {
            int size = (set.size() + this.f5452b) * 2;
            Object[] objArr = this.f5451a;
            if (size > objArr.length) {
                this.f5451a = Arrays.copyOf(objArr, S.g(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            d(entry.getKey(), entry.getValue());
        }
        return this;
    }
}
