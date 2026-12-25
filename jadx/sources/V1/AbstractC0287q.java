package V1;

import J.C0103d;
import J.C0119l;
import J.C0127p;
import J.C0133s0;
import J.InterfaceC0102c0;
import J.InterfaceC0124n0;
import androidx.media3.exoplayer.RendererCapabilities;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p009c0.AbstractC0514p;
import p009c0.C0518u;
import p031i0.C0620e;
import p031i0.C0621f;
import p072t.AbstractC0785i;
import p072t.AbstractC0790n;
import p077u0.C0809h;
import p077u0.C0810i;
import p077u0.C0811j;
import p077u0.InterfaceC0812k;

/* JADX INFO: renamed from: V1.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0287q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f4856a;

    static {
        Q0 q4 = new Q0("getting-started", "Getting Started", p000a.a.n0(), p067r2.m.u("AR MUSIC is a standalone Android music app. Catalogue search, streaming, downloads and lyrics all run on your device through the built-in on-device engine — no account, laptop or web server is needed.", "Navigate with Home, Search, Your Library and Profile. Settings opens from the gear icon in the top bar (phone) or the sidebar (tablet).", "On a fresh start the cinematic launch plays on AMOLED black. Tap Skip (or press Back) at any time, or turn the launch animation off under Settings → Launch Experience."), p067r2.m.u("Open Search and type a song, artist or album.", "Tap a result to play it immediately, or long-press / use the ••• menu for queue and playlist actions.", "Open Profile to create your local profile and pick a profile theme."));
        C0621f c0621fN0 = p000a.a.n0();
        List listU = p067r2.m.u("Playback is powered by Media3 / ExoPlayer inside a single managed media session. Audio continues in the background with a media notification, and the app keeps one player for its whole lifetime.", "Tap the mini-player to open the full player: artwork, seek bar, play/pause, previous/next, shuffle, repeat, queue, lyrics and add-to-playlist live there.", "Downloads are saved on-device and play offline. Online streams buffer and recover from transient network errors, and an unplayable upstream track is reported clearly instead of being replaced with something else.", "Playback settings (Settings → Playback & Equalizer): gapless queue playback, playback speed, volume/mute, a five-band equalizer (±12 dB with Flat/Warm/Bright/Bass presets) and the live visualizer (needs microphone permission to read the audio session). Crossfade seconds can be configured in the same panel.");
        p067r2.t tVar = p067r2.t.f10570d;
        Q0 q5 = new Q0("playback", "Music Playback", c0621fN0, listU, tVar);
        Q0 q6 = new Q0("library", "Music Library", G2.a.z(), p067r2.m.u("Your Library has five tabs: Liked Songs, Playlists, Albums, Artists and Downloads.", "Create a playlist from the Library or from a track menu, add or remove tracks, and delete playlists you no longer need. Saved albums and followed artists live alongside them.", "Everything in the library is persisted on this device. Profile → Export library writes a JSON file of your library; Import web library reads a JSON export created by AR MUSIC.", "Downloads shows each saved file, its quality label and size. Remove a download from there to free space."), tVar);
        Q0 q7 = new Q0("lyrics", "Lyrics", p3.d.D(), p067r2.m.u("Open the lyric screen from the mini-player, the full player's Lyrics pane or the full-screen lyric view. Lyrics are fetched on demand for the current track from LRCLIB.", "Synced lyrics follow the playhead; word-synced tracks can highlight word by word with the Word fill style. Instrumental tracks and plain-text lyrics are labelled with their status.", "Five lyric styles are available in Settings → Lyrics: Word fill, Soft focus (Apple), Iridescent (Holo), Editorial (Classic) and Mono (Minimal).", "Tap a lyric line to seek to that moment. If no synced match exists, the screen says so honestly and lets you retry later; lyrics never block or interrupt playback."), tVar);
        Q0 q8 = new Q0("personalization", "Personalization", p046m0.d.S(), p067r2.m.u("Appearance: choose Light, Dark or System theme. Reduce motion turns off liquid deformation, artwork transitions and the full launch take so the app stays calm and comfortable.", "Liquid Glass: glass intensity, frosting, refraction, reflection, thickness, animation speed and physics sensitivity all apply live across the interface.", "Profile: create a local profile with a display name, unique-on-this-device username, bio, optional location, favourite genres and artists, a profile theme (Ember, Aurora, Dusk, Rose, Forest, Gold, Mono) and an optional picture.", "Profile themes tint your local avatar and profile presentation; the live preview in the editor shows the theme before you save."), tVar);
        Q0 q9 = new Q0("player-customization", "Player Customization", p046m0.d.W(), p067r2.m.u("Artwork transitions in the full player: Scatter, Paper Crush, Disappear and Liquid Morph. Pick one in Settings → Artwork transitions; the preview tile animates the choice.", "Performance modes in Settings → Performance: Automatic adapts to the display and thermal state, Balanced keeps full glass styling with a moderate render cost, High Performance targets the display's highest supported refresh rate up to 120 Hz, and Battery Saver simplifies shadows and glass effects and caps the refresh request at 60 Hz.", "The current rendering profile is shown in Settings → Performance with the real measured frame rate and jank percentage from the Activity window's FrameMetrics.", "Launch Experience settings: enable/disable the launch take, enable/disable the glass-pop sound, reduced-motion handling, duration (1.5–4 s) and a live Preview."), tVar);
        Q0 q10 = new Q0("troubleshooting", "Troubleshooting", p046m0.d.V(), p067r2.m.u("A track will not play: the on-device engine reports the exact reason (for example an upstream “not playable” refusal or a network timeout) in the player error banner. Try another result or retry — the app never substitutes a different song.", "Lyrics are missing: not every track has a synced or plain lyric entry in LRCLIB. Use Retry on the lyric screen; playback continues without lyrics.", "No artwork: a cover that cannot be fetched falls back to AR MUSIC's original generated cover art for that track.", "Visualizer shows nothing: grant microphone permission when prompted (Android only exposes the live waveform to apps with RECORD_AUDIO). The equalizer and playback work without it.", "Downloads fail or are slow: check the connection and free storage; partial files are discarded and can be retried from the track menu. Downloaded songs play offline from Library → Downloads.", "Device feels warm or battery is low: Android's Thermal API and Battery Saver are observed automatically. The app simplifies visual effects while keeping audio playback untouched, and restores them when conditions improve.", "Launch animation does not play: check Settings → Launch Experience → Enable launch animation. It also runs only on a fresh app start, never on rotation, resume or process restoration."), tVar);
        C0621f c0621fB = android.support.v4.media.session.b.f5657d;
        if (c0621fB == null) {
            C0620e c0620e = new C0620e("Rounded.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
            int i4 = p031i0.G.f8411a;
            p009c0.S s3 = new p009c0.S(C0518u.f7293b);
            E2.z zVar = new E2.z(3, false);
            zVar.m(18.0f, 8.0f);
            zVar.j(-1.0f);
            zVar.k(17.0f, 6.0f);
            zVar.h(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
            zVar.n(7.0f, 3.24f, 7.0f, 6.0f);
            zVar.r(2.0f);
            zVar.k(6.0f, 8.0f);
            zVar.h(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
            zVar.r(10.0f);
            zVar.h(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
            zVar.j(12.0f);
            zVar.h(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
            zVar.k(20.0f, 10.0f);
            zVar.h(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
            zVar.f();
            zVar.m(12.0f, 17.0f);
            zVar.h(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
            zVar.o(0.9f, -2.0f, 2.0f, -2.0f);
            zVar.o(2.0f, 0.9f, 2.0f, 2.0f);
            zVar.o(-0.9f, 2.0f, -2.0f, 2.0f);
            zVar.f();
            zVar.m(9.0f, 8.0f);
            zVar.k(9.0f, 6.0f);
            zVar.h(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
            zVar.o(3.0f, 1.34f, 3.0f, 3.0f);
            zVar.r(2.0f);
            zVar.k(9.0f, 8.0f);
            zVar.f();
            C0620e.a(c0620e, zVar.f883d, s3);
            c0621fB = c0620e.b();
            android.support.v4.media.session.b.f5657d = c0621fB;
        }
        f4856a = p067r2.m.u(q4, q5, q6, q7, q8, q9, q10, new Q0("privacy", "Privacy", c0621fB, p067r2.m.u("Profiles are local-first. Your profile details, picture, library, playlists, downloads and listening history are stored only on this device — there is no AR MUSIC account, cloud sync or social network.", "Usernames are unique only among profiles saved on this device. Nothing is uploaded, so a username does not claim global ownership and no other AR MUSIC user can see your profile.", "Profile privacy switches (private local presentation, listening history visibility, recently played visibility and picture visibility) control what the local profile screen shows. Profile pictures are copied into app-private storage.", "Catalogue search and lyrics requests go only to the providers that serve that content (catalogue search and lyrics lookup). Listening history is not uploaded. Exporting your library is a manual file you create and control."), tVar));
    }

    public static final void a(D2.a aVar, C0127p c0127p, int i4) {
        int i5;
        E2.l.e("onClose", aVar);
        c0127p.X(936295563);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(aVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            boolean zW = C0.w(c0127p);
            V.n nVar = V.n.f3688a;
            V.q qVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.f5764c, aVar2.f5192u, AbstractC0514p.f7286a);
            c0127p.V(-1146207827);
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (objL == w3) {
                objL = new p068s.i();
                c0127p.f0(objL);
            }
            p068s.i iVar = (p068s.i) objL;
            c0127p.q(false);
            c0127p.V(-1146205933);
            boolean z3 = (i5 & 14) == 4;
            Object objL2 = c0127p.L();
            if (z3 || objL2 == w3) {
                objL2 = new C0207a(aVar, 1);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            V.q qVarE = androidx.compose.foundation.a.e(qVarB, iVar, null, false, (D2.a) objL2, 28);
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i6 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarE);
            InterfaceC0812k.f11355c.getClass();
            C0810i c0810i = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(c0810i);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i6))) {
                p046m0.a.h(i6, c0127p, i6, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            V.q qVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.a.y(androidx.compose.foundation.layout.a.h(androidx.compose.foundation.layout.a.o(nVar, zW ? 8 : 24, zW ? 10 : 26), 1.0f), 860), 0.96f);
            c0127p.V(-385519124);
            Object objL3 = c0127p.L();
            if (objL3 == w3) {
                objL3 = new p068s.i();
                c0127p.f0(objL3);
            }
            p068s.i iVar2 = (p068s.i) objL3;
            Object objF = B.j.f(c0127p, false, -385517240);
            if (objF == w3) {
                objF = new F1.e(3);
                c0127p.f0(objF);
            }
            c0127p.q(false);
            float f4 = 0;
            C0.l(androidx.compose.foundation.a.e(qVarF, iVar2, null, false, (D2.a) objF, 28), zW ? 28 : 36, new p072t.Z(f4, f4, f4, f4), 24, 0.0f, R.f.b(-1237342878, new C0252j(zW, aVar, bVar, aVar2), c0127p), c0127p, 200064, 16);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0212b(i4, 1, aVar);
        }
    }

    public static final void b(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(962076262);
        if ((i4 & 48) == 0) {
            i5 = (c0127p.i(s3) ? 32 : 16) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 17) == 16 && c0127p.C()) {
            c0127p.Q();
        } else {
            c0127p.V(-1494841225);
            boolean zI = c0127p.i(s3);
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (zI || objL == w3) {
                objL = new C0232f(s3, 2);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            p3.l.c(false, (D2.a) objL, c0127p, 0, 1);
            c0127p.V(-1494839273);
            boolean zI2 = c0127p.i(s3);
            Object objL2 = c0127p.L();
            if (zI2 || objL2 == w3) {
                objL2 = new C0232f(s3, 3);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            a((D2.a) objL2, c0127p, 0);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0237g(j4Var, s3, i4, 1);
        }
    }

    public static final void c(String str, String str2, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-230438226);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.g(str) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str2) ? 32 : 16;
        }
        int i6 = i5;
        if ((i6 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            W1.a aVar = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            V.q qVarP = androidx.compose.foundation.layout.a.p(androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f), 0.0f, 5, 1);
            p072t.e0 e0VarB = p072t.d0.b(AbstractC0785i.f10864f, V.b.f3670m, c0127p, 54);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarP);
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
            G.M.b(str, p072t.g0.f10851b.g(1.0f, true), aVar.f5175d, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bVar.f5204k, c0127p, i6 & 14, 0, 65528);
            G.M.b(str2, p072t.g0.f10851b.g(1.4f, true), aVar.f5173b, 0L, null, null, null, 0L, null, new O0.g(6), 0L, 0, false, 0, 0, null, D0.J.b(bVar.f5204k, 0L, 0L, I0.y.f1773i, null, null, 0L, 0L, null, null, 16777211), c0127p, (i6 >> 3) & 14, 0, 65016);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0222d(i4, 0, str, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    public static final void d(final C0621f c0621f, final String str, final String str2, boolean z3, C0127p c0127p, final int i4, final int i5) {
        int i6;
        boolean z4;
        boolean z5;
        final boolean z6;
        C0133s0 c0133s0U;
        c0127p.X(-240700460);
        if ((i4 & 6) == 0) {
            i6 = (c0127p.g(c0621f) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        if ((i4 & 48) == 0) {
            i6 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i4 & RendererCapabilities.DECODER_SUPPORT_MASK) == 0) {
            i6 |= c0127p.g(str2) ? 256 : 128;
        }
        int i7 = i5 & 8;
        if (i7 == 0) {
            if ((i4 & 3072) == 0) {
                z4 = z3;
                i6 |= c0127p.h(z4) ? 2048 : 1024;
            }
            if ((i6 & 1171) == 1170 || !c0127p.C()) {
                if (i7 != 0) {
                    z5 = false;
                } else {
                    z5 = z4;
                }
                float f4 = 18;
                C0.l(androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f), 26, new p072t.Z(f4, f4, f4, f4), 6, 0.0f, R.f.b(1786293219, new C0257k(str2, (W1.b) c0127p.l(W1.c.f5209d), z5, (W1.a) c0127p.l(W1.c.f5208c), str, c0621f), c0127p), c0127p, 200118, 16);
                z6 = z5;
            } else {
                c0127p.Q();
                z6 = z4;
            }
            c0133s0U = c0127p.u();
            if (c0133s0U != null) {
                c0133s0U.f2101d = new D2.e() { // from class: V1.c
                    @Override // D2.e
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        AbstractC0287q.d(c0621f, str, str2, z6, (C0127p) obj, C0103d.Z(i4 | 1), i5);
                        return p064q2.y.f10150a;
                    }
                };
            }
        }
        i6 |= 3072;
        z4 = z3;
        if ((i6 & 1171) == 1170) {
            if (i7 != 0) {
                z5 = false;
            } else {
                z5 = z4;
            }
            float f5 = 18;
            C0.l(androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f), 26, new p072t.Z(f5, f5, f5, f5), 6, 0.0f, R.f.b(1786293219, new C0257k(str2, (W1.b) c0127p.l(W1.c.f5209d), z5, (W1.a) c0127p.l(W1.c.f5208c), str, c0621f), c0127p), c0127p, 200118, 16);
            z6 = z5;
        } else {
            if (i7 != 0) {
                z5 = false;
            } else {
                z5 = z4;
            }
            float f6 = 18;
            C0.l(androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f), 26, new p072t.Z(f6, f6, f6, f6), 6, 0.0f, R.f.b(1786293219, new C0257k(str2, (W1.b) c0127p.l(W1.c.f5209d), z5, (W1.a) c0127p.l(W1.c.f5208c), str, c0621f), c0127p), c0127p, 200118, 16);
            z6 = z5;
        }
        c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new D2.e() { // from class: V1.c
                @Override // D2.e
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    AbstractC0287q.d(c0621f, str, str2, z6, (C0127p) obj, C0103d.Z(i4 | 1), i5);
                    return p064q2.y.f10150a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:? A[LOOP:1: B:48:0x0107->B:106:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0103  */
    /* JADX WARN: Code duplicated, block: B:50:0x010d  */
    public static final void e(D2.a aVar, C0127p c0127p, int i4) {
        int i5;
        List list;
        Iterator it;
        String lowerCase;
        int i6;
        E2.l.e("onClose", aVar);
        c0127p.X(2020376874);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(aVar) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 3) == 2 && c0127p.C()) {
            c0127p.Q();
            i6 = i4;
        } else {
            W1.a aVar2 = (W1.a) c0127p.l(W1.c.f5208c);
            W1.b bVar = (W1.b) c0127p.l(W1.c.f5209d);
            boolean zW = C0.w(c0127p);
            c0127p.V(1666688752);
            Object objL = c0127p.L();
            Object obj = C0119l.f2024a;
            if (objL == obj) {
                objL = C0103d.N("", J.W.f1975i);
                c0127p.f0(objL);
            }
            InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) objL;
            c0127p.q(false);
            String lowerCase2 = N2.o.b1((String) interfaceC0102c0.getValue()).toString().toLowerCase(Locale.ROOT);
            E2.l.d("toLowerCase(...)", lowerCase2);
            c0127p.V(1666691877);
            boolean zG = c0127p.g(lowerCase2);
            Object objL2 = c0127p.L();
            Object obj2 = objL2;
            if (zG || objL2 == obj) {
                int length = lowerCase2.length();
                List list2 = f4856a;
                Object obj3 = list2;
                if (length != 0) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Q0 q4 = (Q0) next;
                        Iterator it3 = it2;
                        String lowerCase3 = q4.f4140b.toLowerCase(Locale.ROOT);
                        E2.l.d("toLowerCase(...)", lowerCase3);
                        if (N2.o.v0(lowerCase3, lowerCase2, false)) {
                            arrayList.add(next);
                            break;
                        }
                        List list3 = q4.f4142d;
                        if (list3 == null || !list3.isEmpty()) {
                            Iterator it4 = list3.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    Iterator it5 = it4;
                                    String lowerCase4 = ((String) it4.next()).toLowerCase(Locale.ROOT);
                                    E2.l.d("toLowerCase(...)", lowerCase4);
                                    if (!N2.o.v0(lowerCase4, lowerCase2, false)) {
                                        it4 = it5;
                                    }
                                } else {
                                    list = q4.f4143e;
                                    if (list != null || !list.isEmpty()) {
                                        it = list.iterator();
                                        while (it.hasNext()) {
                                            lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                                            E2.l.d("toLowerCase(...)", lowerCase);
                                            if (N2.o.v0(lowerCase, lowerCase2, false)) {
                                            }
                                        }
                                    }
                                }
                                arrayList.add(next);
                                break;
                                break;
                            }
                        }
                        list = q4.f4143e;
                        if (list != null) {
                            it = list.iterator();
                            while (it.hasNext()) {
                                lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                                E2.l.d("toLowerCase(...)", lowerCase);
                                if (N2.o.v0(lowerCase, lowerCase2, false)) {
                                    arrayList.add(next);
                                    break;
                                    break;
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (it.hasNext()) {
                                lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                                E2.l.d("toLowerCase(...)", lowerCase);
                                if (N2.o.v0(lowerCase, lowerCase2, false)) {
                                    arrayList.add(next);
                                    break;
                                    break;
                                }
                            }
                        }
                        it2 = it3;
                    }
                    obj3 = arrayList;
                }
                c0127p.f0(obj3);
                obj2 = obj3;
            }
            List list4 = (List) obj2;
            c0127p.q(false);
            V.n nVar = V.n.f3688a;
            V.q qVarB = androidx.compose.foundation.a.b(androidx.compose.foundation.layout.a.f5764c, aVar2.f5192u, AbstractC0514p.f7286a);
            c0127p.V(1666705656);
            Object objL3 = c0127p.L();
            if (objL3 == obj) {
                objL3 = new p068s.i();
                c0127p.f0(objL3);
            }
            p068s.i iVar = (p068s.i) objL3;
            c0127p.q(false);
            c0127p.V(1666707550);
            boolean z3 = (i5 & 14) == 4;
            Object objL4 = c0127p.L();
            if (z3 || objL4 == obj) {
                objL4 = new C0207a(aVar, 0);
                c0127p.f0(objL4);
            }
            c0127p.q(false);
            V.q qVarE = androidx.compose.foundation.a.e(qVarB, iVar, null, false, (D2.a) objL4, 28);
            p069s0.H hE = AbstractC0790n.e(V.b.f3665h, false);
            int i7 = c0127p.f2059P;
            InterfaceC0124n0 interfaceC0124n0N = c0127p.n();
            V.q qVarD = V.a.d(c0127p, qVarE);
            InterfaceC0812k.f11355c.getClass();
            D2.a aVar3 = C0811j.f11347b;
            c0127p.Z();
            if (c0127p.f2058O) {
                c0127p.m(aVar3);
            } else {
                c0127p.i0();
            }
            C0103d.V(C0811j.f11351f, c0127p, hE);
            C0103d.V(C0811j.f11350e, c0127p, interfaceC0124n0N);
            C0809h c0809h = C0811j.f11352g;
            if (c0127p.f2058O || !E2.l.a(c0127p.L(), Integer.valueOf(i7))) {
                p046m0.a.h(i7, c0127p, i7, c0809h);
            }
            C0103d.V(C0811j.f11349d, c0127p, qVarD);
            V.q qVarF = androidx.compose.foundation.layout.a.f(androidx.compose.foundation.layout.a.y(androidx.compose.foundation.layout.a.h(androidx.compose.foundation.layout.a.o(nVar, zW ? 8 : 24, zW ? 10 : 26), 1.0f), 900), 0.96f);
            c0127p.V(1001164983);
            Object objL5 = c0127p.L();
            if (objL5 == obj) {
                objL5 = new p068s.i();
                c0127p.f0(objL5);
            }
            p068s.i iVar2 = (p068s.i) objL5;
            Object objF = B.j.f(c0127p, false, 1001166867);
            if (objF == obj) {
                objF = new F1.e(3);
                c0127p.f0(objF);
            }
            c0127p.q(false);
            V.q qVarE2 = androidx.compose.foundation.a.e(qVarF, iVar2, null, false, (D2.a) objF, 28);
            float f4 = 0;
            i6 = i4;
            C0.l(qVarE2, zW ? 28 : 36, new p072t.Z(f4, f4, f4, f4), 24, 0.0f, R.f.b(-1272198093, new C0277o(zW, aVar2, aVar, bVar, interfaceC0102c0, list4, lowerCase2), c0127p), c0127p, 200064, 16);
            c0127p.q(true);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0212b(i6, 0, aVar);
        }
    }

    public static final void f(j4 j4Var, S2 s3, C0127p c0127p, int i4) {
        int i5;
        E2.l.e("state", j4Var);
        E2.l.e("vm", s3);
        c0127p.X(-355406715);
        if ((i4 & 48) == 0) {
            i5 = (c0127p.i(s3) ? 32 : 16) | i4;
        } else {
            i5 = i4;
        }
        if ((i5 & 17) == 16 && c0127p.C()) {
            c0127p.Q();
        } else {
            c0127p.V(1318059426);
            boolean zI = c0127p.i(s3);
            Object objL = c0127p.L();
            J.W w3 = C0119l.f2024a;
            if (zI || objL == w3) {
                objL = new C0232f(s3, 0);
                c0127p.f0(objL);
            }
            c0127p.q(false);
            p3.l.c(false, (D2.a) objL, c0127p, 0, 1);
            c0127p.V(1318061154);
            boolean zI2 = c0127p.i(s3);
            Object objL2 = c0127p.L();
            if (zI2 || objL2 == w3) {
                objL2 = new C0232f(s3, 1);
                c0127p.f0(objL2);
            }
            c0127p.q(false);
            e((D2.a) objL2, c0127p, 0);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0237g(j4Var, s3, i4, 0);
        }
    }

    public static final void g(Q0 q4, String str, C0127p c0127p, int i4) {
        int i5;
        c0127p.X(-1329342696);
        if ((i4 & 6) == 0) {
            i5 = (c0127p.i(q4) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= c0127p.g(str) ? 32 : 16;
        }
        if ((i5 & 19) == 18 && c0127p.C()) {
            c0127p.Q();
        } else {
            float f4 = 18;
            C0.l(androidx.compose.foundation.layout.a.h(V.n.f3688a, 1.0f), 26, new p072t.Z(f4, f4, f4, f4), 6, 0.0f, R.f.b(-1738406169, new C0282p(q4, str, (W1.a) c0127p.l(W1.c.f5208c), (W1.b) c0127p.l(W1.c.f5209d), 0), c0127p), c0127p, 200118, 16);
        }
        C0133s0 c0133s0U = c0127p.u();
        if (c0133s0U != null) {
            c0133s0U.f2101d = new C0227e(i4, 0, q4, str);
        }
    }
}
