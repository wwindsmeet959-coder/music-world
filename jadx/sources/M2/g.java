package M2;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class g implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2541b;

    public /* synthetic */ g(int i4, Object obj) {
        this.f2540a = i4;
        this.f2541b = obj;
    }

    @Override // M2.j
    public final Iterator iterator() {
        switch (this.f2540a) {
            case 0:
                return new f(this);
            case 1:
                return (Iterator) this.f2541b;
            default:
                return ((List) this.f2541b).iterator();
        }
    }
}
