package p028h1;

import D2.a;
import E2.m;
import java.util.LinkedHashSet;
import p035j1.e;
import p035j1.f;
import p035j1.i;
import u3.z;

/* JADX INFO: renamed from: h1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0604n extends m implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P f8138f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0604n(P p4, int i4) {
        super(0);
        this.f8137e = i4;
        this.f8138f = p4;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f8137e) {
            case 0:
                return ((i) this.f8138f.f8055i.getValue()).f8627c;
            default:
                f fVar = this.f8138f.f8047a;
                String strP = ((z) fVar.f8611d.getValue()).f11530d.p();
                synchronized (f.f8607f) {
                    LinkedHashSet linkedHashSet = f.f8606e;
                    if (linkedHashSet.contains(strP)) {
                        throw new IllegalStateException(("There are multiple DataStores active for the same file: " + strP + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
                    }
                    linkedHashSet.add(strP);
                }
                return new i(fVar.f8608a, (z) fVar.f8611d.getValue(), (Z) fVar.f8609b.invoke((z) fVar.f8611d.getValue(), fVar.f8608a), new e(fVar, 1));
        }
    }
}
