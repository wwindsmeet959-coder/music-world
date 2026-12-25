package A;

import J.InterfaceC0102c0;
import java.util.function.IntConsumer;

/* JADX INFO: renamed from: A.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0012i implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f89d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f90e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f91f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0012i(p008c.k kVar, int i4, I0.E e4) {
        this.f91f = kVar;
        this.f90e = i4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f89d) {
            case 0:
                ((IntConsumer) this.f91f).accept(this.f90e);
                break;
            default:
                p008c.k kVar = (p008c.k) this.f91f;
                E2.l.e("this$0", kVar);
                Boolean bool = Boolean.TRUE;
                String str = (String) kVar.f7137a.get(Integer.valueOf(this.f90e));
                if (str != null) {
                    p018f.c cVar = (p018f.c) kVar.f7141e.get(str);
                    if ((cVar != null ? cVar.f7771a : null) != null) {
                        T.h hVar = cVar.f7771a;
                        if (kVar.f7140d.remove(str)) {
                            ((D2.c) ((InterfaceC0102c0) hVar.f3274e).getValue()).invoke(bool);
                        }
                    } else {
                        kVar.f7143g.remove(str);
                        kVar.f7142f.put(str, bool);
                    }
                    break;
                }
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0012i(IntConsumer intConsumer, int i4) {
        this.f91f = intConsumer;
        this.f90e = i4;
    }
}
