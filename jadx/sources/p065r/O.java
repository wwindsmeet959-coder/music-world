package p065r;

import D2.f;
import p005b0.c;
import p064q2.a;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class O extends i implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10284d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(int i4, d dVar, int i5) {
        super(i4, dVar);
        this.f10284d = i5;
    }

    @Override // D2.f
    public final Object b(Object obj, Object obj2, Object obj3) {
        switch (this.f10284d) {
            case 0:
                long j4 = ((c) obj2).f7060a;
                O o4 = new O(3, (d) obj3, 0);
                y yVar = y.f10150a;
                o4.invokeSuspend(yVar);
                return yVar;
            case 1:
                ((Number) obj2).floatValue();
                O o5 = new O(3, (d) obj3, 1);
                y yVar2 = y.f10150a;
                o5.invokeSuspend(yVar2);
                return yVar2;
            default:
                long j5 = ((c) obj2).f7060a;
                O o6 = new O(3, (d) obj3, 2);
                y yVar3 = y.f10150a;
                o6.invokeSuspend(yVar3);
                return yVar3;
        }
    }

    @Override // w2.a
    public final Object invokeSuspend(Object obj) {
        y yVar = y.f10150a;
        switch (this.f10284d) {
            case 0:
                a.e(obj);
                break;
            case 1:
                a.e(obj);
                break;
            default:
                a.e(obj);
                break;
        }
        return yVar;
    }
}
