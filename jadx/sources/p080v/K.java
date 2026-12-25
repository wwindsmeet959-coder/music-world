package p080v;

import D2.c;
import E2.m;
import S.k;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class K extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11560e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k f11561f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(k kVar, int i4) {
        super(1);
        this.f11560e = i4;
        this.f11561f = kVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f11560e) {
            case 0:
                k kVar = this.f11561f;
                return Boolean.valueOf(kVar != null ? kVar.a(obj) : true);
            default:
                return new N(this.f11561f, (Map) obj);
        }
    }
}
