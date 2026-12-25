package androidx.compose.ui.input.pointer;

import D2.e;
import E2.l;
import V.p;
import java.util.Arrays;
import p054o0.C;
import p077u0.S;

/* JADX INFO: loaded from: classes.dex */
public final class SuspendPointerInputElement extends S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f5865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f5866d;

    public SuspendPointerInputElement(Object obj, Object obj2, e eVar, int i4) {
        obj2 = (i4 & 2) != 0 ? null : obj2;
        this.f5863a = obj;
        this.f5864b = obj2;
        this.f5865c = null;
        this.f5866d = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuspendPointerInputElement)) {
            return false;
        }
        SuspendPointerInputElement suspendPointerInputElement = (SuspendPointerInputElement) obj;
        if (!l.a(this.f5863a, suspendPointerInputElement.f5863a) || !l.a(this.f5864b, suspendPointerInputElement.f5864b)) {
            return false;
        }
        Object[] objArr = this.f5865c;
        if (objArr != null) {
            Object[] objArr2 = suspendPointerInputElement.f5865c;
            if (objArr2 == null || !Arrays.equals(objArr, objArr2)) {
                return false;
            }
        } else if (suspendPointerInputElement.f5865c != null) {
            return false;
        }
        return this.f5866d == suspendPointerInputElement.f5866d;
    }

    @Override // p077u0.S
    public final p f() {
        return new C(this.f5863a, this.f5864b, this.f5865c, this.f5866d);
    }

    @Override // p077u0.S
    public final void g(p pVar) {
        C c4 = (C) pVar;
        Object obj = c4.f9437q;
        Object obj2 = this.f5863a;
        boolean z3 = !l.a(obj, obj2);
        c4.f9437q = obj2;
        Object obj3 = c4.f9438r;
        Object obj4 = this.f5864b;
        if (!l.a(obj3, obj4)) {
            z3 = true;
        }
        c4.f9438r = obj4;
        Object[] objArr = c4.f9439s;
        Object[] objArr2 = this.f5865c;
        if (objArr != null && objArr2 == null) {
            z3 = true;
        }
        if (objArr == null && objArr2 != null) {
            z3 = true;
        }
        boolean z4 = (objArr == null || objArr2 == null || Arrays.equals(objArr2, objArr)) ? z3 : true;
        c4.f9439s = objArr2;
        if (z4) {
            c4.K0();
        }
        c4.f9440t = this.f5866d;
    }

    public final int hashCode() {
        Object obj = this.f5863a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.f5864b;
        int iHashCode2 = (iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Object[] objArr = this.f5865c;
        return this.f5866d.hashCode() + ((iHashCode2 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31);
    }
}
