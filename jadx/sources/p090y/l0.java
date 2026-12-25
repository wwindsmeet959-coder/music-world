package p090y;

import D0.C0048g;
import D0.J;
import D0.p;
import I0.InterfaceC0094k;
import P0.b;
import P0.k;
import java.util.List;
import p3.d;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0048g f12519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J f12520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f12521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f12522d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f12523e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f12524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f12525g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final InterfaceC0094k f12526h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f12527i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public p f12528j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public k f12529k;

    public l0(C0048g c0048g, J j4, int i4, int i5, boolean z3, int i6, b bVar, InterfaceC0094k interfaceC0094k, List list) {
        this.f12519a = c0048g;
        this.f12520b = j4;
        this.f12521c = i4;
        this.f12522d = i5;
        this.f12523e = z3;
        this.f12524f = i6;
        this.f12525g = bVar;
        this.f12526h = interfaceC0094k;
        this.f12527i = list;
        if (i4 <= 0) {
            throw new IllegalArgumentException("no maxLines");
        }
        if (i5 <= 0) {
            throw new IllegalArgumentException("no minLines");
        }
        if (i5 > i4) {
            throw new IllegalArgumentException("minLines greater than maxLines");
        }
    }

    public final void a(k kVar) {
        p pVar = this.f12528j;
        if (pVar == null || kVar != this.f12529k || pVar.b()) {
            this.f12529k = kVar;
            pVar = new p(this.f12519a, d.O(this.f12520b, kVar), this.f12527i, this.f12525g, this.f12526h);
        }
        this.f12528j = pVar;
    }
}
