package N;

import E2.m;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class b extends m implements D2.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f2560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Collection f2561f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i4, Collection collection) {
        super(1);
        this.f2560e = i4;
        this.f2561f = collection;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f2560e) {
            case 0:
                return Boolean.valueOf(this.f2561f.contains(obj));
            case 1:
                return Boolean.valueOf(this.f2561f.contains(obj));
            default:
                return Boolean.valueOf(((List) obj).retainAll(this.f2561f));
        }
    }
}
