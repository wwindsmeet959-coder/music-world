package G;

import J.C0103d;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.source.ProgressiveMediaSource;
import p072t.AbstractC0785i;
import p072t.Z;
import p072t.d0;
import p072t.e0;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f1276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f1277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f1278c = 12;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f1279d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f1280e = 112;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final float f1281f = 280;

    static {
        float f4 = 48;
        f1276a = f4;
        f1277b = f4;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v6 ??, still in use, count: 1, list:
          (r1v6 ?? I:java.lang.Object) from 0x027f: INVOKE (r34v0 ?? I:J.p), (r1v6 ?? I:java.lang.Object) VIRTUAL call: J.p.f0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    public static final void a(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v6 ??, still in use, count: 1, list:
          (r1v6 ?? I:java.lang.Object) from 0x027f: INVOKE (r34v0 ?? I:J.p), (r1v6 ?? I:java.lang.Object) VIRTUAL call: J.p.f0(java.lang.Object):void A[MD:(java.lang.Object):void (m)]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:75)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:59)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r24v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public static final void b(R.a aVar, D2.a aVar2, V.q qVar, D2.e eVar, D2.e eVar2, boolean z3, s sVar, Z z4, p068s.i iVar, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-1564716777);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(aVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.i(aVar2) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.g(qVar) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= c0127p.i(eVar) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= c0127p.i(eVar2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= c0127p.h(z3) ? 131072 : androidx.media3.common.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i4) == 0) {
            i5 |= c0127p.g(sVar) ? ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES : 524288;
        }
        if ((12582912 & i4) == 0) {
            i5 |= c0127p.g(z4) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i5 |= c0127p.g(iVar) ? androidx.media3.common.C.BUFFER_FLAG_NOT_DEPENDED_ON : 33554432;
        }
        if ((i5 & 38347923) == 38347922 && c0127p.C()) {
            c0127p.Q();
        } else {
            V.q qVarM = androidx.compose.foundation.layout.a.m(androidx.compose.foundation.layout.a.v(androidx.compose.foundation.layout.a.h(androidx.compose.foundation.a.e(qVar, iVar, B.a(6, 6, c0127p, true), z3, aVar2, 24), 1.0f), f1280e, f1277b, f1281f, Float.NaN), z4);
            e0 e0VarB = d0.b(AbstractC0785i.f10859a, V.b.f3671n, c0127p, 48);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarM);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, e0VarB);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            M.a(((N) c0127p.l(O.f1131a)).f1128m, R.f.b(1065051884, new x(eVar, sVar, z3, eVar2, aVar), c0127p), c0127p, 48);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0068d(aVar, aVar2, qVar, eVar, eVar2, z3, sVar, z4, iVar, i4, 1);
        }
    }
}
