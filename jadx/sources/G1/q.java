package G1;

import T2.F;
import T2.InterfaceC0192f;
import T2.InterfaceC0193g;
import T2.Q;
import p028h1.C0593c;
import p028h1.T;
import p028h1.a0;
import p028h1.c0;

/* JADX INFO: loaded from: classes.dex */
public final class q implements InterfaceC0192f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Q f1362e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ q(Q q4, int i4) {
        this.f1361d = i4;
        this.f1362e = q4;
    }

    public a0 a() {
        return (a0) this.f1362e.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    public void b(a0 a0Var) {
        Q q4;
        Object value;
        a0 a0Var2;
        E2.l.e("newState", a0Var);
        do {
            q4 = this.f1362e;
            value = q4.getValue();
            a0Var2 = (a0) value;
            if (a0Var2 instanceof T ? true : E2.l.a(a0Var2, c0.f8090b)) {
                a0Var2 = a0Var;
            } else if (a0Var2 instanceof C0593c) {
                if (a0Var.f8085a > a0Var2.f8085a) {
                    a0Var2 = a0Var;
                }
            } else if (!(a0Var2 instanceof p028h1.Q)) {
                throw new B1.c();
            }
        } while (!q4.h(value, a0Var2));
    }

    @Override // T2.InterfaceC0192f
    public Object collect(InterfaceC0193g interfaceC0193g, p079u2.d dVar) {
        switch (this.f1361d) {
            case 0:
                this.f1362e.collect(new p(interfaceC0193g, 0), dVar);
                break;
            default:
                this.f1362e.collect(new p(interfaceC0193g, 1), dVar);
                break;
        }
        return p083v2.a.f12117d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public q() {
        this.f1361d = 2;
        this.f1362e = F.b(c0.f8090b);
    }
}
