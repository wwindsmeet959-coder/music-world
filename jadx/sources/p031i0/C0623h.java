package p031i0;

import E2.l;
import android.graphics.Path;
import p009c0.AbstractC0514p;
import p009c0.C0507i;
import p009c0.C0508j;
import p015e0.d;
import p015e0.g;
import p064q2.a;
import p067r2.t;

/* JADX INFO: renamed from: i0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0623h extends C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC0514p f8494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f8495c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f8496d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f8497e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f8498f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC0514p f8499g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f8500h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8501i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f8502j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f8503k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f8504l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f8505m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f8506n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f8507o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f8508p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public g f8509q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0507i f8510r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C0507i f8511s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f8512t;

    public C0623h() {
        int i4 = G.f8411a;
        this.f8496d = t.f10570d;
        this.f8497e = 1.0f;
        this.f8500h = 0;
        this.f8501i = 0;
        this.f8502j = 4.0f;
        this.f8504l = 1.0f;
        this.f8506n = true;
        this.f8507o = true;
        C0507i c0507iH = AbstractC0514p.h();
        this.f8510r = c0507iH;
        this.f8511s = c0507iH;
        this.f8512t = a.c(p064q2.g.f10126e, C0622g.f8491f);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Object, java.util.List] */
    @Override // p031i0.C
    public final void a(d dVar) {
        if (this.f8506n) {
            AbstractC0617b.d(this.f8496d, this.f8510r);
            e();
        } else if (this.f8508p) {
            e();
        }
        this.f8506n = false;
        this.f8508p = false;
        AbstractC0514p abstractC0514p = this.f8494b;
        if (abstractC0514p != null) {
            d.d0(dVar, this.f8511s, abstractC0514p, this.f8495c, null, 56);
        }
        AbstractC0514p abstractC0514p2 = this.f8499g;
        if (abstractC0514p2 != null) {
            g gVar = this.f8509q;
            if (this.f8507o || gVar == null) {
                gVar = new g(this.f8500h, this.f8501i, this.f8498f, this.f8502j, 16);
                this.f8509q = gVar;
                this.f8507o = false;
            }
            d.d0(dVar, this.f8511s, abstractC0514p2, this.f8497e, gVar, 48);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, q2.f] */
    public final void e() {
        Path path;
        float f4 = this.f8503k;
        C0507i c0507i = this.f8510r;
        if (f4 == 0.0f && this.f8504l == 1.0f) {
            this.f8511s = c0507i;
            return;
        }
        if (l.a(this.f8511s, c0507i)) {
            this.f8511s = AbstractC0514p.h();
        } else {
            int i4 = this.f8511s.f7273a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.f8511s.f7273a.rewind();
            this.f8511s.j(i4);
        }
        ?? r0 = this.f8512t;
        C0508j c0508j = (C0508j) r0.getValue();
        if (c0507i != null) {
            c0508j.getClass();
            path = c0507i.f7273a;
        } else {
            path = null;
        }
        c0508j.f7277a.setPath(path, false);
        float length = ((C0508j) r0.getValue()).f7277a.getLength();
        float f5 = this.f8503k;
        float f6 = this.f8505m;
        float f7 = ((f5 + f6) % 1.0f) * length;
        float f8 = ((this.f8504l + f6) % 1.0f) * length;
        if (f7 <= f8) {
            ((C0508j) r0.getValue()).a(f7, f8, this.f8511s);
        } else {
            ((C0508j) r0.getValue()).a(f7, length, this.f8511s);
            ((C0508j) r0.getValue()).a(0.0f, f8, this.f8511s);
        }
    }

    public final String toString() {
        return this.f8510r.toString();
    }
}
