package V1;

import G.AbstractC0078n;
import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.ar.music.app.data.MoodDef;
import java.util.List;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p031i0.C0621f;
import p072t.AbstractC0778b;
import p072t.AbstractC0785i;
import p072t.AbstractC0796u;
import p072t.C0798w;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public abstract class V3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f4327a = p067r2.m.u("Arijit Singh", "Coldplay", "Taylor Swift", "Prateek Kuhad", "Shreya Ghoshal", "Ed Sheeran", "Diljit Dosanjh", "A. R. Rahman");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f4328b = p067r2.m.u(new p064q2.i(TtmlNode.COMBINE_ALL, "All"), new p064q2.i("songs", "Songs"), new p064q2.i("albums", "Albums"), new p064q2.i("artists", "Artists"), new p064q2.i("playlists", "Playlists"));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:72:0x0205  */
    public static final void a(MoodDef moodDef, V.q qVar, D2.a aVar, C0127p c0127p, int i4) {
        int i5;
        List listU;
        c0127p.X(763636928);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(moodDef) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(qVar) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(aVar) ? 256 : 128;
        }
        if ((i5 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            String id = moodDef.getId();
            c0127p.V(-1876413372);
            boolean zG = c0127p.g(id);
            Object objL = c0127p.L();
            if (zG || objL == C0119l.f2024a) {
                switch (moodDef.getId()) {
                    case "devotional":
                        listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4292913487L)), new C0518u(AbstractC0514p.d(4287253026L)));
                        break;
                    case "romantic":
                        listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4292446858L)), new C0518u(AbstractC0514p.d(4287380298L)));
                        break;
                    case "sad":
                        listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4282210944L)), new C0518u(AbstractC0514p.d(4280564563L)));
                        break;
                    case "chill":
                        listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4284128922L)), new C0518u(AbstractC0514p.d(4280505692L)));
                        break;
                    case "focus":
                        listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4285235107L)), new C0518u(AbstractC0514p.d(4281286236L)));
                        break;
                    case "happy":
                        listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4294099278L)), new C0518u(AbstractC0514p.d(4292902970L)));
                        break;
                    case "party":
                        listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4293954108L)), new C0518u(AbstractC0514p.d(4289935915L)));
                        break;
                    case "workout":
                        listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4283719790L)), new C0518u(AbstractC0514p.d(4280165419L)));
                        break;
                    case "intense":
                        listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4288822075L)), new C0518u(AbstractC0514p.d(4281996308L)));
                        break;
                    default:
                        listU = p067r2.m.u(new C0518u(AbstractC0514p.d(4288319400L)), new C0518u(AbstractC0514p.d(4283121246L)));
                        break;
                }
                objL = listU;
                c0127p.f0(objL);
            }
            c0127p.q(false);
            V.q qVarN = androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.f(androidx.compose.foundation.a.a(G2.a.n(androidx.compose.foundation.layout.a.j(qVar, 112), p086x.e.a(24)), new p009c0.C((List) objL, null, 0L, 9187343241974906880L, 0)), false, null, null, aVar, 7), 16);
            C0798w c0798wA = AbstractC0796u.a(AbstractC0785i.f10862d, V.b.f3673p, c0127p, 6);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarN);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, c0798wA);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            String label = moodDef.getLabel();
            D0.J jB = D0.J.b(bVar.f5202i, 0L, p3.l.M(19), I0.y.f1775k, null, null, 0L, 0L, null, null, 16777209);
            long j4 = C0518u.f7295d;
            G.M.b(label, null, j4, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, jB, c0127p, RendererCapabilities.DECODER_SUPPORT_MASK, 0, 65530);
            AbstractC0778b.b(c0127p, androidx.compose.foundation.layout.a.j(V.n.f3688a, 3));
            G.M.b(moodDef.getBlurb(), null, C0518u.c(0.82f, j4), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, D0.J.b(bVar.f5204k, 0L, p3.l.L(11.5d), null, null, null, 0L, 0L, null, null, 16777213), c0127p, RendererCapabilities.DECODER_SUPPORT_MASK, 3120, 55290);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new R3(moodDef, qVar, aVar, i4, 0);
        }
    }

    /* JADX WARN: Failed to calculate best type for var: r16v42 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r16v42 ??, new type: boolean
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v29 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static final void b(V1.j4 r98, V1.S2 r99, p072t.Z r100, J.C0127p r101, int r102) {
        /*
            r6 = r98
            r7 = r99
            r8 = r100
            r5 = r101
            r4 = r102
            r15 = 48
            r14 = 8
            java.lang.String r9 = "state"
            E2.l.e(r9, r6)
            java.lang.String r9 = "vm"
            E2.l.e(r9, r7)
            r9 = 132677223(0x7e87e67, float:3.4981773E-34)
            r5.X(r9)
            r13 = 6
            r9 = r4 & 6
            r11 = 2
            if (r9 != 0) goto L38
            r9 = r4 & 8
            if (r9 != 0) goto L2d
            boolean r9 = r5.g(r6)
            goto L31
        L2d:
            boolean r9 = r5.i(r6)
        L31:
            if (r9 == 0) goto L35
            r9 = 4
            goto L36
        L35:
            r9 = r11
        L36:
            r9 = r9 | r4
            goto L39
        L38:
            r9 = r4
        L39:
            r10 = r4 & 48
            if (r10 != 0) goto L52
            r10 = r4 & 64
            if (r10 != 0) goto L46
            boolean r10 = r5.g(r7)
            goto L4a
        L46:
            boolean r10 = r5.i(r7)
        L4a:
            if (r10 == 0) goto L4f
            r10 = 32
            goto L51
        L4f:
            r10 = 16
        L51:
            r9 = r9 | r10
        L52:
            r10 = r4 & 384(0x180, float:5.38E-43)
            if (r10 != 0) goto L62
            boolean r10 = r5.g(r8)
            if (r10 == 0) goto L5f
            r10 = 256(0x100, float:3.59E-43)
            goto L61
        L5f:
            r10 = 128(0x80, float:1.8E-43)
        L61:
            r9 = r9 | r10
        L62:
            r10 = r9
            r9 = r10 & 147(0x93, float:2.06E-43)
            r3 = 146(0x92, float:2.05E-43)
            if (r9 != r3) goto L77
            boolean r3 = r101.C()
            if (r3 != 0) goto L70
            goto L77
        L70:
            r101.Q()
            r1 = r5
            r2 = r6
            goto L1287
        L77:
            J.Y0 r3 = W1.c.c()
            java.lang.Object r3 = r5.l(r3)
            W1.a r3 = (W1.a) r3
            J.Y0 r9 = W1.c.d()
            java.lang.Object r9 = r5.l(r9)
            W1.b r9 = (W1.b) r9
            J.Y0 r12 = p081v0.AbstractC0871f0.c()
            java.lang.Object r12 = r5.l(r12)
            a0.h r12 = (p001a0.h) r12
            r13 = -673836297(0xffffffffd7d612f7, float:-4.707539E14)
            r5.V(r13)
            java.lang.Object r13 = r101.L()
            r19 = r12
            J.W r12 = J.C0119l.f2024a
            V1.W3 r0 = r6.f4692S
            if (r13 != r12) goto Lb2
            java.lang.String r13 = r0.b()
            J.j0 r13 = J.C0103d.O(r13)
            r5.f0(r13)
        Lb2:
            J.c0 r13 = (J.InterfaceC0102c0) r13
            r101.t()
            r14 = -673834198(0xffffffffd7d61b2a, float:-4.708243E14)
            r5.V(r14)
            java.lang.Object r14 = r101.L()
            java.lang.String r2 = "all"
            if (r14 != r12) goto Lcc
            J.j0 r14 = J.C0103d.O(r2)
            r5.f0(r14)
        Lcc:
            J.c0 r14 = (J.InterfaceC0102c0) r14
            r101.t()
            java.lang.Object r21 = r13.getValue()
            java.lang.String r21 = (java.lang.String) r21
            java.lang.CharSequence r21 = N2.o.b1(r21)
            java.lang.String r1 = r21.toString()
            int r15 = r1.length()
            if (r15 < r11) goto L106
            java.lang.String r15 = r0.b()
            java.lang.CharSequence r15 = N2.o.b1(r15)
            java.lang.String r15 = r15.toString()
            boolean r15 = E2.l.a(r15, r1)
            if (r15 == 0) goto L106
            java.lang.String r15 = r0.c()
            java.lang.String r11 = "idle"
            boolean r11 = E2.l.a(r15, r11)
            if (r11 != 0) goto L106
            r37 = 1
            goto L108
        L106:
            r37 = 0
        L108:
            java.lang.Object r11 = r13.getValue()
            java.lang.String r11 = (java.lang.String) r11
            r15 = -673826824(0xffffffffd7d637f8, float:-4.7107174E14)
            r5.V(r15)
            boolean r15 = r5.g(r1)
            r4 = r10 & 112(0x70, float:1.57E-43)
            r23 = r9
            r9 = 32
            if (r4 == r9) goto L12d
            r9 = r10 & 64
            if (r9 == 0) goto L12b
            boolean r9 = r5.i(r7)
            if (r9 == 0) goto L12b
            goto L12d
        L12b:
            r9 = 0
            goto L12e
        L12d:
            r9 = 1
        L12e:
            r9 = r9 | r15
            java.lang.Object r15 = r101.L()
            r38 = r4
            r4 = 0
            if (r9 != 0) goto L13a
            if (r15 != r12) goto L142
        L13a:
            V1.S3 r15 = new V1.S3
            r15.<init>(r1, r7, r13, r4)
            r5.f0(r15)
        L142:
            D2.e r15 = (D2.e) r15
            r101.t()
            J.C0103d.g(r15, r5, r11)
            java.util.List r1 = r0.f4355c
            java.util.Map r9 = r98.f()
            r11 = -673815389(0xffffffffd7d664a3, float:-4.7145544E14)
            r5.V(r11)
            boolean r1 = r5.g(r1)
            boolean r9 = r5.g(r9)
            r1 = r1 | r9
            java.lang.Object r9 = r101.L()
            if (r1 != 0) goto L167
            if (r9 != r12) goto L191
        L167:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.List r1 = r0.f4355c
            java.util.Iterator r1 = r1.iterator()
        L172:
            boolean r11 = r1.hasNext()
            if (r11 == 0) goto L18e
            java.lang.Object r11 = r1.next()
            java.lang.String r11 = (java.lang.String) r11
            java.util.Map r15 = r98.f()
            java.lang.Object r11 = r15.get(r11)
            com.ar.music.app.data.Track r11 = (com.ar.music.app.data.Track) r11
            if (r11 == 0) goto L172
            r9.add(r11)
            goto L172
        L18e:
            r5.f0(r9)
        L191:
            r1 = r9
            java.util.List r1 = (java.util.List) r1
            r101.t()
            r9 = -673811811(0xffffffffd7d6729d, float:-4.715755E14)
            r5.V(r9)
            boolean r9 = r5.g(r1)
            java.lang.Object r11 = r101.L()
            if (r9 != 0) goto L1a9
            if (r11 != r12) goto L1b0
        L1a9:
            java.util.List r11 = com.ar.music.app.data.ModelsKt.albumsFromTracks(r1)
            r5.f0(r11)
        L1b0:
            r15 = r11
            java.util.List r15 = (java.util.List) r15
            r101.t()
            r9 = -673809378(0xffffffffd7d67c1e, float:-4.7165714E14)
            r5.V(r9)
            boolean r9 = r5.g(r1)
            java.lang.Object r11 = r101.L()
            if (r9 != 0) goto L1c8
            if (r11 != r12) goto L1cf
        L1c8:
            java.util.List r11 = com.ar.music.app.data.ModelsKt.artistsFromTracks(r1)
            r5.f0(r11)
        L1cf:
            java.util.List r11 = (java.util.List) r11
            r101.t()
            java.lang.String r9 = r0.b()
            r4 = -673806636(0xffffffffd7d686d4, float:-4.7174914E14)
            r5.V(r4)
            boolean r4 = r5.g(r9)
            java.util.List r9 = r6.f4701f
            boolean r24 = r5.g(r9)
            r4 = r4 | r24
            r24 = r10
            java.lang.Object r10 = r101.L()
            if (r4 != 0) goto L1fb
            if (r10 != r12) goto L1f5
            goto L1fb
        L1f5:
            r39 = r0
            r27 = r12
            goto L262
        L1fb:
            java.lang.String r4 = r0.b()
            java.lang.CharSequence r4 = N2.o.b1(r4)
            java.lang.String r4 = r4.toString()
            int r10 = r4.length()
            if (r10 != 0) goto L20f
            r10 = 1
            goto L210
        L20f:
            r10 = 0
        L210:
            if (r10 == 0) goto L21a
            r2.t r4 = p067r2.t.f10570d
            r39 = r0
            r10 = r4
        L217:
            r27 = r12
            goto L25f
        L21a:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r9 = r9.iterator()
        L223:
            boolean r25 = r9.hasNext()
            if (r25 == 0) goto L25c
            r39 = r0
            java.lang.Object r0 = r9.next()
            r25 = r0
            com.ar.music.app.data.UserPlaylist r25 = (com.ar.music.app.data.UserPlaylist) r25
            r26 = r9
            java.lang.String r9 = r25.getName()
            r27 = r12
            r12 = 1
            boolean r9 = N2.o.v0(r9, r4, r12)
            if (r9 != 0) goto L24f
            java.lang.String r9 = r25.getDescription()
            boolean r9 = N2.o.v0(r9, r4, r12)
            if (r9 == 0) goto L24d
            goto L24f
        L24d:
            r9 = 0
            goto L250
        L24f:
            r9 = 1
        L250:
            if (r9 == 0) goto L255
            r10.add(r0)
        L255:
            r9 = r26
            r12 = r27
            r0 = r39
            goto L223
        L25c:
            r39 = r0
            goto L217
        L25f:
            r5.f0(r10)
        L262:
            r4 = r10
            java.util.List r4 = (java.util.List) r4
            r101.t()
            int r0 = r1.size()
            int r9 = r15.size()
            int r9 = r9 + r0
            int r0 = r11.size()
            int r0 = r0 + r9
            int r9 = r4.size()
            int r9 = r9 + r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            q2.i r0 = p064q2.a.f(r2, r0)
            int r9 = r1.size()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            java.lang.String r12 = "songs"
            q2.i r9 = p064q2.a.f(r12, r9)
            int r10 = r15.size()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            r25 = r15
            java.lang.String r15 = "albums"
            q2.i r10 = p064q2.a.f(r15, r10)
            int r26 = r11.size()
            r40 = r1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r26)
            r26 = r15
            java.lang.String r15 = "artists"
            q2.i r1 = p064q2.a.f(r15, r1)
            int r28 = r4.size()
            r41 = r2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r28)
            r28 = r15
            java.lang.String r15 = "playlists"
            q2.i r2 = p064q2.a.f(r15, r2)
            q2.i[] r0 = new p064q2.i[]{r0, r9, r10, r1, r2}
            java.util.Map r2 = p067r2.x.o(r0)
            V.n r1 = V.n.f3688a
            V.q r0 = androidx.compose.foundation.layout.a.g(r1)
            p.C0 r9 = p013d1.AbstractC0551d.o(r101)
            V.q r0 = p013d1.AbstractC0551d.r(r0, r9)
            V.q r0 = androidx.compose.foundation.layout.a.m(r0, r8)
            boolean r9 = V1.C0.w(r101)
            if (r9 == 0) goto L2ea
            r9 = 16
            float r10 = (float) r9
            r9 = r10
            goto L2ed
        L2ea:
            r10 = 32
            float r9 = (float) r10
        L2ed:
            r10 = 22
            float r10 = (float) r10
            V.q r0 = androidx.compose.foundation.layout.a.o(r0, r9, r10)
            t.c r9 = p072t.AbstractC0785i.f10861c
            r29 = r15
            V.g r15 = V.b.f3673p
            r42 = r2
            r43 = r4
            r2 = 0
            t.w r4 = p072t.AbstractC0796u.a(r9, r15, r5, r2)
            int r2 = J.C0103d.H(r101)
            J.n0 r8 = r101.y()
            V.q r0 = V.a.d(r5, r0)
            u0.j r30 = p077u0.InterfaceC0812k.f11355c
            r30.getClass()
            r30 = r9
            u0.i r9 = p077u0.C0811j.a()
            r101.Z()
            boolean r31 = r101.B()
            if (r31 == 0) goto L327
            r5.m(r9)
            goto L32a
        L327:
            r101.i0()
        L32a:
            u0.h r9 = p077u0.C0811j.c()
            J.C0103d.V(r9, r5, r4)
            u0.h r4 = p077u0.C0811j.e()
            J.C0103d.V(r4, r5, r8)
            u0.h r4 = p077u0.C0811j.b()
            boolean r8 = r101.B()
            if (r8 != 0) goto L350
            java.lang.Object r8 = r101.L()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r2)
            boolean r8 = E2.l.a(r8, r9)
            if (r8 != 0) goto L353
        L350:
            p046m0.a.h(r2, r5, r2, r4)
        L353:
            u0.h r2 = p077u0.C0811j.d()
            J.C0103d.V(r2, r5, r0)
            r0 = 0
            r2 = 0
            java.lang.String r9 = "Search AR Stream"
            java.lang.String r4 = "Find your next"
            java.lang.String r8 = "favourite."
            r31 = 438(0x1b6, float:6.14E-43)
            r32 = 24
            r44 = r23
            r45 = r30
            r47 = r10
            r46 = r24
            r21 = 32
            r10 = r4
            r48 = r11
            r4 = 2
            r11 = r8
            r50 = r12
            r8 = r19
            r4 = r27
            r12 = r0
            r51 = r13
            r0 = 6
            r13 = r2
            r2 = r14
            r14 = r101
            r56 = r15
            r54 = r25
            r55 = r26
            r52 = r28
            r53 = r29
            r0 = 48
            r15 = r31
            r16 = r32
            V1.C0.q(r9, r10, r11, r12, r13, r14, r15, r16)
            r9 = 18
            float r15 = (float) r9
            V.q r9 = androidx.compose.foundation.layout.a.j(r1, r15)
            p072t.AbstractC0778b.b(r5, r9)
            x.d r9 = p086x.e.a(r47)
            V.q r10 = androidx.compose.foundation.layout.a.i(r1)
            V.q r10 = G2.a.n(r10, r9)
            boolean r11 = r3.f()
            if (r11 == 0) goto L3c0
            int r11 = p009c0.C0518u.f7300i
            long r11 = p009c0.AbstractC0514p.w()
            r13 = 1034147594(0x3da3d70a, float:0.08)
        L3bb:
            long r11 = p009c0.C0518u.c(r13, r11)
            goto L3ca
        L3c0:
            int r11 = p009c0.C0518u.f7300i
            long r11 = p009c0.AbstractC0514p.w()
            r13 = 1061662228(0x3f47ae14, float:0.78)
            goto L3bb
        L3ca:
            V.q r10 = androidx.compose.foundation.a.c(r11, r10)
            r14 = 1
            float r11 = (float) r14
            if (r37 == 0) goto L3dd
            long r12 = r3.a()
            r14 = 1056964608(0x3f000000, float:0.5)
            long r12 = p009c0.C0518u.c(r14, r12)
            goto L3df
        L3dd:
            long r12 = r3.f5178g
        L3df:
            V.q r9 = p013d1.S.d(r10, r11, r12, r9)
            r10 = 15
            float r10 = (float) r10
            V.q r9 = androidx.compose.foundation.layout.a.o(r9, r15, r10)
            V.h r14 = V.b.f3671n
            t.g0 r10 = p072t.AbstractC0785i.f10859a
            t.e0 r0 = p072t.d0.b(r10, r14, r5, r0)
            int r10 = J.C0103d.H(r101)
            J.n0 r11 = r101.y()
            V.q r9 = V.a.d(r5, r9)
            u0.i r12 = p077u0.C0811j.a()
            r101.Z()
            boolean r13 = r101.B()
            if (r13 == 0) goto L40f
            r5.m(r12)
            goto L412
        L40f:
            r101.i0()
        L412:
            u0.h r12 = p077u0.C0811j.c()
            J.C0103d.V(r12, r5, r0)
            u0.h r0 = p077u0.C0811j.e()
            J.C0103d.V(r0, r5, r11)
            u0.h r0 = p077u0.C0811j.b()
            boolean r11 = r101.B()
            if (r11 != 0) goto L438
            java.lang.Object r11 = r101.L()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            boolean r11 = E2.l.a(r11, r12)
            if (r11 != 0) goto L43b
        L438:
            p046m0.a.h(r10, r5, r10, r0)
        L43b:
            u0.h r0 = p077u0.C0811j.d()
            J.C0103d.V(r0, r5, r9)
            i0.f r9 = android.support.v4.media.session.b.Q()
            long r12 = r3.a()
            r0 = 21
            float r0 = (float) r0
            V.q r11 = androidx.compose.foundation.layout.a.t(r1, r0)
            r0 = 432(0x1b0, float:6.05E-43)
            r10 = 0
            r57 = r14
            r36 = 1
            r14 = r101
            r6 = r15
            r15 = r0
            G.AbstractC0078n.a(r9, r10, r11, r12, r14, r15)
            r0 = 12
            float r15 = (float) r0
            V.q r9 = androidx.compose.foundation.layout.a.x(r1, r15)
            p072t.AbstractC0778b.b(r5, r9)
            r58 = 1065353216(0x3f800000, float:1.0)
            V.q r9 = p072t.f0.c(r58)
            V.i r13 = V.b.f3661d
            r14 = 0
            s0.H r10 = p072t.AbstractC0790n.e(r13, r14)
            int r11 = J.C0103d.H(r101)
            J.n0 r12 = r101.y()
            V.q r9 = V.a.d(r5, r9)
            u0.i r0 = p077u0.C0811j.a()
            r101.Z()
            boolean r16 = r101.B()
            if (r16 == 0) goto L493
            r5.m(r0)
            goto L496
        L493:
            r101.i0()
        L496:
            u0.h r0 = p077u0.C0811j.c()
            J.C0103d.V(r0, r5, r10)
            u0.h r0 = p077u0.C0811j.e()
            J.C0103d.V(r0, r5, r12)
            u0.h r0 = p077u0.C0811j.b()
            boolean r10 = r101.B()
            if (r10 != 0) goto L4bc
            java.lang.Object r10 = r101.L()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r11)
            boolean r10 = E2.l.a(r10, r12)
            if (r10 != 0) goto L4bf
        L4bc:
            p046m0.a.h(r11, r5, r11, r0)
        L4bf:
            u0.h r0 = p077u0.C0811j.d()
            J.C0103d.V(r0, r5, r9)
            r0 = -1924999873(0xffffffff8d42d53f, float:-6.003755E-31)
            r5.V(r0)
            java.lang.Object r0 = r51.getValue()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 != 0) goto L4db
            r12 = r36
            goto L4dc
        L4db:
            r12 = r14
        L4dc:
            if (r12 == 0) goto L530
            D0.J r16 = r44.a()
            r0 = 16
            long r19 = p3.l.M(r0)
            r28 = 0
            r29 = 0
            r17 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r30 = 16777213(0xfffffd, float:2.3509883E-38)
            D0.J r29 = D0.J.b(r16, r17, r19, r21, r22, r23, r24, r26, r28, r29, r30)
            long r11 = r3.d()
            r31 = 6
            java.lang.String r9 = "Search songs, artists, albums…"
            r10 = 0
            r16 = 0
            r0 = r13
            r59 = r14
            r13 = r16
            r16 = 0
            r60 = r15
            r15 = r16
            r17 = 0
            r18 = 0
            r20 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r32 = 0
            r33 = 65530(0xfffa, float:9.1827E-41)
            r30 = r101
            G.M.b(r9, r10, r11, r13, r15, r16, r17, r18, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            goto L535
        L530:
            r0 = r13
            r59 = r14
            r60 = r15
        L535:
            r101.t()
            java.lang.Object r9 = r51.getValue()
            java.lang.String r9 = (java.lang.String) r9
            long r11 = r3.b()
            r10 = 16
            long r13 = p3.l.M(r10)
            I0.l r17 = r44.e()
            I0.y r10 = I0.y.f1769e
            I0.y r15 = p046m0.d.Q()
            D0.J r25 = new D0.J
            r20 = 0
            r21 = 0
            r16 = 0
            r18 = 0
            r23 = 16777176(0xffffd8, float:2.3509831E-38)
            r10 = r25
            r10.<init>(r11, r13, r15, r16, r17, r18, r20, r21, r23)
            c0.S r15 = new c0.S
            long r10 = r3.a()
            r15.<init>(r10)
            y.a0 r14 = new y.a0
            r10 = 119(0x77, float:1.67E-43)
            r11 = 3
            r14.<init>(r11, r10)
            r10 = -1924975498(0xffffffff8d433476, float:-6.015216E-31)
            r5.V(r10)
            r13 = r38
            r11 = 32
            if (r13 == r11) goto L58f
            r10 = r46 & 64
            if (r10 == 0) goto L58c
            boolean r10 = r5.i(r7)
            if (r10 == 0) goto L58c
            goto L58f
        L58c:
            r12 = r59
            goto L591
        L58f:
            r12 = r36
        L591:
            boolean r10 = r5.i(r8)
            r10 = r10 | r12
            java.lang.Object r12 = r101.L()
            if (r10 != 0) goto L5a2
            if (r12 != r4) goto L59f
            goto L5a2
        L59f:
            r10 = r51
            goto L5ac
        L5a2:
            V1.D3 r12 = new V1.D3
            r10 = r51
            r12.<init>(r10, r7, r8)
            r5.f0(r12)
        L5ac:
            D2.c r12 = (D2.c) r12
            r101.t()
            r38 = r13
            y.Z r13 = new y.Z
            r11 = 47
            r51 = r6
            r6 = 0
            r13.<init>(r6, r12, r11)
            V.q r11 = androidx.compose.foundation.layout.a.i(r1)
            r12 = -1924991639(0xffffffff8d42f569, float:-6.0076267E-31)
            r5.V(r12)
            java.lang.Object r12 = r101.L()
            if (r12 != r4) goto L5d7
            V1.a3 r12 = new V1.a3
            r6 = 2
            r12.<init>(r10, r2, r6)
            r5.f0(r12)
            goto L5d8
        L5d7:
            r6 = 2
        L5d8:
            D2.c r12 = (D2.c) r12
            r49 = r10
            r10 = r12
            r101.t()
            r24 = 0
            r26 = 102236592(0x61801b0, float:2.8589262E-35)
            r12 = 0
            r16 = 0
            r23 = r13
            r6 = r38
            r13 = r16
            r17 = 1
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r27 = 0
            r28 = 48664(0xbe18, float:6.8193E-41)
            r16 = r14
            r14 = r25
            r25 = r15
            r15 = r16
            r16 = r23
            r23 = r25
            r25 = r101
            p090y.AbstractC0931k.a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r101.s()
            r9 = 1226984594(0x49224c92, float:664777.1)
            r5.V(r9)
            java.lang.Object r9 = r49.getValue()
            java.lang.String r9 = (java.lang.String) r9
            int r9 = r9.length()
            if (r9 <= 0) goto L628
            r12 = r36
            goto L62a
        L628:
            r12 = r59
        L62a:
            if (r12 == 0) goto L6c4
            i0.f r9 = p046m0.d.M()
            r15 = 32
            float r14 = (float) r15
            r10 = 16
            float r13 = (float) r10
            long r10 = r3.d()
            r12 = 1226988600(0x49225c38, float:665027.5)
            r5.V(r12)
            if (r6 == r15) goto L650
            r12 = r46 & 64
            if (r12 == 0) goto L64d
            boolean r12 = r5.i(r7)
            if (r12 == 0) goto L64d
            goto L650
        L64d:
            r12 = r59
            goto L652
        L650:
            r12 = r36
        L652:
            boolean r16 = r5.i(r8)
            r12 = r12 | r16
            java.lang.Object r15 = r101.L()
            if (r12 != 0) goto L676
            if (r15 != r4) goto L661
            goto L676
        L661:
            r61 = r0
            r62 = r1
            r34 = r2
            r65 = r3
            r66 = r6
            r16 = r14
            r63 = r41
            r64 = r42
            r22 = 12
            r6 = r4
            r14 = r5
            goto L69c
        L676:
            V1.o0 r15 = new V1.o0
            r12 = 4
            r61 = r0
            r22 = 12
            r0 = r15
            r62 = r1
            r1 = r99
            r34 = r2
            r63 = r41
            r64 = r42
            r2 = r8
            r65 = r3
            r3 = r49
            r66 = r6
            r6 = r4
            r4 = r34
            r16 = r14
            r14 = r5
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r14.f0(r15)
        L69c:
            r0 = r15
            D2.a r0 = (D2.a) r0
            r101.t()
            c0.u r17 = p009c0.C0518u.a(r10)
            r1 = 0
            r18 = 0
            r11 = 0
            java.lang.String r12 = "Clear search"
            r2 = 0
            r20 = 819465216(0x30d80c00, float:1.5719479E-9)
            r21 = 52
            r10 = r0
            r0 = r13
            r13 = r2
            r5 = r14
            r2 = r16
            r14 = r1
            r4 = 32
            r15 = r2
            r16 = r0
            r19 = r101
            V1.C0.k(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            goto L6d7
        L6c4:
            r61 = r0
            r62 = r1
            r34 = r2
            r65 = r3
            r66 = r6
            r63 = r41
            r64 = r42
            r22 = 12
            r6 = r4
            r4 = 32
        L6d7:
            r101.t()
            r3 = 6
            float r0 = (float) r3
            r2 = r62
            V.q r0 = androidx.compose.foundation.layout.a.x(r2, r0)
            p072t.AbstractC0778b.b(r5, r0)
            r0 = 10
            float r1 = (float) r0
            x.d r0 = p086x.e.a(r1)
            V.q r0 = G2.a.n(r2, r0)
            r15 = r65
            long r9 = r15.f5181j
            V.q r16 = androidx.compose.foundation.a.c(r9, r0)
            r0 = 1227008695(0x4922aab7, float:666283.44)
            r5.V(r0)
            r0 = r66
            if (r0 == r4) goto L70f
            r9 = r46 & 64
            if (r9 == 0) goto L70d
            boolean r9 = r5.i(r7)
            if (r9 == 0) goto L70d
            goto L70f
        L70d:
            r9 = 0
            goto L710
        L70f:
            r9 = 1
        L710:
            boolean r10 = r5.i(r8)
            r9 = r9 | r10
            java.lang.Object r10 = r101.L()
            if (r9 != 0) goto L721
            if (r10 != r6) goto L71e
            goto L721
        L71e:
            r13 = r49
            goto L72b
        L721:
            V1.P0 r10 = new V1.P0
            r13 = r49
            r10.<init>(r13, r7, r8)
            r5.f0(r10)
        L72b:
            r20 = r10
            D2.a r20 = (D2.a) r20
            r101.t()
            r18 = 0
            r19 = 0
            r17 = 0
            r21 = 7
            V.q r9 = androidx.compose.foundation.a.f(r16, r17, r18, r19, r20, r21)
            r14 = 7
            float r10 = (float) r14
            r11 = r60
            V.q r9 = androidx.compose.foundation.layout.a.o(r9, r11, r10)
            r10 = r61
            r11 = 0
            s0.H r10 = p072t.AbstractC0790n.e(r10, r11)
            int r12 = J.C0103d.H(r101)
            J.n0 r3 = r101.y()
            V.q r9 = V.a.d(r5, r9)
            u0.i r4 = p077u0.C0811j.a()
            r101.Z()
            boolean r16 = r101.B()
            if (r16 == 0) goto L76a
            r5.m(r4)
            goto L76d
        L76a:
            r101.i0()
        L76d:
            u0.h r4 = p077u0.C0811j.c()
            J.C0103d.V(r4, r5, r10)
            u0.h r4 = p077u0.C0811j.e()
            J.C0103d.V(r4, r5, r3)
            u0.h r3 = p077u0.C0811j.b()
            boolean r4 = r101.B()
            if (r4 != 0) goto L793
            java.lang.Object r4 = r101.L()
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
            boolean r4 = E2.l.a(r4, r10)
            if (r4 != 0) goto L796
        L793:
            p046m0.a.h(r12, r5, r12, r3)
        L796:
            u0.h r3 = p077u0.C0811j.d()
            J.C0103d.V(r3, r5, r9)
            long r70 = p3.l.M(r22)
            r79 = 0
            r80 = 0
            r4 = r44
            D0.J r3 = r4.f5205l
            r68 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r77 = 0
            r81 = 16777213(0xfffffd, float:2.3509883E-38)
            r67 = r3
            D0.J r29 = D0.J.b(r67, r68, r70, r72, r73, r74, r75, r77, r79, r80, r81)
            long r9 = r15.a()
            r3 = r11
            r11 = r9
            r28 = 0
            r31 = 6
            java.lang.String r9 = "Search"
            r10 = 0
            r16 = 0
            r49 = r13
            r13 = r16
            r16 = 0
            r65 = r15
            r15 = r16
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r32 = 0
            r33 = 65530(0xfffa, float:9.1827E-41)
            r30 = r101
            G.M.b(r9, r10, r11, r13, r15, r16, r17, r18, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r101.s()
            r101.s()
            r9 = r47
            V.q r9 = androidx.compose.foundation.layout.a.j(r2, r9)
            p072t.AbstractC0778b.b(r5, r9)
            r15 = 28
            r9 = 54
            if (r37 != 0) goto Lc2f
            r10 = 1062695532(0x3f57726c, float:0.8415897)
            r5.V(r10)
            V.q r10 = androidx.compose.foundation.layout.a.i(r2)
            t.d r11 = p072t.AbstractC0785i.a()
            r12 = r57
            t.e0 r9 = p072t.d0.b(r11, r12, r5, r9)
            int r11 = J.C0103d.H(r101)
            J.n0 r12 = r101.y()
            V.q r10 = V.a.d(r5, r10)
            u0.i r13 = p077u0.C0811j.a()
            r101.Z()
            boolean r14 = r101.B()
            if (r14 == 0) goto L839
            r5.m(r13)
            goto L83c
        L839:
            r101.i0()
        L83c:
            u0.h r13 = p077u0.C0811j.c()
            J.C0103d.V(r13, r5, r9)
            u0.h r9 = p077u0.C0811j.e()
            J.C0103d.V(r9, r5, r12)
            u0.h r9 = p077u0.C0811j.b()
            boolean r12 = r101.B()
            if (r12 != 0) goto L862
            java.lang.Object r12 = r101.L()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            boolean r12 = E2.l.a(r12, r13)
            if (r12 != 0) goto L865
        L862:
            p046m0.a.h(r11, r5, r11, r9)
        L865:
            u0.h r9 = p077u0.C0811j.d()
            J.C0103d.V(r9, r5, r10)
            r13 = r45
            r14 = r56
            t.w r9 = p072t.AbstractC0796u.a(r13, r14, r5, r3)
            int r10 = J.C0103d.H(r101)
            J.n0 r11 = r101.y()
            V.q r12 = V.a.d(r5, r2)
            u0.i r13 = p077u0.C0811j.a()
            r101.Z()
            boolean r16 = r101.B()
            if (r16 == 0) goto L891
            r5.m(r13)
            goto L894
        L891:
            r101.i0()
        L894:
            u0.h r13 = p077u0.C0811j.c()
            J.C0103d.V(r13, r5, r9)
            u0.h r9 = p077u0.C0811j.e()
            J.C0103d.V(r9, r5, r11)
            u0.h r9 = p077u0.C0811j.b()
            boolean r11 = r101.B()
            if (r11 != 0) goto L8ba
            java.lang.Object r11 = r101.L()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r10)
            boolean r11 = E2.l.a(r11, r13)
            if (r11 != 0) goto L8bd
        L8ba:
            p046m0.a.h(r10, r5, r10, r9)
        L8bd:
            u0.h r9 = p077u0.C0811j.d()
            J.C0103d.V(r9, r5, r12)
            r9 = 0
            r10 = 0
            java.lang.String r11 = "Pick up where you left off"
            r12 = 6
            r13 = 6
            r82 = r0
            r0 = r11
            r11 = r1
            r1 = r9
            r9 = r2
            r2 = r10
            r10 = 6
            r3 = r101
            r44 = r4
            r4 = r12
            r12 = r5
            r5 = r13
            V1.C0.i(r0, r1, r2, r3, r4, r5)
            r0 = 4
            float r0 = (float) r0
            V.q r0 = androidx.compose.foundation.layout.a.j(r9, r0)
            p072t.AbstractC0778b.b(r12, r0)
            D0.J r29 = r44.c()
            long r0 = r65.b()
            r4 = r11
            r5 = r12
            r11 = r0
            r28 = 0
            r31 = 6
            java.lang.String r0 = "Recent searches"
            r3 = r9
            r9 = r0
            r0 = 0
            r2 = r10
            r10 = r0
            r0 = 0
            r83 = r14
            r13 = r0
            r0 = 0
            r1 = r15
            r15 = r0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r32 = 0
            r33 = 65530(0xfffa, float:9.1827E-41)
            r30 = r101
            G.M.b(r9, r10, r11, r13, r15, r16, r17, r18, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r101.s()
            r0 = 1227032744(0x492308a8, float:667786.5)
            r5.V(r0)
            com.ar.music.app.data.LibrarySnapshot r0 = r98.c()
            java.util.List r0 = r0.getRecentSearches()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L97b
            r0 = 1227034882(0x49231102, float:667920.1)
            r5.V(r0)
            r15 = r82
            r0 = 32
            if (r15 == r0) goto L951
            r9 = r46 & 64
            if (r9 == 0) goto L94f
            boolean r9 = r5.i(r7)
            if (r9 == 0) goto L94f
            goto L951
        L94f:
            r9 = 0
            goto L952
        L951:
            r9 = 1
        L952:
            java.lang.Object r10 = r101.L()
            if (r9 != 0) goto L95a
            if (r10 != r6) goto L964
        L95a:
            V1.h3 r10 = new V1.h3
            r9 = 24
            r10.<init>(r7, r9)
            r5.f0(r10)
        L964:
            D2.a r10 = (D2.a) r10
            r101.t()
            r13 = 0
            r14 = 0
            java.lang.String r9 = "Clear all"
            r11 = 0
            r12 = 0
            r16 = 6
            r17 = 60
            r84 = r15
            r15 = r101
            V1.C0.t(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            goto L97f
        L97b:
            r84 = r82
            r0 = 32
        L97f:
            r101.t()
            r101.s()
            V.q r9 = androidx.compose.foundation.layout.a.j(r3, r4)
            p072t.AbstractC0778b.b(r5, r9)
            com.ar.music.app.data.LibrarySnapshot r9 = r98.c()
            java.util.List r9 = r9.getRecentSearches()
            boolean r9 = r9.isEmpty()
            if (r9 == 0) goto L9df
            r9 = 1063294018(0x3f609442, float:0.87726223)
            r5.V(r9)
            D0.J r29 = r44.b()
            long r11 = r65.d()
            r28 = 0
            r31 = 6
            java.lang.String r9 = "Nothing yet — try a song, an artist, or a mood."
            r10 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r32 = 0
            r33 = 65530(0xfffa, float:9.1827E-41)
            r30 = r101
            G.M.b(r9, r10, r11, r13, r15, r16, r17, r18, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r101.t()
            r85 = r3
            r35 = r4
            r2 = 8
            r4 = r0
            r3 = r1
            r1 = r5
        L9dc:
            r0 = 26
            goto La27
        L9df:
            r9 = 1063427597(0x3f629e0d, float:0.88522416)
            r5.V(r9)
            r15 = 8
            float r9 = (float) r15
            t.f r10 = p072t.AbstractC0785i.h(r9)
            t.f r11 = p072t.AbstractC0785i.h(r9)
            V1.p r9 = new V1.p
            r12 = 7
            r14 = r0
            r0 = r9
            r13 = r1
            r1 = r98
            r2 = r99
            r85 = r3
            r3 = r8
            r35 = r4
            r4 = r49
            r14 = r5
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r0 = 1225611789(0x490d5a0d, float:578976.8)
            R.a r0 = R.f.b(r0, r9, r14)
            r1 = 0
            r2 = 0
            r9 = 0
            r12 = 0
            r17 = 1573296(0x1801b0, float:2.204657E-39)
            r18 = 57
            r3 = r13
            r13 = r1
            r1 = r14
            r4 = 32
            r14 = r2
            r2 = r15
            r15 = r0
            r16 = r101
            p072t.I.a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r101.t()
            goto L9dc
        La27:
            float r5 = (float) r0
            r15 = r85
            V.q r9 = androidx.compose.foundation.layout.a.j(r15, r5)
            p072t.AbstractC0778b.b(r1, r9)
            r12 = 0
            r13 = 0
            java.lang.String r9 = "What people are looking for"
            java.lang.String r10 = "Trending searches"
            r11 = 0
            r16 = 54
            r17 = 28
            r14 = r101
            r0 = r15
            r15 = r16
            r16 = r17
            V1.C0.r(r9, r10, r11, r12, r13, r14, r15, r16)
            float r2 = (float) r2
            t.f r10 = p072t.AbstractC0785i.h(r2)
            t.f r11 = p072t.AbstractC0785i.h(r2)
            V1.U3 r2 = new V1.U3
            r15 = r49
            r14 = 1
            r2.<init>(r7, r8, r15, r14)
            r9 = 1535854129(0x5b8b4631, float:7.84044E16)
            R.a r2 = R.f.b(r9, r2, r1)
            r13 = 0
            r16 = 0
            r9 = 0
            r12 = 0
            r17 = 1573296(0x1801b0, float:2.204657E-39)
            r18 = 57
            r3 = r14
            r14 = r16
            r3 = r15
            r15 = r2
            r16 = r101
            p072t.I.a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            V.q r2 = androidx.compose.foundation.layout.a.j(r0, r5)
            p072t.AbstractC0778b.b(r1, r2)
            r12 = 0
            r13 = 0
            java.lang.String r9 = "Browse by mood and genre"
            java.lang.String r10 = "Categories"
            r11 = 0
            r15 = 54
            r16 = 28
            r14 = r101
            V1.C0.r(r9, r10, r11, r12, r13, r14, r15, r16)
            java.util.Map r2 = com.ar.music.app.data.ModelsKt.getMOOD_DEFS()
            java.util.Collection r2 = r2.values()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r2 = r2.iterator()
        La9c:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto Lab9
            java.lang.Object r9 = r2.next()
            r10 = r9
            com.ar.music.app.data.MoodDef r10 = (com.ar.music.app.data.MoodDef) r10
            java.lang.String r10 = r10.getId()
            java.lang.String r11 = "normal"
            boolean r10 = E2.l.a(r10, r11)
            if (r10 != 0) goto La9c
            r5.add(r9)
            goto La9c
        Lab9:
            t.f r2 = p072t.AbstractC0785i.h(r35)
            r14 = r83
            r15 = 6
            t.w r2 = p072t.AbstractC0796u.a(r2, r14, r1, r15)
            int r9 = J.C0103d.H(r101)
            J.n0 r10 = r101.y()
            V.q r11 = V.a.d(r1, r0)
            u0.j r12 = p077u0.InterfaceC0812k.f11355c
            r12.getClass()
            u0.i r12 = p077u0.C0811j.a()
            r101.Z()
            boolean r13 = r101.B()
            if (r13 == 0) goto Lae6
            r1.m(r12)
            goto Lae9
        Lae6:
            r101.i0()
        Lae9:
            u0.h r12 = p077u0.C0811j.c()
            J.C0103d.V(r12, r1, r2)
            u0.h r2 = p077u0.C0811j.e()
            J.C0103d.V(r2, r1, r10)
            u0.h r2 = p077u0.C0811j.b()
            boolean r10 = r101.B()
            if (r10 != 0) goto Lb0f
            java.lang.Object r10 = r101.L()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r9)
            boolean r10 = E2.l.a(r10, r12)
            if (r10 != 0) goto Lb12
        Lb0f:
            p046m0.a.h(r9, r1, r9, r2)
        Lb12:
            u0.h r2 = p077u0.C0811j.d()
            J.C0103d.V(r2, r1, r11)
            r2 = 1227079016(0x4923bd68, float:670678.5)
            r1.V(r2)
            r2 = 2
            java.util.ArrayList r2 = p067r2.l.C(r2, r5)
            java.util.Iterator r2 = r2.iterator()
        Lb28:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto Lc13
            java.lang.Object r5 = r2.next()
            java.util.List r5 = (java.util.List) r5
            V.q r9 = androidx.compose.foundation.layout.a.i(r0)
            t.f r10 = p072t.AbstractC0785i.h(r35)
            V.h r11 = V.b.f3670m
            t.e0 r10 = p072t.d0.b(r10, r11, r1, r15)
            int r11 = J.C0103d.H(r101)
            J.n0 r12 = r101.y()
            V.q r9 = V.a.d(r1, r9)
            u0.j r13 = p077u0.InterfaceC0812k.f11355c
            r13.getClass()
            u0.i r13 = p077u0.C0811j.a()
            r101.Z()
            boolean r14 = r101.B()
            if (r14 == 0) goto Lb64
            r1.m(r13)
            goto Lb67
        Lb64:
            r101.i0()
        Lb67:
            u0.h r13 = p077u0.C0811j.c()
            J.C0103d.V(r13, r1, r10)
            u0.h r10 = p077u0.C0811j.e()
            J.C0103d.V(r10, r1, r12)
            u0.h r10 = p077u0.C0811j.b()
            boolean r12 = r101.B()
            if (r12 != 0) goto Lb8d
            java.lang.Object r12 = r101.L()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r11)
            boolean r12 = E2.l.a(r12, r13)
            if (r12 != 0) goto Lb90
        Lb8d:
            p046m0.a.h(r11, r1, r11, r10)
        Lb90:
            u0.h r10 = p077u0.C0811j.d()
            J.C0103d.V(r10, r1, r9)
            r9 = 607468223(0x24353abf, float:3.929788E-17)
            r1.V(r9)
            java.util.Iterator r9 = r5.iterator()
        Lba1:
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Lbef
            java.lang.Object r10 = r9.next()
            com.ar.music.app.data.MoodDef r10 = (com.ar.music.app.data.MoodDef) r10
            V.q r11 = p072t.f0.c(r58)
            r12 = 2131423626(0x7f0af18a, float:1.846876E38)
            r1.V(r12)
            boolean r12 = r1.g(r10)
            r13 = r84
            if (r13 == r4) goto Lbcc
            r14 = r46 & 64
            if (r14 == 0) goto Lbca
            boolean r14 = r1.i(r7)
            if (r14 == 0) goto Lbca
            goto Lbcc
        Lbca:
            r14 = 0
            goto Lbcd
        Lbcc:
            r14 = 1
        Lbcd:
            r12 = r12 | r14
            boolean r14 = r1.i(r8)
            r12 = r12 | r14
            java.lang.Object r14 = r101.L()
            if (r12 != 0) goto Lbdb
            if (r14 != r6) goto Lbe3
        Lbdb:
            V1.o0 r14 = new V1.o0
            r14.<init>(r10, r7, r8, r3)
            r1.f0(r14)
        Lbe3:
            D2.a r14 = (D2.a) r14
            r101.t()
            r12 = 0
            a(r10, r11, r14, r1, r12)
            r84 = r13
            goto Lba1
        Lbef:
            r13 = r84
            r12 = 0
            r101.t()
            r9 = 607477843(0x24356053, float:3.932971E-17)
            r1.V(r9)
            int r5 = r5.size()
            r9 = 1
            if (r5 != r9) goto Lc09
            V.q r5 = p072t.f0.c(r58)
            p072t.AbstractC0778b.b(r1, r5)
        Lc09:
            r101.t()
            r101.s()
            r84 = r13
            goto Lb28
        Lc13:
            r13 = r84
            r12 = 0
            r101.t()
            r101.s()
            r2 = 28
            float r3 = (float) r2
            V.q r2 = androidx.compose.foundation.layout.a.j(r0, r3)
            p072t.AbstractC0778b.b(r1, r2)
            r101.t()
            r8 = 1
            r2 = r98
            r5 = r13
            goto L1248
        Lc2f:
            r35 = r1
            r10 = r3
            r44 = r4
            r1 = r5
            r13 = r45
            r3 = r49
            r14 = r56
            r12 = r57
            r4 = 32
            r15 = 6
            r5 = r0
            r0 = r2
            r2 = 8
            r11 = 1065321418(0x3f7f83ca, float:0.9981047)
            r1.V(r11)
            int r11 = r40.size()
            float r4 = (float) r2
            t.f r10 = p072t.AbstractC0785i.h(r4)
            t.e0 r9 = p072t.d0.b(r10, r12, r1, r9)
            int r10 = J.C0103d.H(r101)
            J.n0 r12 = r101.y()
            V.q r15 = V.a.d(r1, r0)
            u0.i r2 = p077u0.C0811j.a()
            r101.Z()
            boolean r16 = r101.B()
            if (r16 == 0) goto Lc74
            r1.m(r2)
            goto Lc77
        Lc74:
            r101.i0()
        Lc77:
            u0.h r2 = p077u0.C0811j.c()
            J.C0103d.V(r2, r1, r9)
            u0.h r2 = p077u0.C0811j.e()
            J.C0103d.V(r2, r1, r12)
            u0.h r2 = p077u0.C0811j.b()
            boolean r9 = r101.B()
            if (r9 != 0) goto Lc9d
            java.lang.Object r9 = r101.L()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            boolean r9 = E2.l.a(r9, r12)
            if (r9 != 0) goto Lca0
        Lc9d:
            p046m0.a.h(r10, r1, r10, r2)
        Lca0:
            u0.h r2 = p077u0.C0811j.d()
            J.C0103d.V(r2, r1, r15)
            r2 = 1
            if (r11 != r2) goto Lcad
            java.lang.String r2 = "result"
            goto Lcaf
        Lcad:
            java.lang.String r2 = "results"
        Lcaf:
            java.lang.String r9 = r39.b()
            java.lang.CharSequence r9 = N2.o.b1(r9)
            java.lang.String r9 = r9.toString()
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r11)
            java.lang.String r15 = " "
            r10.append(r15)
            r10.append(r2)
            java.lang.String r2 = " for “"
            r10.append(r2)
            r10.append(r9)
            java.lang.String r2 = "”"
            r10.append(r2)
            java.lang.String r9 = r10.toString()
            D0.J r19 = r44.a()
            I0.y r24 = p046m0.d.Q()
            r31 = 0
            r32 = 0
            r20 = 0
            r22 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r33 = 16777211(0xfffffb, float:2.350988E-38)
            D0.J r29 = D0.J.b(r19, r20, r22, r24, r25, r26, r27, r29, r31, r32, r33)
            long r11 = r65.b()
            r28 = 0
            r31 = 0
            r10 = 0
            r16 = 0
            r86 = r13
            r87 = r14
            r13 = r16
            r16 = 0
            r88 = r15
            r15 = r16
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r32 = 0
            r33 = 65530(0xfffa, float:9.1827E-41)
            r30 = r101
            G.M.b(r9, r10, r11, r13, r15, r16, r17, r18, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            java.lang.String r9 = r39.c()
            java.lang.String r15 = "loading"
            boolean r9 = E2.l.a(r9, r15)
            java.lang.String r13 = "ready"
            if (r9 == 0) goto Ld7f
            r9 = -614197516(0xffffffffdb6416f4, float:-6.420153E16)
            r1.V(r9)
            D0.J r29 = r44.b()
            long r11 = r65.d()
            r28 = 0
            r31 = 6
            java.lang.String r9 = "· Searching AR Stream…"
            r10 = 0
            r16 = 0
            r89 = r13
            r13 = r16
            r16 = 0
            r90 = r15
            r15 = r16
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r32 = 0
            r33 = 65530(0xfffa, float:9.1827E-41)
            r30 = r101
            G.M.b(r9, r10, r11, r13, r15, r16, r17, r18, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r101.t()
            r91 = r65
            r92 = r89
            goto Lde7
        Ld7f:
            r89 = r13
            r90 = r15
            java.lang.String r9 = r39.c()
            r15 = r89
            boolean r9 = E2.l.a(r9, r15)
            if (r9 == 0) goto Ldda
            r9 = -614058109(0xffffffffdb663783, float:-6.480028E16)
            r1.V(r9)
            int r9 = r40.size()
            java.lang.String r10 = "· "
            java.lang.String r11 = " songs on AR Stream"
            java.lang.String r9 = B.j.j(r10, r11, r9)
            D0.J r29 = r44.b()
            r28 = 0
            r31 = 0
            r10 = 0
            r13 = r65
            long r11 = r13.f5182k
            r16 = 0
            r91 = r13
            r13 = r16
            r16 = 0
            r92 = r15
            r15 = r16
            r17 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r24 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r32 = 0
            r33 = 65530(0xfffa, float:9.1827E-41)
            r30 = r101
            G.M.b(r9, r10, r11, r13, r15, r16, r17, r18, r20, r21, r22, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33)
            r101.t()
            goto Lde7
        Ldda:
            r92 = r15
            r91 = r65
            r9 = -613941828(0xffffffffdb67fdbc, float:-6.5299704E16)
            r1.V(r9)
            r101.t()
        Lde7:
            r101.s()
            r9 = 14
            float r15 = (float) r9
            V.q r9 = androidx.compose.foundation.layout.a.j(r0, r15)
            p072t.AbstractC0778b.b(r1, r9)
            t.f r10 = p072t.AbstractC0785i.h(r4)
            t.f r11 = p072t.AbstractC0785i.h(r4)
            V1.p r9 = new V1.p
            r19 = r8
            r12 = r34
            r13 = r44
            r8 = r64
            r14 = r91
            r9.<init>(r14, r12, r13, r8)
            r12 = 2077105736(0x7bce1e48, float:2.1404547E36)
            R.a r16 = R.f.b(r12, r9, r1)
            r17 = 0
            r18 = 0
            r9 = 0
            r12 = 0
            r20 = 1573296(0x1801b0, float:2.204657E-39)
            r21 = 57
            r22 = r34
            r93 = r13
            r13 = r17
            r94 = r14
            r14 = r18
            r95 = r15
            r15 = r16
            r16 = r101
            r17 = r20
            r18 = r21
            p072t.I.a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r9 = r51
            V.q r9 = androidx.compose.foundation.layout.a.j(r0, r9)
            p072t.AbstractC0778b.b(r1, r9)
            java.lang.String r9 = r39.c()
            java.lang.String r10 = "error"
            boolean r9 = E2.l.a(r9, r10)
            if (r9 == 0) goto Lea4
            r2 = 1142813290(0x441df26a, float:631.7877)
            r1.V(r2)
            java.lang.String r2 = r39.a()
            if (r2 != 0) goto Le57
            java.lang.String r2 = "Check your connection and try again."
        Le57:
            r10 = r2
            r2 = 1142820507(0x441e0e9b, float:632.2282)
            r1.V(r2)
            r2 = 32
            if (r5 == r2) goto Le6f
            r2 = r46 & 64
            if (r2 == 0) goto Le6d
            boolean r2 = r1.i(r7)
            if (r2 == 0) goto Le6d
            goto Le6f
        Le6d:
            r2 = 0
            goto Le70
        Le6f:
            r2 = 1
        Le70:
            java.lang.Object r3 = r101.L()
            if (r2 != 0) goto Le78
            if (r3 != r6) goto Le82
        Le78:
            V1.h3 r3 = new V1.h3
            r2 = 25
            r3.<init>(r7, r2)
            r1.f0(r3)
        Le82:
            r13 = r3
            D2.a r13 = (D2.a) r13
            r101.t()
            i0.f r14 = android.support.v4.media.session.b.Q()
            r11 = 0
            java.lang.String r12 = "Try again"
            java.lang.String r9 = "AR Stream could not be reached"
            r16 = 3078(0xc06, float:4.313E-42)
            r17 = 4
            r15 = r101
            V1.C0.f(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r101.t()
        Le9d:
            r3 = 28
            r8 = 1
            r2 = r98
            goto L123d
        Lea4:
            java.lang.String r9 = r39.c()
            r10 = r90
            boolean r9 = E2.l.a(r9, r10)
            if (r9 == 0) goto Lee4
            boolean r9 = r40.isEmpty()
            if (r9 == 0) goto Lee4
            r2 = 1142825935(0x441e23cf, float:632.5595)
            r1.V(r2)
            V.q r9 = androidx.compose.foundation.layout.a.i(r0)
            V1.d1 r2 = new V1.d1
            r10 = r39
            r4 = r93
            r3 = r94
            r2.<init>(r3, r10, r4)
            r3 = 1426364443(0x5504981b, float:9.111801E12)
            R.a r14 = R.f.b(r3, r2, r1)
            r12 = 0
            r13 = 0
            r10 = 0
            r11 = 0
            r16 = 196614(0x30006, float:2.75515E-40)
            r17 = 30
            r15 = r101
            V1.C0.l(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r101.t()
            goto Le9d
        Lee4:
            r10 = r39
            java.lang.String r9 = r10.c()
            r11 = r92
            boolean r9 = E2.l.a(r9, r11)
            r15 = r63
            if (r9 == 0) goto Lefc
            java.lang.Object r8 = r8.get(r15)
            java.lang.Integer r8 = (java.lang.Integer) r8
            if (r8 != 0) goto Leff
        Lefc:
            r2 = 0
            goto Lff8
        Leff:
            int r8 = r8.intValue()
            if (r8 != 0) goto Lefc
            r8 = 1142840018(0x441e5ad2, float:633.41907)
            r1.V(r8)
            r8 = r86
            r9 = r87
            r15 = 0
            t.w r8 = p072t.AbstractC0796u.a(r8, r9, r1, r15)
            int r9 = J.C0103d.H(r101)
            J.n0 r11 = r101.y()
            V.q r12 = V.a.d(r1, r0)
            u0.i r13 = p077u0.C0811j.a()
            r101.Z()
            boolean r14 = r101.B()
            if (r14 == 0) goto Lf31
            r1.m(r13)
            goto Lf34
        Lf31:
            r101.i0()
        Lf34:
            u0.h r13 = p077u0.C0811j.c()
            J.C0103d.V(r13, r1, r8)
            u0.h r8 = p077u0.C0811j.e()
            J.C0103d.V(r8, r1, r11)
            u0.h r8 = p077u0.C0811j.b()
            boolean r11 = r101.B()
            if (r11 != 0) goto Lf5a
            java.lang.Object r11 = r101.L()
            java.lang.Integer r13 = java.lang.Integer.valueOf(r9)
            boolean r11 = E2.l.a(r11, r13)
            if (r11 != 0) goto Lf5d
        Lf5a:
            p046m0.a.h(r9, r1, r9, r8)
        Lf5d:
            u0.h r8 = p077u0.C0811j.d()
            J.C0103d.V(r8, r1, r12)
            java.lang.String r8 = r10.b()
            java.lang.CharSequence r8 = N2.o.b1(r8)
            java.lang.String r8 = r8.toString()
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "No matches for “"
            r9.<init>(r10)
            r9.append(r8)
            r9.append(r2)
            java.lang.String r9 = r9.toString()
            r2 = 1227209699(0x4925bbe3, float:678846.2)
            r1.V(r2)
            r2 = 32
            if (r5 == r2) goto Lf98
            r2 = r46 & 64
            if (r2 == 0) goto Lf96
            boolean r2 = r1.i(r7)
            if (r2 == 0) goto Lf96
            goto Lf98
        Lf96:
            r2 = r15
            goto Lf99
        Lf98:
            r2 = 1
        Lf99:
            java.lang.Object r8 = r101.L()
            if (r2 != 0) goto Lfa1
            if (r8 != r6) goto Lfaa
        Lfa1:
            V1.B r8 = new V1.B
            r2 = 4
            r8.<init>(r7, r3, r2)
            r1.f0(r8)
        Lfaa:
            r13 = r8
            D2.a r13 = (D2.a) r13
            r101.t()
            i0.f r14 = android.support.v4.media.session.b.Q()
            r11 = 0
            java.lang.String r12 = "Clear search"
            java.lang.String r10 = "Try a broader term, or explore one of these instead."
            r16 = 3120(0xc30, float:4.372E-42)
            r17 = 4
            r2 = r15
            r15 = r101
            V1.C0.f(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r8 = r95
            V.q r8 = androidx.compose.foundation.layout.a.j(r0, r8)
            p072t.AbstractC0778b.b(r1, r8)
            t.f r10 = p072t.AbstractC0785i.h(r4)
            t.f r11 = p072t.AbstractC0785i.h(r4)
            V1.U3 r4 = new V1.U3
            r12 = r19
            r4.<init>(r7, r12, r3, r2)
            r3 = 1629468562(0x611fb792, float:1.8414125E20)
            R.a r15 = R.f.b(r3, r4, r1)
            r13 = 0
            r14 = 0
            r9 = 0
            r12 = 0
            r17 = 1573296(0x1801b0, float:2.204657E-39)
            r18 = 57
            r16 = r101
            p072t.I.a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r101.s()
            r101.t()
            goto Le9d
        Lff8:
            java.lang.String r3 = r10.c()
            boolean r3 = E2.l.a(r3, r11)
            if (r3 == 0) goto L1230
            r3 = 1069175834(0x3fba541a, float:1.4556916)
            r1.V(r3)
            r3 = 1142866896(0x441ec3d0, float:635.0596)
            r1.V(r3)
            java.lang.String r3 = d(r22)
            boolean r3 = E2.l.a(r3, r15)
            r4 = 20
            if (r3 != 0) goto L102d
            java.lang.String r3 = d(r22)
            r8 = r50
            boolean r3 = E2.l.a(r3, r8)
            if (r3 == 0) goto L1027
            goto L102d
        L1027:
            r2 = r98
            r8 = r15
            r3 = r35
            goto L1096
        L102d:
            boolean r3 = r40.isEmpty()
            if (r3 != 0) goto L1027
            boolean r3 = r40.isEmpty()
            if (r3 == 0) goto L103d
            java.lang.String r3 = "No songs"
        L103b:
            r9 = r3
            goto L1053
        L103d:
            int r3 = r40.size()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r3)
            java.lang.String r3 = " songs"
            r8.append(r3)
            java.lang.String r3 = r8.toString()
            goto L103b
        L1053:
            r12 = 0
            r13 = 0
            java.lang.String r10 = "Songs"
            r11 = 0
            r3 = 48
            r16 = 28
            r14 = r101
            r8 = r15
            r15 = r3
            V1.C0.r(r9, r10, r11, r12, r13, r14, r15, r16)
            V.q r9 = androidx.compose.foundation.layout.a.i(r0)
            r3 = 28
            float r10 = (float) r3
            r3 = r35
            t.Z r11 = androidx.compose.foundation.layout.a.b(r3, r3)
            V1.K0 r12 = new V1.K0
            r13 = 5
            r15 = r98
            r14 = r40
            r12.<init>(r14, r15, r7, r13)
            r13 = -584179166(0xffffffffdd2e2222, float:-7.842268E17)
            R.a r14 = R.f.b(r13, r12, r1)
            r12 = 0
            r13 = 0
            r16 = 197046(0x301b6, float:2.7612E-40)
            r17 = 24
            r2 = r15
            r15 = r101
            V1.C0.l(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            float r9 = (float) r4
            V.q r9 = androidx.compose.foundation.layout.a.j(r0, r9)
            p072t.AbstractC0778b.b(r1, r9)
        L1096:
            r101.t()
            r9 = 1142886358(0x441f0fd6, float:636.24744)
            r1.V(r9)
            java.lang.String r9 = d(r22)
            boolean r9 = E2.l.a(r9, r8)
            if (r9 != 0) goto L10b9
            java.lang.String r9 = d(r22)
            r10 = r52
            boolean r9 = E2.l.a(r9, r10)
            if (r9 == 0) goto L10b6
            goto L10bb
        L10b6:
            r96 = r88
            goto L1121
        L10b9:
            r10 = r52
        L10bb:
            boolean r9 = r48.isEmpty()
            if (r9 != 0) goto L10b6
            int r9 = r48.size()
            int r11 = r48.size()
            r12 = 1
            if (r11 != r12) goto L10cf
            java.lang.String r15 = "artist"
            goto L10d0
        L10cf:
            r15 = r10
        L10d0:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r9)
            r14 = r88
            r10.append(r14)
            r10.append(r15)
            java.lang.String r9 = r10.toString()
            r12 = 0
            r13 = 0
            java.lang.String r10 = "Artists"
            r11 = 0
            r15 = 48
            r16 = 28
            r96 = r14
            r14 = r101
            V1.C0.r(r9, r10, r11, r12, r13, r14, r15, r16)
            t.f r10 = p072t.AbstractC0785i.h(r3)
            t.f r11 = p072t.AbstractC0785i.h(r3)
            V1.K0 r9 = new V1.K0
            r13 = r48
            r12 = 6
            r9.<init>(r13, r2, r7, r12)
            r12 = 393649847(0x17769eb7, float:7.9687213E-25)
            R.a r15 = R.f.b(r12, r9, r1)
            r13 = 0
            r14 = 0
            r9 = 0
            r12 = 0
            r17 = 1573296(0x1801b0, float:2.204657E-39)
            r18 = 57
            r16 = r101
            p072t.I.a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            float r9 = (float) r4
            V.q r9 = androidx.compose.foundation.layout.a.j(r0, r9)
            p072t.AbstractC0778b.b(r1, r9)
        L1121:
            r101.t()
            r9 = 1142907976(0x441f6448, float:637.5669)
            r1.V(r9)
            java.lang.String r9 = d(r22)
            boolean r9 = E2.l.a(r9, r8)
            if (r9 != 0) goto L1144
            java.lang.String r9 = d(r22)
            r10 = r55
            boolean r9 = E2.l.a(r9, r10)
            if (r9 == 0) goto L1141
            goto L1144
        L1141:
            r97 = r96
            goto L11af
        L1144:
            boolean r9 = r54.isEmpty()
            if (r9 != 0) goto L1141
            int r9 = r54.size()
            int r10 = r54.size()
            r11 = 1
            if (r10 != r11) goto L1158
            java.lang.String r10 = "release"
            goto L115a
        L1158:
            java.lang.String r10 = "releases"
        L115a:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r9)
            r15 = r96
            r11.append(r15)
            r11.append(r10)
            java.lang.String r9 = r11.toString()
            r12 = 0
            r13 = 0
            java.lang.String r10 = "Albums & EPs"
            r11 = 0
            r16 = 48
            r17 = 28
            r14 = r101
            r97 = r15
            r15 = r16
            r16 = r17
            V1.C0.r(r9, r10, r11, r12, r13, r14, r15, r16)
            t.f r10 = p072t.AbstractC0785i.h(r3)
            t.f r11 = p072t.AbstractC0785i.h(r3)
            V1.K0 r9 = new V1.K0
            r12 = r54
            r13 = 7
            r9.<init>(r12, r2, r7, r13)
            r12 = -589343530(0xffffffffdcdf54d6, float:-5.028976E17)
            R.a r15 = R.f.b(r12, r9, r1)
            r13 = 0
            r14 = 0
            r9 = 0
            r12 = 0
            r17 = 1573296(0x1801b0, float:2.204657E-39)
            r18 = 57
            r16 = r101
            p072t.I.a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            float r4 = (float) r4
            V.q r4 = androidx.compose.foundation.layout.a.j(r0, r4)
            p072t.AbstractC0778b.b(r1, r4)
        L11af:
            r101.t()
            java.lang.String r4 = d(r22)
            boolean r4 = E2.l.a(r4, r8)
            if (r4 != 0) goto L11cb
            java.lang.String r4 = d(r22)
            r8 = r53
            boolean r4 = E2.l.a(r4, r8)
            if (r4 == 0) goto L11c9
            goto L11cd
        L11c9:
            r8 = 1
            goto L122a
        L11cb:
            r8 = r53
        L11cd:
            boolean r4 = r43.isEmpty()
            if (r4 != 0) goto L11c9
            int r4 = r43.size()
            int r9 = r43.size()
            r15 = 1
            if (r9 != r15) goto L11e0
            java.lang.String r8 = "playlist"
        L11e0:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r4)
            r4 = r97
            r9.append(r4)
            r9.append(r8)
            java.lang.String r9 = r9.toString()
            r12 = 0
            r13 = 0
            java.lang.String r10 = "Playlists"
            r11 = 0
            r4 = 48
            r16 = 28
            r14 = r101
            r8 = r15
            r15 = r4
            V1.C0.r(r9, r10, r11, r12, r13, r14, r15, r16)
            t.f r10 = p072t.AbstractC0785i.h(r3)
            t.f r11 = p072t.AbstractC0785i.h(r3)
            V1.K0 r3 = new V1.K0
            r4 = r43
            r9 = 8
            r3.<init>(r4, r2, r7, r9)
            r4 = -1572336907(0xffffffffa2480af5, float:-2.7110855E-18)
            R.a r15 = R.f.b(r4, r3, r1)
            r13 = 0
            r14 = 0
            r9 = 0
            r12 = 0
            r17 = 1573296(0x1801b0, float:2.204657E-39)
            r18 = 57
            r16 = r101
            p072t.I.a(r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
        L122a:
            r101.t()
        L122d:
            r3 = 28
            goto L123d
        L1230:
            r8 = 1
            r2 = r98
            r3 = 1071681595(0x3fe0903b, float:1.7544016)
            r1.V(r3)
            r101.t()
            goto L122d
        L123d:
            float r4 = (float) r3
            V.q r3 = androidx.compose.foundation.layout.a.j(r0, r4)
            p072t.AbstractC0778b.b(r1, r3)
            r101.t()
        L1248:
            r3 = 1142951968(0x44201020, float:640.25195)
            r1.V(r3)
            r3 = 32
            if (r5 == r3) goto L125e
            r3 = r46 & 64
            if (r3 == 0) goto L125d
            boolean r3 = r1.i(r7)
            if (r3 == 0) goto L125d
            goto L125e
        L125d:
            r8 = 0
        L125e:
            java.lang.Object r3 = r101.L()
            if (r8 != 0) goto L1266
            if (r3 != r6) goto L1270
        L1266:
            V1.h3 r3 = new V1.h3
            r4 = 26
            r3.<init>(r7, r4)
            r1.f0(r3)
        L1270:
            D2.a r3 = (D2.a) r3
            r101.t()
            r4 = 0
            r5 = 0
            V1.C0.d(r3, r4, r1, r5)
            r3 = 28
            float r3 = (float) r3
            V.q r0 = androidx.compose.foundation.layout.a.j(r0, r3)
            p072t.AbstractC0778b.b(r1, r0)
            r101.s()
        L1287:
            J.s0 r6 = r101.u()
            if (r6 == 0) goto L129f
            V1.s r8 = new V1.s
            r5 = 6
            r0 = r8
            r1 = r98
            r2 = r99
            r3 = r100
            r4 = r102
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f(r8)
        L129f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: V1.V3.b(V1.j4, V1.S2, t.Z, J.p, int):void");
    }

    public static final void c(S2 s3, p001a0.h hVar, InterfaceC0102c0 interfaceC0102c0, String str) {
        String string = N2.o.b1(str).toString();
        interfaceC0102c0.setValue(string);
        if (string.length() == 0) {
            return;
        }
        s3.getClass();
        String string2 = N2.o.b1(string).toString();
        if (string2.length() != 0) {
            s3.k0(new G1.C(string2, 1));
        }
        s3.R(string);
        ((androidx.compose.ui.focus.b) hVar).a(false, 8, true);
    }

    public static final String d(InterfaceC0102c0 interfaceC0102c0) {
        return (String) interfaceC0102c0.getValue();
    }

    public static final void e(C0621f c0621f, String str, D2.a aVar, C0127p c0127p, int i4) {
        int i5;
        long j4;
        float f4;
        c0127p.X(-705385281);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(c0621f) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i5 |= c0127p.i(aVar) ? 256 : 128;
        }
        int i6 = i5;
        if ((i6 & 147) == 146 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            V.n nVar = V.n.f3688a;
            p086x.d dVar = p086x.e.f12236a;
            V.q qVarN = G2.a.n(nVar, dVar);
            if (aVar2.f5172a) {
                j4 = C0518u.f7295d;
                f4 = 0.07f;
            } else {
                j4 = C0518u.f7295d;
                f4 = 0.62f;
            }
            V.q qVarO = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.f(p013d1.S.d(androidx.compose.foundation.a.b(qVarN, C0518u.c(f4, j4), AbstractC0514p.f7286a), 1, aVar2.f5177f, dVar), false, null, null, aVar, 7), 13, 8);
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.h(7), V.b.f3671n, c0127p, 54);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarO);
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
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            AbstractC0078n.a(c0621f, null, androidx.compose.foundation.layout.a.t(nVar, 14), aVar2.f5179h, c0127p, (i6 & 14) | 432);
            G.M.b(str, null, aVar2.f5173b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, D0.J.b(bVar.f5204k, 0L, 0L, I0.y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p, (i6 >> 3) & 14, 3072, 57338);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new R3(c0621f, str, aVar, i4, 1);
        }
    }
}
