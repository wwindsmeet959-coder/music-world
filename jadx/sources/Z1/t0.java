package Z1;

import java.io.Serializable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class t0 implements Y1.j, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5518d;

    public t0() {
        AbstractC0374y.b(2, "expectedValuesPerKey");
        this.f5518d = 2;
    }

    @Override // Y1.j
    public final Object get() {
        return new ArrayList(this.f5518d);
    }
}
