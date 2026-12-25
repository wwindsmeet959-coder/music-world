package V1;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.InterfaceC0124n0;
import com.ar.music.app.data.Artist;
import com.ar.music.app.data.Settings;
import com.ar.music.app.data.Track;
import java.util.List;
import p009c0.C0518u;
import p031i0.C0620e;
import p031i0.C0621f;
import p072t.AbstractC0785i;
import p072t.C0782f;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: loaded from: classes.dex */
public final class d4 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4534d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ S2 f4536f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4537g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f4538h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f4539i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d4(Settings settings, S2 s3, W1.a aVar, boolean z3, W1.b bVar) {
        this.f4535e = settings;
        this.f4536f = s3;
        this.f4537g = aVar;
        this.f4538h = z3;
        this.f4539i = bVar;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0621f c0621fB;
        int i4 = 10;
        boolean z3 = this.f4538h;
        p064q2.y yVar = p064q2.y.f10150a;
        Object obj3 = this.f4539i;
        Object obj4 = this.f4537g;
        J.W w3 = C0119l.f2024a;
        S2 s3 = this.f4536f;
        int i5 = 1;
        Object obj5 = this.f4535e;
        switch (this.f4534d) {
            case 0:
                C0127p c0127p = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p.C()) {
                    c0127p.Q();
                } else {
                    V.h hVar = V.b.f3671n;
                    C0782f c0782fH = AbstractC0785i.h(4);
                    V.n nVar = V.n.f3688a;
                    p072t.e0 e0VarB = p072t.d0.b(c0782fH, hVar, c0127p, 54);
                    int i6 = c0127p.f2059P;
                    InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
                    V.q qVarD = V.a.d(c0127p, nVar);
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
                    Settings settings = (Settings) obj5;
                    C0621f c0621fP = settings.getMuted() ? p3.l.P() : E1.b.T();
                    float f4 = 34;
                    float f5 = 17;
                    W1.a aVar = (W1.a) obj4;
                    long j4 = settings.getMuted() ? aVar.f5179h : aVar.f5174c;
                    String str = settings.getMuted() ? "Unmute" : "Mute";
                    c0127p.V(524857189);
                    boolean zI = c0127p.i(s3);
                    Object objL = c0127p.L();
                    if (zI || objL == w3) {
                        objL = new a4(s3, 4);
                        c0127p.f0(objL);
                    }
                    c0127p.q(false);
                    C0.k(c0621fP, (D2.a) objL, null, str, false, false, f4, f5, new C0518u(j4), false, c0127p, 819462144, 52);
                    float volume = settings.getMuted() ? 0.0f : settings.getVolume();
                    c0127p.V(524875878);
                    boolean zI2 = c0127p.i(s3);
                    Object objL2 = c0127p.L();
                    if (zI2 || objL2 == w3) {
                        objL2 = new A(s3, 23);
                        c0127p.f0(objL2);
                    }
                    D2.c cVar = (D2.c) objL2;
                    c0127p.q(false);
                    C0.m(volume, cVar, androidx.compose.foundation.layout.a.x(nVar, z3 ? 120 : 170), null, false, 0.0f, c0127p, 0, 56);
                    G.M.b(Math.round((settings.getMuted() ? 0.0f : settings.getVolume()) * 100) + "%", androidx.compose.foundation.layout.a.x(nVar, 36), aVar.f5174c, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, D0.J.b(((W1.b) obj3).f5198e, 0L, p3.l.M(10), null, null, null, p3.l.L(0.4d), 0L, null, null, 16777085), c0127p, 48, 0, 65528);
                    c0127p.q(true);
                }
                break;
            case 1:
                C0127p c0127p2 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p2.C()) {
                    c0127p2.Q();
                } else {
                    Settings settings2 = (Settings) obj5;
                    g4.e("Visualizer", "Live waveform bars in the full player, captured from the active audio session when microphone permission is granted.", R.f.b(1544801468, new b4(settings2, s3, 9), c0127p2), c0127p2, 438);
                    g4.e("Gapless playback", "Keep the queue running without gaps between tracks.", R.f.b(-1132282139, new b4(settings2, s3, i4), c0127p2), c0127p2, 438);
                    float crossfade = settings2.getCrossfade() / 12.0f;
                    String str2 = settings2.getCrossfade() == 0 ? "Off" : settings2.getCrossfade() + " s";
                    c0127p2.V(1324610365);
                    boolean zI3 = c0127p2.i(s3);
                    Object objL3 = c0127p2.L();
                    if (zI3 || objL3 == w3) {
                        objL3 = new A(s3, 19);
                        c0127p2.f0(objL3);
                    }
                    c0127p2.q(false);
                    g4.h("Crossfade", "Blend the tail of one track into the next (applied by the transport when the queue advances).", crossfade, str2, null, (D2.c) objL3, c0127p2, 54, 16);
                    g4.e("Playback speed", "Applies immediately to supported audio streams.", R.f.b(101782148, new b4(settings2, s3, 11), c0127p2), c0127p2, 438);
                    g4.e("Volume", "Master output level of the audio engine.", R.f.b(1335846435, new d4((Settings) obj5, (W1.a) obj4, this.f4536f, this.f4538h, (W1.b) obj3), c0127p2), c0127p2, 438);
                }
                break;
            default:
                C0127p c0127p3 = (C0127p) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && c0127p3.C()) {
                    c0127p3.Q();
                } else {
                    C0621f c0621fN0 = p000a.a.n0();
                    List list = (List) obj5;
                    boolean z4 = !list.isEmpty();
                    c0127p3.V(320133481);
                    boolean zI4 = c0127p3.i(list) | c0127p3.i(s3);
                    Object objL4 = c0127p3.L();
                    if (zI4 || objL4 == w3) {
                        objL4 = new U(list, s3, 5);
                        c0127p3.f0(objL4);
                    }
                    c0127p3.q(false);
                    C0.j("Play", (D2.a) objL4, null, c0621fN0, null, true, false, z4, true, false, c0127p3, 100859910, 596);
                    C0621f c0621fH = p3.d.H();
                    boolean z5 = !list.isEmpty();
                    c0127p3.V(320139653);
                    boolean zI5 = c0127p3.i(s3) | c0127p3.i(list);
                    Object objL5 = c0127p3.L();
                    if (zI5 || objL5 == w3) {
                        objL5 = new U(s3, list, 6);
                        c0127p3.f0(objL5);
                    }
                    c0127p3.q(false);
                    C0.j("Shuffle", (D2.a) objL5, null, c0621fH, null, false, false, z5, true, false, c0127p3, 100663302, 628);
                    String str3 = z3 ? "Following" : "Follow";
                    c0127p3.V(320146735);
                    Artist artist = (Artist) obj4;
                    boolean zI6 = c0127p3.i(s3) | c0127p3.i(artist);
                    Object objL6 = c0127p3.L();
                    if (zI6 || objL6 == w3) {
                        objL6 = new W(s3, artist, i5);
                        c0127p3.f0(objL6);
                    }
                    D2.a aVar2 = (D2.a) objL6;
                    c0127p3.q(false);
                    if (z3) {
                        c0621fB = G2.a.f1412g;
                        if (c0621fB == null) {
                            C0620e c0620e = new C0620e("Rounded.PersonRemove", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i7 = p031i0.G.f8411a;
                            p009c0.S s4 = new p009c0.S(C0518u.f7293b);
                            E2.z zVarD = B.j.d(14.0f, 8.0f);
                            zVarD.h(0.0f, -2.21f, -1.79f, -4.0f, -4.0f, -4.0f);
                            zVarD.n(6.0f, 5.79f, 6.0f, 8.0f);
                            zVarD.o(1.79f, 4.0f, 4.0f, 4.0f);
                            zVarD.n(14.0f, 10.21f, 14.0f, 8.0f);
                            zVarD.f();
                            zVarD.m(2.0f, 18.0f);
                            zVarD.r(1.0f);
                            zVarD.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                            zVarD.j(14.0f);
                            zVarD.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                            zVarD.r(-1.0f);
                            zVarD.h(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
                            zVarD.n(2.0f, 15.34f, 2.0f, 18.0f);
                            zVarD.f();
                            zVarD.m(18.0f, 10.0f);
                            zVarD.j(4.0f);
                            zVarD.h(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                            zVarD.r(0.0f);
                            zVarD.h(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                            zVarD.j(-4.0f);
                            zVarD.h(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                            zVarD.r(0.0f);
                            zVarD.g(17.0f, 10.45f, 17.45f, 10.0f, 18.0f, 10.0f);
                            zVarD.f();
                            C0620e.a(c0620e, zVarD.f883d, s4);
                            c0621fB = c0620e.b();
                            G2.a.f1412g = c0621fB;
                        }
                    } else {
                        c0621fB = p3.l.f10046k;
                        if (c0621fB == null) {
                            C0620e c0620e2 = new C0620e("Rounded.PersonAdd", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                            int i8 = p031i0.G.f8411a;
                            p009c0.S s5 = new p009c0.S(C0518u.f7293b);
                            E2.z zVarD2 = B.j.d(15.0f, 12.0f);
                            zVarD2.h(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
                            zVarD2.o(-1.79f, -4.0f, -4.0f, -4.0f);
                            zVarD2.o(-4.0f, 1.79f, -4.0f, 4.0f);
                            zVarD2.o(1.79f, 4.0f, 4.0f, 4.0f);
                            zVarD2.f();
                            zVarD2.m(6.0f, 10.0f);
                            zVarD2.k(6.0f, 8.0f);
                            zVarD2.h(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                            zVarD2.o(-1.0f, 0.45f, -1.0f, 1.0f);
                            zVarD2.r(2.0f);
                            zVarD2.k(2.0f, 10.0f);
                            zVarD2.h(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                            zVarD2.o(0.45f, 1.0f, 1.0f, 1.0f);
                            zVarD2.j(2.0f);
                            zVarD2.r(2.0f);
                            zVarD2.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                            zVarD2.o(1.0f, -0.45f, 1.0f, -1.0f);
                            zVarD2.r(-2.0f);
                            zVarD2.j(2.0f);
                            zVarD2.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                            zVarD2.o(-0.45f, -1.0f, -1.0f, -1.0f);
                            zVarD2.k(6.0f, 10.0f);
                            zVarD2.f();
                            zVarD2.m(15.0f, 14.0f);
                            zVarD2.h(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
                            zVarD2.r(1.0f);
                            zVarD2.h(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                            zVarD2.j(14.0f);
                            zVarD2.h(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                            zVarD2.r(-1.0f);
                            zVarD2.h(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
                            zVarD2.f();
                            C0620e.a(c0620e2, zVarD2.f883d, s5);
                            c0621fB = c0620e2.b();
                            p3.l.f10046k = c0621fB;
                        }
                    }
                    C0.j(str3, aVar2, null, c0621fB, null, false, this.f4538h, false, true, false, c0127p3, 100663296, 692);
                    Track track = (Track) obj3;
                    if (track != null) {
                        c0127p3.V(320156136);
                        boolean zI7 = c0127p3.i(s3) | c0127p3.i(track);
                        Object objL7 = c0127p3.L();
                        if (zI7 || objL7 == w3) {
                            objL7 = new P(s3, track, 2);
                            c0127p3.f0(objL7);
                        }
                        c0127p3.q(false);
                        C0.j("Mood radio", (D2.a) objL7, null, null, null, false, false, false, true, false, c0127p3, 100663302, 764);
                    }
                }
                break;
        }
        return yVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public d4(Settings settings, W1.a aVar, S2 s3, boolean z3, W1.b bVar) {
        this.f4535e = settings;
        this.f4537g = aVar;
        this.f4536f = s3;
        this.f4538h = z3;
        this.f4539i = bVar;
    }

    public d4(List list, S2 s3, boolean z3, Artist artist, Track track) {
        this.f4535e = list;
        this.f4536f = s3;
        this.f4538h = z3;
        this.f4537g = artist;
        this.f4539i = track;
    }
}
