package U2;

import Q2.AbstractC0180y;
import T2.InterfaceC0192f;
import T2.InterfaceC0193g;
import androidx.media3.common.util.Log;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p079u2.i f3615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3616e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final S2.a f3617f;

    public g(p079u2.i iVar, int i4, S2.a aVar) {
        this.f3615d = iVar;
        this.f3616e = i4;
        this.f3617f = aVar;
    }

    public abstract Object a(S2.r rVar, f fVar);

    public abstract g b(p079u2.i iVar, int i4, S2.a aVar);

    public InterfaceC0192f c() {
        return null;
    }

    @Override // T2.InterfaceC0192f
    public Object collect(InterfaceC0193g interfaceC0193g, p079u2.d dVar) {
        Object objE = AbstractC0180y.e(new e(interfaceC0193g, this, null), dVar);
        return objE == p083v2.a.f12117d ? objE : p064q2.y.f10150a;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0015  */
    @Override // U2.q
    public final InterfaceC0192f e(p079u2.i iVar, int i4, S2.a aVar) {
        p079u2.i iVar2 = this.f3615d;
        p079u2.i iVarZ = iVar.z(iVar2);
        S2.a aVar2 = S2.a.f3183d;
        S2.a aVar3 = this.f3617f;
        int i5 = this.f3616e;
        if (aVar == aVar2) {
            if (i5 != -3) {
                if (i4 == -3) {
                    i4 = i5;
                } else if (i5 != -2) {
                    if (i4 == -2) {
                        i4 = i5;
                    } else {
                        i4 += i5;
                        if (i4 < 0) {
                            i4 = Log.LOG_LEVEL_OFF;
                        }
                    }
                }
            }
            aVar = aVar3;
        }
        return (E2.l.a(iVarZ, iVar2) && i4 == i5 && aVar == aVar3) ? this : b(iVarZ, i4, aVar);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        p079u2.j jVar = p079u2.j.f11434d;
        p079u2.i iVar = this.f3615d;
        if (iVar != jVar) {
            arrayList.add("context=" + iVar);
        }
        int i4 = this.f3616e;
        if (i4 != -3) {
            arrayList.add("capacity=" + i4);
        }
        S2.a aVar = S2.a.f3183d;
        S2.a aVar2 = this.f3617f;
        if (aVar2 != aVar) {
            arrayList.add("onBufferOverflow=" + aVar2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        return B.j.m(sb, p067r2.l.M(arrayList, ", ", null, null, null, 62), ']');
    }
}
