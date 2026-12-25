package k3;

import P0.k;
import P0.m;
import P0.n;
import android.os.Parcel;
import android.util.Log;
import android.view.KeyEvent;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p009c0.C0507i;
import p009c0.E;
import p009c0.H;
import p009c0.P;
import p013d1.AbstractC0551d;
import p028h1.C0603m;
import p041l.o;
import p049n.D;
import p049n.z;
import p053o.A;
import p053o.B;
import p053o.InterfaceC0657s;
import p053o.q0;
import p053o.r;
import p054o0.s;
import p054o0.t;
import p054o0.u;
import p081v0.C0897t;
import p090y.AbstractC0930j0;
import p090y.T;
import p090y.U;

/* JADX INFO: loaded from: classes.dex */
public final class d implements InterfaceC0657s, q0, p078u1.d, T, P {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f8682d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f8683e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ d(int i4, Object obj) {
        this.f8682d = i4;
        this.f8683e = obj;
    }

    @Override // p053o.q0, p053o.p0
    public boolean a() {
        ((C0603m) this.f8683e).getClass();
        return false;
    }

    @Override // p078u1.d
    public void b(int i4, Serializable serializable) {
        String str;
        switch (i4) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i4 == 6 || i4 == 7 || i4 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) serializable);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f8683e).setResultCode(i4);
    }

    @Override // p009c0.P
    public H c(long j4, k kVar, P0.b bVar) {
        return new E((C0507i) this.f8683e);
    }

    @Override // p078u1.d
    public void d() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // p053o.p0
    public r e(long j4, r rVar, r rVar2, r rVar3) {
        return ((C0603m) this.f8683e).e(j4, rVar, rVar2, rVar3);
    }

    @Override // p053o.p0
    public r f(long j4, r rVar, r rVar2, r rVar3) {
        return ((C0603m) this.f8683e).f(j4, rVar, rVar2, rVar3);
    }

    @Override // p053o.p0
    public long g(r rVar, r rVar2, r rVar3) {
        return ((C0603m) this.f8683e).g(rVar, rVar2, rVar3);
    }

    @Override // p053o.InterfaceC0657s
    public A get(int i4) {
        switch (this.f8682d) {
            case 3:
                return (B) this.f8683e;
            default:
                return (A) this.f8683e;
        }
    }

    @Override // p053o.p0
    public r h(r rVar, r rVar2, r rVar3) {
        return ((C0603m) this.f8683e).h(rVar, rVar2, rVar3);
    }

    @Override // p090y.T
    public int i(KeyEvent keyEvent) {
        int i4 = 0;
        if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
            long jA = AbstractC0551d.a(keyEvent.getKeyCode());
            if (p046m0.b.a(jA, AbstractC0930j0.f12491i)) {
                i4 = 35;
            } else if (p046m0.b.a(jA, AbstractC0930j0.f12492j)) {
                i4 = 36;
            } else if (p046m0.b.a(jA, AbstractC0930j0.f12493k)) {
                i4 = 38;
            } else if (p046m0.b.a(jA, AbstractC0930j0.f12494l)) {
                i4 = 37;
            }
        } else if (keyEvent.isCtrlPressed()) {
            long jA2 = AbstractC0551d.a(keyEvent.getKeyCode());
            if (p046m0.b.a(jA2, AbstractC0930j0.f12491i)) {
                i4 = 4;
            } else if (p046m0.b.a(jA2, AbstractC0930j0.f12492j)) {
                i4 = 3;
            } else if (p046m0.b.a(jA2, AbstractC0930j0.f12493k)) {
                i4 = 6;
            } else if (p046m0.b.a(jA2, AbstractC0930j0.f12494l)) {
                i4 = 5;
            } else if (p046m0.b.a(jA2, AbstractC0930j0.f12485c)) {
                i4 = 20;
            } else if (p046m0.b.a(jA2, AbstractC0930j0.f12502t)) {
                i4 = 23;
            } else if (p046m0.b.a(jA2, AbstractC0930j0.f12501s)) {
                i4 = 22;
            } else if (p046m0.b.a(jA2, AbstractC0930j0.f12490h)) {
                i4 = 43;
            }
        } else if (keyEvent.isShiftPressed()) {
            long jA3 = AbstractC0551d.a(keyEvent.getKeyCode());
            if (p046m0.b.a(jA3, AbstractC0930j0.f12497o)) {
                i4 = 41;
            } else if (p046m0.b.a(jA3, AbstractC0930j0.f12498p)) {
                i4 = 42;
            }
        } else if (keyEvent.isAltPressed()) {
            long jA4 = AbstractC0551d.a(keyEvent.getKeyCode());
            if (p046m0.b.a(jA4, AbstractC0930j0.f12501s)) {
                i4 = 24;
            } else if (p046m0.b.a(jA4, AbstractC0930j0.f12502t)) {
                i4 = 25;
            }
        }
        return i4 == 0 ? ((U) this.f8683e).i(keyEvent) : i4;
    }

    public void j(byte b4) {
        ((Parcel) this.f8683e).writeByte(b4);
    }

    public void k(float f4) {
        ((Parcel) this.f8683e).writeFloat(f4);
    }

    public void l(long j4) {
        long jB = m.b(j4);
        byte b4 = 0;
        if (!n.a(jB, 0L)) {
            if (n.a(jB, 4294967296L)) {
                b4 = 1;
            } else if (n.a(jB, 8589934592L)) {
                b4 = 2;
            }
        }
        j(b4);
        if (n.a(m.b(j4), 0L)) {
            return;
        }
        k(m.c(j4));
    }

    public A.A m(A.A a3, C0897t c0897t) {
        Object obj;
        boolean z3;
        long j4;
        long j5;
        ArrayList arrayList = (ArrayList) a3.f1e;
        p041l.n nVar = new p041l.n(arrayList.size());
        int i4 = 0;
        for (int size = arrayList.size(); i4 < size; size = size) {
            u uVar = (u) arrayList.get(i4);
            long j6 = uVar.f9504a;
            p041l.n nVar2 = (p041l.n) this.f8683e;
            int iB = p045m.a.b(nVar2.f8758e, nVar2.f8760g, j6);
            if (iB < 0 || (obj = nVar2.f8759f[iB]) == o.f8761a) {
                obj = null;
            }
            t tVar = (t) obj;
            if (tVar == null) {
                j5 = uVar.f9505b;
                j4 = uVar.f9507d;
                z3 = false;
            } else {
                long jF = c0897t.F(tVar.f9502b);
                long j7 = tVar.f9501a;
                z3 = tVar.f9503c;
                j4 = jF;
                j5 = j7;
            }
            ArrayList arrayList2 = uVar.f9512i;
            long j8 = uVar.f9513j;
            long j9 = uVar.f9514k;
            long j10 = uVar.f9504a;
            nVar.b(j10, new s(j10, uVar.f9505b, uVar.f9507d, uVar.f9508e, uVar.f9509f, j5, j4, z3, uVar.f9510g, arrayList2, j8, j9));
            long j11 = uVar.f9504a;
            boolean z4 = uVar.f9508e;
            if (z4) {
                nVar2.b(j11, new t(uVar.f9505b, uVar.f9506c, z4));
            } else {
                nVar2.c(j11);
            }
            i4++;
            arrayList = arrayList;
        }
        return new A.A(nVar, a3, 18);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public d(int i4) {
        this.f8682d = i4;
        switch (i4) {
            case 6:
                this.f8683e = new p041l.n(10);
                break;
            case 7:
            default:
                this.f8683e = new LinkedHashSet();
                break;
            case 8:
                break;
        }
    }

    public d(P0.b bVar) {
        this.f8682d = 2;
        this.f8683e = new z(D.f9024a, bVar);
    }

    public d(i3.a aVar) {
        this.f8682d = 0;
        this.f8683e = new ThreadPoolExecutor(0, androidx.media3.common.util.Log.LOG_LEVEL_OFF, 60L, TimeUnit.SECONDS, new SynchronousQueue(), aVar);
    }

    public d(float f4, float f5, r rVar) {
        Object dVar;
        this.f8682d = 5;
        if (rVar != null) {
            dVar = new E2.z(f4, f5, rVar);
        } else {
            dVar = new d(f4, f5);
        }
        this.f8683e = new C0603m(dVar);
    }

    public d(float f4, float f5) {
        this.f8682d = 3;
        this.f8683e = new B(f4, f5, 0.01f);
    }
}
