package p040k2;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p025g2.a;
import p025g2.c;
import p032i2.b;

/* JADX INFO: loaded from: classes.dex */
public final class e implements a, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<Object> f8668a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8669b = false;

    public void a() {
        b.a();
        this.f8669b = true;
        Iterator<Object> it = this.f8668a.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            throw new ClassCastException();
        }
    }
}
