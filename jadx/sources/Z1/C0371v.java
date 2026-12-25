package Z1;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: renamed from: Z1.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0371v extends AbstractC0338b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient int f5524j;

    public C0371v() {
        super(D.a(12));
        AbstractC0374y.b(3, "expectedValuesPerKey");
        this.f5524j = 3;
    }

    @Override // Z1.AbstractC0367q
    public final Collection h() {
        return new ArrayList(this.f5524j);
    }
}
