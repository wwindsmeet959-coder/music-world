.class public abstract LV1/q;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 22

    new-instance v6, LV1/Q0;

    invoke-static {}, La/a;->n0()Li0/f;

    move-result-object v3

    const-string v0, "On a fresh start the cinematic launch plays on AMOLED black. Tap Skip (or press Back) at any time, or turn the launch animation off under Settings \u2192 Launch Experience."

    const-string v1, "AR MUSIC is a standalone Android music app. Catalogue search, streaming, downloads and lyrics all run on your device through the built-in on-device engine \u2014 no account, laptop or web server is needed."

    const-string v2, "Navigate with Home, Search, Your Library and Profile. Settings opens from the gear icon in the top bar (phone) or the sidebar (tablet)."

    filled-new-array {v1, v2, v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    const-string v0, "Open Profile to create your local profile and pick a profile theme."

    const-string v1, "Open Search and type a song, artist or album."

    const-string v2, "Tap a result to play it immediately, or long-press / use the \u2022\u2022\u2022 menu for queue and playlist actions."

    filled-new-array {v1, v2, v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    const-string v1, "getting-started"

    const-string v2, "Getting Started"

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, LV1/Q0;-><init>(Ljava/lang/String;Ljava/lang/String;Li0/f;Ljava/util/List;Ljava/util/List;)V

    new-instance v1, LV1/Q0;

    invoke-static {}, La/a;->n0()Li0/f;

    move-result-object v10

    const-string v0, "Playback is powered by Media3 / ExoPlayer inside a single managed media session. Audio continues in the background with a media notification, and the app keeps one player for its whole lifetime."

    const-string v2, "Tap the mini-player to open the full player: artwork, seek bar, play/pause, previous/next, shuffle, repeat, queue, lyrics and add-to-playlist live there."

    const-string v3, "Downloads are saved on-device and play offline. Online streams buffer and recover from transient network errors, and an unplayable upstream track is reported clearly instead of being replaced with something else."

    const-string v4, "Playback settings (Settings \u2192 Playback & Equalizer): gapless queue playback, playback speed, volume/mute, a five-band equalizer (\u00b112 dB with Flat/Warm/Bright/Bass presets) and the live visualizer (needs microphone permission to read the audio session). Crossfade seconds can be configured in the same panel."

    filled-new-array {v0, v2, v3, v4}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    sget-object v0, Lr2/t;->d:Lr2/t;

    const-string v8, "playback"

    const-string v9, "Music Playback"

    move-object v7, v1

    move-object v12, v0

    invoke-direct/range {v7 .. v12}, LV1/Q0;-><init>(Ljava/lang/String;Ljava/lang/String;Li0/f;Ljava/util/List;Ljava/util/List;)V

    new-instance v2, LV1/Q0;

    invoke-static {}, LG2/a;->z()Li0/f;

    move-result-object v15

    const-string v3, "Your Library has five tabs: Liked Songs, Playlists, Albums, Artists and Downloads."

    const-string v4, "Create a playlist from the Library or from a track menu, add or remove tracks, and delete playlists you no longer need. Saved albums and followed artists live alongside them."

    const-string v5, "Everything in the library is persisted on this device. Profile \u2192 Export library writes a JSON file of your library; Import web library reads a JSON export created by AR MUSIC."

    const-string v7, "Downloads shows each saved file, its quality label and size. Remove a download from there to free space."

    filled-new-array {v3, v4, v5, v7}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v16

    const-string v13, "library"

    const-string v14, "Music Library"

    move-object v12, v2

    move-object/from16 v17, v0

    invoke-direct/range {v12 .. v17}, LV1/Q0;-><init>(Ljava/lang/String;Ljava/lang/String;Li0/f;Ljava/util/List;Ljava/util/List;)V

    new-instance v3, LV1/Q0;

    invoke-static {}, Lp3/d;->D()Li0/f;

    move-result-object v15

    const-string v4, "Open the lyric screen from the mini-player, the full player\'s Lyrics pane or the full-screen lyric view. Lyrics are fetched on demand for the current track from LRCLIB."

    const-string v5, "Synced lyrics follow the playhead; word-synced tracks can highlight word by word with the Word fill style. Instrumental tracks and plain-text lyrics are labelled with their status."

    const-string v7, "Five lyric styles are available in Settings \u2192 Lyrics: Word fill, Soft focus (Apple), Iridescent (Holo), Editorial (Classic) and Mono (Minimal)."

    const-string v8, "Tap a lyric line to seek to that moment. If no synced match exists, the screen says so honestly and lets you retry later; lyrics never block or interrupt playback."

    filled-new-array {v4, v5, v7, v8}, [Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v16

    const-string v13, "lyrics"

    const-string v14, "Lyrics"

    move-object v12, v3

    move-object/from16 v17, v0

    invoke-direct/range {v12 .. v17}, LV1/Q0;-><init>(Ljava/lang/String;Ljava/lang/String;Li0/f;Ljava/util/List;Ljava/util/List;)V

    new-instance v4, LV1/Q0;

    invoke-static {}, Lm0/d;->S()Li0/f;

    move-result-object v15

    const-string v5, "Appearance: choose Light, Dark or System theme. Reduce motion turns off liquid deformation, artwork transitions and the full launch take so the app stays calm and comfortable."

    const-string v7, "Liquid Glass: glass intensity, frosting, refraction, reflection, thickness, animation speed and physics sensitivity all apply live across the interface."

    const-string v8, "Profile: create a local profile with a display name, unique-on-this-device username, bio, optional location, favourite genres and artists, a profile theme (Ember, Aurora, Dusk, Rose, Forest, Gold, Mono) and an optional picture."

    const-string v9, "Profile themes tint your local avatar and profile presentation; the live preview in the editor shows the theme before you save."

    filled-new-array {v5, v7, v8, v9}, [Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v16

    const-string v13, "personalization"

    const-string v14, "Personalization"

    move-object v12, v4

    move-object/from16 v17, v0

    invoke-direct/range {v12 .. v17}, LV1/Q0;-><init>(Ljava/lang/String;Ljava/lang/String;Li0/f;Ljava/util/List;Ljava/util/List;)V

    new-instance v5, LV1/Q0;

    invoke-static {}, Lm0/d;->W()Li0/f;

    move-result-object v15

    const-string v7, "Artwork transitions in the full player: Scatter, Paper Crush, Disappear and Liquid Morph. Pick one in Settings \u2192 Artwork transitions; the preview tile animates the choice."

    const-string v8, "Performance modes in Settings \u2192 Performance: Automatic adapts to the display and thermal state, Balanced keeps full glass styling with a moderate render cost, High Performance targets the display\'s highest supported refresh rate up to 120 Hz, and Battery Saver simplifies shadows and glass effects and caps the refresh request at 60 Hz."

    const-string v9, "The current rendering profile is shown in Settings \u2192 Performance with the real measured frame rate and jank percentage from the Activity window\'s FrameMetrics."

    const-string v10, "Launch Experience settings: enable/disable the launch take, enable/disable the glass-pop sound, reduced-motion handling, duration (1.5\u20134 s) and a live Preview."

    filled-new-array {v7, v8, v9, v10}, [Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v16

    const-string v13, "player-customization"

    const-string v14, "Player Customization"

    move-object v12, v5

    move-object/from16 v17, v0

    invoke-direct/range {v12 .. v17}, LV1/Q0;-><init>(Ljava/lang/String;Ljava/lang/String;Li0/f;Ljava/util/List;Ljava/util/List;)V

    new-instance v7, LV1/Q0;

    invoke-static {}, Lm0/d;->V()Li0/f;

    move-result-object v15

    const-string v11, "Visualizer shows nothing: grant microphone permission when prompted (Android only exposes the live waveform to apps with RECORD_AUDIO). The equalizer and playback work without it."

    const-string v12, "Downloads fail or are slow: check the connection and free storage; partial files are discarded and can be retried from the track menu. Downloaded songs play offline from Library \u2192 Downloads."

    const-string v8, "A track will not play: the on-device engine reports the exact reason (for example an upstream \u201cnot playable\u201d refusal or a network timeout) in the player error banner. Try another result or retry \u2014 the app never substitutes a different song."

    const-string v9, "Lyrics are missing: not every track has a synced or plain lyric entry in LRCLIB. Use Retry on the lyric screen; playback continues without lyrics."

    const-string v10, "No artwork: a cover that cannot be fetched falls back to AR MUSIC\'s original generated cover art for that track."

    const-string v13, "Device feels warm or battery is low: Android\'s Thermal API and Battery Saver are observed automatically. The app simplifies visual effects while keeping audio playback untouched, and restores them when conditions improve."

    const-string v14, "Launch animation does not play: check Settings \u2192 Launch Experience \u2192 Enable launch animation. It also runs only on a fresh app start, never on rotation, resume or process restoration."

    filled-new-array/range {v8 .. v14}, [Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v16

    const-string v13, "troubleshooting"

    const-string v14, "Troubleshooting"

    move-object v12, v7

    move-object/from16 v17, v0

    invoke-direct/range {v12 .. v17}, LV1/Q0;-><init>(Ljava/lang/String;Ljava/lang/String;Li0/f;Ljava/util/List;Ljava/util/List;)V

    new-instance v8, LV1/Q0;

    sget-object v9, Landroid/support/v4/media/session/b;->d:Li0/f;

    if-eqz v9, :cond_0

    :goto_0
    move-object v15, v9

    goto/16 :goto_1

    :cond_0
    new-instance v9, Li0/e;

    const-wide/16 v16, 0x0

    const/16 v20, 0x60

    const-string v11, "Rounded.Lock"

    const/high16 v12, 0x41c00000    # 24.0f

    const/high16 v13, 0x41c00000    # 24.0f

    const/high16 v14, 0x41c00000    # 24.0f

    const/high16 v15, 0x41c00000    # 24.0f

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object v10, v9

    invoke-direct/range {v10 .. v20}, Li0/e;-><init>(Ljava/lang/String;FFFFJIZI)V

    sget v10, Li0/G;->a:I

    new-instance v10, Lc0/S;

    sget-wide v11, Lc0/u;->b:J

    invoke-direct {v10, v11, v12}, Lc0/S;-><init>(J)V

    new-instance v11, LE2/z;

    const/4 v12, 0x3

    const/4 v13, 0x0

    invoke-direct {v11, v12, v13}, LE2/z;-><init>(IZ)V

    const/high16 v12, 0x41900000    # 18.0f

    const/high16 v15, 0x41000000    # 8.0f

    invoke-virtual {v11, v12, v15}, LE2/z;->m(FF)V

    const/high16 v12, -0x40800000    # -1.0f

    invoke-virtual {v11, v12}, LE2/z;->j(F)V

    const/high16 v12, 0x41880000    # 17.0f

    const/high16 v14, 0x40c00000    # 6.0f

    invoke-virtual {v11, v12, v14}, LE2/z;->k(FF)V

    const/high16 v18, -0x3f600000    # -5.0f

    const/high16 v19, -0x3f600000    # -5.0f

    const/16 v16, 0x0

    const v17, -0x3fcf5c29    # -2.76f

    const v20, -0x3ff0a3d7    # -2.24f

    const/high16 v21, -0x3f600000    # -5.0f

    move-object v13, v11

    move v12, v14

    move/from16 v14, v16

    move/from16 v15, v17

    move/from16 v16, v20

    move/from16 v17, v21

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const v13, 0x404f5c29    # 3.24f

    const/high16 v14, 0x40e00000    # 7.0f

    invoke-virtual {v11, v14, v13, v14, v12}, LE2/z;->n(FFFF)V

    const/high16 v15, 0x40000000    # 2.0f

    invoke-virtual {v11, v15}, LE2/z;->r(F)V

    const/high16 v14, 0x41000000    # 8.0f

    invoke-virtual {v11, v12, v14}, LE2/z;->k(FF)V

    const/high16 v18, -0x40000000    # -2.0f

    const/high16 v19, 0x40000000    # 2.0f

    const v16, -0x40733333    # -1.1f

    const/16 v17, 0x0

    const/high16 v20, -0x40000000    # -2.0f

    const v21, 0x3f666666    # 0.9f

    move-object v13, v11

    move v12, v14

    move/from16 v14, v16

    move v12, v15

    move/from16 v15, v17

    move/from16 v16, v20

    move/from16 v17, v21

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const/high16 v15, 0x41200000    # 10.0f

    invoke-virtual {v11, v15}, LE2/z;->r(F)V

    const/high16 v18, 0x40000000    # 2.0f

    const/4 v14, 0x0

    const v16, 0x3f8ccccd    # 1.1f

    const v17, 0x3f666666    # 0.9f

    const/high16 v20, 0x40000000    # 2.0f

    move v12, v15

    move/from16 v15, v16

    move/from16 v16, v17

    move/from16 v17, v20

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const/high16 v15, 0x41400000    # 12.0f

    invoke-virtual {v11, v15}, LE2/z;->j(F)V

    const/high16 v19, -0x40000000    # -2.0f

    const v14, 0x3f8ccccd    # 1.1f

    const/16 v16, 0x0

    const/high16 v17, 0x40000000    # 2.0f

    const v20, -0x4099999a    # -0.9f

    move/from16 v15, v16

    move/from16 v16, v17

    move/from16 v17, v20

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const/high16 v13, 0x41a00000    # 20.0f

    invoke-virtual {v11, v13, v12}, LE2/z;->k(FF)V

    const/high16 v18, -0x40000000    # -2.0f

    const/4 v14, 0x0

    const v15, -0x40733333    # -1.1f

    const v16, -0x4099999a    # -0.9f

    const/high16 v17, -0x40000000    # -2.0f

    move-object v13, v11

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    const/high16 v12, 0x41880000    # 17.0f

    const/high16 v13, 0x41400000    # 12.0f

    invoke-virtual {v11, v13, v12}, LE2/z;->m(FF)V

    const v14, -0x40733333    # -1.1f

    const/4 v15, 0x0

    const/high16 v16, -0x40000000    # -2.0f

    const v17, -0x4099999a    # -0.9f

    move-object v13, v11

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const v12, 0x3f666666    # 0.9f

    const/high16 v13, -0x40000000    # -2.0f

    const/high16 v14, 0x40000000    # 2.0f

    invoke-virtual {v11, v12, v13, v14, v13}, LE2/z;->o(FFFF)V

    invoke-virtual {v11, v14, v12, v14, v14}, LE2/z;->o(FFFF)V

    const v12, -0x4099999a    # -0.9f

    invoke-virtual {v11, v12, v14, v13, v14}, LE2/z;->o(FFFF)V

    invoke-virtual {v11}, LE2/z;->f()V

    const/high16 v12, 0x41100000    # 9.0f

    const/high16 v13, 0x41000000    # 8.0f

    invoke-virtual {v11, v12, v13}, LE2/z;->m(FF)V

    const/high16 v13, 0x40c00000    # 6.0f

    invoke-virtual {v11, v12, v13}, LE2/z;->k(FF)V

    const/high16 v18, 0x40400000    # 3.0f

    const/high16 v19, -0x3fc00000    # -3.0f

    const/4 v14, 0x0

    const v15, -0x402b851f    # -1.66f

    const v16, 0x3fab851f    # 1.34f

    const/high16 v17, -0x3fc00000    # -3.0f

    move-object v13, v11

    invoke-virtual/range {v13 .. v19}, LE2/z;->h(FFFFFF)V

    const v13, 0x3fab851f    # 1.34f

    const/high16 v14, 0x40400000    # 3.0f

    invoke-virtual {v11, v14, v13, v14, v14}, LE2/z;->o(FFFF)V

    const/high16 v13, 0x40000000    # 2.0f

    invoke-virtual {v11, v13}, LE2/z;->r(F)V

    const/high16 v13, 0x41000000    # 8.0f

    invoke-virtual {v11, v12, v13}, LE2/z;->k(FF)V

    invoke-virtual {v11}, LE2/z;->f()V

    iget-object v11, v11, LE2/z;->d:Ljava/util/ArrayList;

    invoke-static {v9, v11, v10}, Li0/e;->a(Li0/e;Ljava/util/ArrayList;Lc0/S;)V

    invoke-virtual {v9}, Li0/e;->b()Li0/f;

    move-result-object v9

    sput-object v9, Landroid/support/v4/media/session/b;->d:Li0/f;

    goto/16 :goto_0

    :goto_1
    const-string v9, "Profiles are local-first. Your profile details, picture, library, playlists, downloads and listening history are stored only on this device \u2014 there is no AR MUSIC account, cloud sync or social network."

    const-string v10, "Usernames are unique only among profiles saved on this device. Nothing is uploaded, so a username does not claim global ownership and no other AR MUSIC user can see your profile."

    const-string v11, "Profile privacy switches (private local presentation, listening history visibility, recently played visibility and picture visibility) control what the local profile screen shows. Profile pictures are copied into app-private storage."

    const-string v12, "Catalogue search and lyrics requests go only to the providers that serve that content (catalogue search and lyrics lookup). Listening history is not uploaded. Exporting your library is a manual file you create and control."

    filled-new-array {v9, v10, v11, v12}, [Ljava/lang/String;

    move-result-object v9

    invoke-static {v9}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v16

    const-string v13, "privacy"

    const-string v14, "Privacy"

    move-object v12, v8

    move-object/from16 v17, v0

    invoke-direct/range {v12 .. v17}, LV1/Q0;-><init>(Ljava/lang/String;Ljava/lang/String;Li0/f;Ljava/util/List;Ljava/util/List;)V

    move-object v0, v6

    move-object v6, v7

    move-object v7, v8

    filled-new-array/range {v0 .. v7}, [LV1/Q0;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LV1/q;->a:Ljava/util/List;

    return-void
.end method

.method public static final a(LD2/a;LJ/p;I)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v10, p1

    move/from16 v11, p2

    const-string v1, "onClose"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v1, 0x37cebc8b

    invoke-virtual {v10, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v11, 0x6

    const/4 v2, 0x2

    const/4 v3, 0x4

    if-nez v1, :cond_1

    invoke-virtual {v10, v0}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    move v1, v3

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    or-int/2addr v1, v11

    goto :goto_1

    :cond_1
    move v1, v11

    :goto_1
    and-int/lit8 v4, v1, 0x3

    if-ne v4, v2, :cond_3

    invoke-virtual/range {p1 .. p1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual/range {p1 .. p1}, LJ/p;->Q()V

    goto/16 :goto_a

    :cond_3
    :goto_2
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v10, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/a;

    sget-object v4, LW1/c;->d:LJ/Y0;

    invoke-virtual {v10, v4}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LW1/b;

    invoke-static/range {p1 .. p1}, LV1/C0;->w(LJ/p;)Z

    move-result v5

    sget-object v6, LV/n;->a:LV/n;

    iget-wide v7, v2, LW1/a;->u:J

    sget-object v9, Lc0/p;->a:LI0/E;

    sget-object v12, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v12, v7, v8, v9}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v13

    const v7, -0x4451be53

    invoke-virtual {v10, v7}, LJ/p;->V(I)V

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    sget-object v8, LJ/l;->a:LJ/W;

    if-ne v7, v8, :cond_4

    new-instance v7, Ls/i;

    invoke-direct {v7}, Ls/i;-><init>()V

    invoke-virtual {v10, v7}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_4
    move-object v14, v7

    check-cast v14, Ls/i;

    const/4 v7, 0x0

    invoke-virtual {v10, v7}, LJ/p;->q(Z)V

    const v9, -0x4451b6ed

    invoke-virtual {v10, v9}, LJ/p;->V(I)V

    and-int/lit8 v1, v1, 0xe

    const/4 v12, 0x1

    if-ne v1, v3, :cond_5

    move v1, v12

    goto :goto_3

    :cond_5
    move v1, v7

    :goto_3
    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_6

    if-ne v3, v8, :cond_7

    :cond_6
    new-instance v3, LV1/a;

    const/4 v1, 0x1

    invoke-direct {v3, v0, v1}, LV1/a;-><init>(LD2/a;I)V

    invoke-virtual {v10, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7
    move-object/from16 v17, v3

    check-cast v17, LD2/a;

    invoke-virtual {v10, v7}, LJ/p;->q(Z)V

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x1c

    invoke-static/range {v13 .. v18}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v1

    sget-object v3, LV/b;->h:LV/i;

    invoke-static {v3, v7}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v3

    iget v9, v10, LJ/p;->P:I

    invoke-virtual/range {p1 .. p1}, LJ/p;->n()LJ/n0;

    move-result-object v13

    invoke-static {v10, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v14, Lu0/k;->c:Lu0/j;

    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p1 .. p1}, LJ/p;->Z()V

    iget-boolean v15, v10, LJ/p;->O:Z

    if-eqz v15, :cond_8

    invoke-virtual {v10, v14}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_8
    invoke-virtual/range {p1 .. p1}, LJ/p;->i0()V

    :goto_4
    sget-object v14, Lu0/j;->f:Lu0/h;

    invoke-static {v14, v10, v3}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->e:Lu0/h;

    invoke-static {v3, v10, v13}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v3, Lu0/j;->g:Lu0/h;

    iget-boolean v13, v10, LJ/p;->O:Z

    if-nez v13, :cond_9

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v13

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v13, v14}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_a

    :cond_9
    invoke-static {v9, v10, v9, v3}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_a
    sget-object v3, Lu0/j;->d:Lu0/h;

    invoke-static {v3, v10, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v1, 0x18

    if-eqz v5, :cond_b

    const/16 v3, 0x8

    int-to-float v3, v3

    goto :goto_5

    :cond_b
    int-to-float v3, v1

    :goto_5
    if-eqz v5, :cond_c

    const/16 v9, 0xa

    :goto_6
    int-to-float v9, v9

    goto :goto_7

    :cond_c
    const/16 v9, 0x1a

    goto :goto_6

    :goto_7
    invoke-static {v6, v3, v9}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v3

    const/high16 v6, 0x3f800000    # 1.0f

    invoke-static {v3, v6}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v3

    const/16 v6, 0x35c

    int-to-float v6, v6

    invoke-static {v3, v6}, Landroidx/compose/foundation/layout/a;->y(LV/q;F)LV/q;

    move-result-object v3

    const v6, 0x3f75c28f    # 0.96f

    invoke-static {v3, v6}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v13

    const v3, -0x16fa8e14

    invoke-virtual {v10, v3}, LJ/p;->V(I)V

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v8, :cond_d

    new-instance v3, Ls/i;

    invoke-direct {v3}, Ls/i;-><init>()V

    invoke-virtual {v10, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_d
    move-object v14, v3

    check-cast v14, Ls/i;

    const v3, -0x16fa86b8

    invoke-static {v10, v7, v3}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v8, :cond_e

    new-instance v3, LF1/e;

    const/4 v6, 0x3

    invoke-direct {v3, v6}, LF1/e;-><init>(I)V

    invoke-virtual {v10, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_e
    move-object/from16 v17, v3

    check-cast v17, LD2/a;

    invoke-virtual {v10, v7}, LJ/p;->q(Z)V

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v18, 0x1c

    invoke-static/range {v13 .. v18}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v3

    if-eqz v5, :cond_f

    const/16 v6, 0x1c

    :goto_8
    int-to-float v6, v6

    goto :goto_9

    :cond_f
    const/16 v6, 0x24

    goto :goto_8

    :goto_9
    int-to-float v7, v7

    new-instance v8, Lt/Z;

    invoke-direct {v8, v7, v7, v7, v7}, Lt/Z;-><init>(FFFF)V

    int-to-float v7, v1

    new-instance v1, LV1/j;

    invoke-direct {v1, v5, v0, v4, v2}, LV1/j;-><init>(ZLD2/a;LW1/b;LW1/a;)V

    const v2, -0x49c05a9e

    invoke-static {v2, v1, v10}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v9

    const/16 v13, 0x10

    const/4 v5, 0x0

    const v14, 0x30d80

    move-object v1, v3

    move v2, v6

    move-object v3, v8

    move v4, v7

    move-object v6, v9

    move-object/from16 v7, p1

    move v8, v14

    move v9, v13

    invoke-static/range {v1 .. v9}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual {v10, v12}, LJ/p;->q(Z)V

    :goto_a
    invoke-virtual/range {p1 .. p1}, LJ/p;->u()LJ/s0;

    move-result-object v1

    if-eqz v1, :cond_10

    new-instance v2, LV1/b;

    const/4 v3, 0x1

    invoke-direct {v2, v11, v3, v0}, LV1/b;-><init>(IILD2/a;)V

    iput-object v2, v1, LJ/s0;->d:LD2/e;

    :cond_10
    return-void
.end method

.method public static final b(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 4

    const-string v0, "state"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "vm"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x39581e66

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p3, 0x30

    const/16 v1, 0x10

    if-nez v0, :cond_1

    invoke-virtual {p2, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x20

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v0, v0, 0x11

    if-ne v0, v1, :cond_3

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_3

    :cond_3
    :goto_2
    const v0, -0x59197789

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    invoke-virtual {p2, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LJ/l;->a:LJ/W;

    if-nez v0, :cond_4

    if-ne v1, v2, :cond_5

    :cond_4
    new-instance v1, LV1/f;

    const/4 v0, 0x2

    invoke-direct {v1, p1, v0}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {p2, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_5
    check-cast v1, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    const/4 v3, 0x1

    invoke-static {v0, v1, p2, v0, v3}, Lp3/l;->c(ZLD2/a;LJ/p;II)V

    const v1, -0x59196fe9

    invoke-virtual {p2, v1}, LJ/p;->V(I)V

    invoke-virtual {p2, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_6

    if-ne v3, v2, :cond_7

    :cond_6
    new-instance v3, LV1/f;

    const/4 v1, 0x3

    invoke-direct {v3, p1, v1}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {p2, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7
    check-cast v3, LD2/a;

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    invoke-static {v3, p2, v0}, LV1/q;->a(LD2/a;LJ/p;I)V

    :goto_3
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_8

    new-instance v0, LV1/g;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, p3, v1}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_8
    return-void
.end method

.method public static final c(Ljava/lang/String;Ljava/lang/String;LJ/p;I)V
    .locals 44

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v0, p2

    move/from16 v15, p3

    const v1, -0xdbc3552

    invoke-virtual {v0, v1}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v1, v15, 0x6

    if-nez v1, :cond_1

    invoke-virtual {v0, v2}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v15

    goto :goto_1

    :cond_1
    move v1, v15

    :goto_1
    and-int/lit8 v4, v15, 0x30

    if-nez v4, :cond_3

    invoke-virtual {v0, v3}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v1, v4

    :cond_3
    move/from16 v25, v1

    and-int/lit8 v1, v25, 0x13

    const/16 v4, 0x12

    if-ne v1, v4, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    goto/16 :goto_5

    :cond_5
    :goto_3
    sget-object v1, LW1/c;->c:LJ/Y0;

    invoke-virtual {v0, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v13, v1

    check-cast v13, LW1/a;

    sget-object v1, LW1/c;->d:LJ/Y0;

    invoke-virtual {v0, v1}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v1

    move-object v14, v1

    check-cast v14, LW1/b;

    sget-object v1, LV/n;->a:LV/n;

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v1, v4}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    const/4 v5, 0x5

    int-to-float v5, v5

    const/4 v6, 0x0

    const/4 v12, 0x1

    invoke-static {v1, v6, v5, v12}, Landroidx/compose/foundation/layout/a;->p(LV/q;FFI)LV/q;

    move-result-object v1

    sget-object v5, Lt/i;->f:Lt/d;

    sget-object v6, LV/b;->m:LV/h;

    const/16 v7, 0x36

    invoke-static {v5, v6, v0, v7}, Lt/d0;->b(Lt/e;LV/h;LJ/p;I)Lt/e0;

    move-result-object v5

    iget v6, v0, LJ/p;->P:I

    invoke-virtual/range {p2 .. p2}, LJ/p;->n()LJ/n0;

    move-result-object v7

    invoke-static {v0, v1}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v1

    sget-object v8, Lu0/k;->c:Lu0/j;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p2 .. p2}, LJ/p;->Z()V

    iget-boolean v9, v0, LJ/p;->O:Z

    if-eqz v9, :cond_6

    invoke-virtual {v0, v8}, LJ/p;->m(LD2/a;)V

    goto :goto_4

    :cond_6
    invoke-virtual/range {p2 .. p2}, LJ/p;->i0()V

    :goto_4
    sget-object v8, Lu0/j;->f:Lu0/h;

    invoke-static {v8, v0, v5}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->e:Lu0/h;

    invoke-static {v5, v0, v7}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v5, Lu0/j;->g:Lu0/h;

    iget-boolean v7, v0, LJ/p;->O:Z

    if-nez v7, :cond_7

    invoke-virtual/range {p2 .. p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v7, v8}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_8

    :cond_7
    invoke-static {v6, v0, v6, v5}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_8
    sget-object v5, Lu0/j;->d:Lu0/h;

    invoke-static {v5, v0, v1}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    iget-object v11, v14, LW1/b;->k:LD0/J;

    iget-wide v9, v13, LW1/a;->d:J

    invoke-static {v4}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    and-int/lit8 v22, v25, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v16, 0x0

    move-wide/from16 v20, v9

    move-wide/from16 v9, v16

    const/16 v16, 0x0

    move-object/from16 v26, v11

    move-object/from16 v11, v16

    move-object/from16 v12, v16

    const-wide/16 v16, 0x0

    move-object/from16 v27, v13

    move-object/from16 v28, v14

    move-wide/from16 v13, v16

    const/16 v16, 0x0

    move/from16 v15, v16

    const/16 v17, 0x0

    const/16 v23, 0x0

    const v24, 0xfff8

    move-object/from16 v0, p0

    move-wide/from16 v2, v20

    move-object/from16 v20, v26

    move-object/from16 v21, p2

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    sget-object v34, LI0/y;->i:LI0/y;

    const/16 v41, 0x0

    const/16 v42, 0x0

    move-object/from16 v1, v28

    iget-object v0, v1, LW1/b;->k:LD0/J;

    const-wide/16 v30, 0x0

    const-wide/16 v32, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const-wide/16 v39, 0x0

    const v43, 0xfffffb

    move-object/from16 v29, v0

    invoke-static/range {v29 .. v43}, LD0/J;->b(LD0/J;JJLI0/y;LI0/s;LI0/l;JJLD0/w;LO0/e;I)LD0/J;

    move-result-object v20

    const v0, 0x3fb33333    # 1.4f

    invoke-static {v0}, Lt/f0;->c(F)LV/q;

    move-result-object v1

    new-instance v12, LO0/g;

    const/4 v0, 0x6

    invoke-direct {v12, v0}, LO0/g;-><init>(I)V

    shr-int/lit8 v0, v25, 0x3

    and-int/lit8 v22, v0, 0xe

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v0, v27

    iget-wide v2, v0, LW1/a;->b:J

    const-wide/16 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v23, 0x0

    const v24, 0xfdf8

    move-object/from16 v0, p1

    move-object/from16 v21, p2

    invoke-static/range {v0 .. v24}, LG/M;->b(Ljava/lang/String;LV/q;JJLI0/s;LI0/y;LI0/l;JLO0/h;LO0/g;JIZIILD2/c;LD0/J;LJ/p;III)V

    move-object/from16 v0, p2

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LJ/p;->q(Z)V

    :goto_5
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_9

    new-instance v1, LV1/d;

    const/4 v2, 0x0

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move/from16 v5, p3

    invoke-direct {v1, v5, v2, v3, v4}, LV1/d;-><init>(IILjava/lang/String;Ljava/lang/String;)V

    iput-object v1, v0, LJ/s0;->d:LD2/e;

    :cond_9
    return-void
.end method

.method public static final d(Li0/f;Ljava/lang/String;Ljava/lang/String;ZLJ/p;II)V
    .locals 17

    move-object/from16 v9, p4

    move/from16 v10, p5

    const v0, -0xe58cc2c

    invoke-virtual {v9, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v10, 0x6

    move-object/from16 v11, p0

    if-nez v0, :cond_1

    invoke-virtual {v9, v11}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v10

    goto :goto_1

    :cond_1
    move v0, v10

    :goto_1
    and-int/lit8 v1, v10, 0x30

    move-object/from16 v12, p1

    if-nez v1, :cond_3

    invoke-virtual {v9, v12}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, v10, 0x180

    move-object/from16 v13, p2

    if-nez v1, :cond_5

    invoke-virtual {v9, v13}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit8 v1, p6, 0x8

    if-eqz v1, :cond_7

    or-int/lit16 v0, v0, 0xc00

    :cond_6
    move/from16 v2, p3

    goto :goto_5

    :cond_7
    and-int/lit16 v2, v10, 0xc00

    if-nez v2, :cond_6

    move/from16 v2, p3

    invoke-virtual {v9, v2}, LJ/p;->h(Z)Z

    move-result v3

    if-eqz v3, :cond_8

    const/16 v3, 0x800

    goto :goto_4

    :cond_8
    const/16 v3, 0x400

    :goto_4
    or-int/2addr v0, v3

    :goto_5
    and-int/lit16 v0, v0, 0x493

    const/16 v3, 0x492

    if-ne v0, v3, :cond_a

    invoke-virtual/range {p4 .. p4}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_9

    goto :goto_6

    :cond_9
    invoke-virtual/range {p4 .. p4}, LJ/p;->Q()V

    move v4, v2

    goto :goto_8

    :cond_a
    :goto_6
    if-eqz v1, :cond_b

    const/4 v0, 0x0

    move v14, v0

    goto :goto_7

    :cond_b
    move v14, v2

    :goto_7
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v9, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v9, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, LW1/b;

    sget-object v0, LV/n;->a:LV/n;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v0

    const/16 v1, 0x1a

    int-to-float v8, v1

    const/16 v1, 0x12

    int-to-float v1, v1

    new-instance v15, Lt/Z;

    invoke-direct {v15, v1, v1, v1, v1}, Lt/Z;-><init>(FFFF)V

    const/4 v1, 0x6

    int-to-float v7, v1

    new-instance v6, LV1/k;

    move-object v1, v6

    move-object/from16 v2, p2

    move v4, v14

    move-object v10, v6

    move-object/from16 v6, p1

    move/from16 v16, v7

    move-object/from16 v7, p0

    invoke-direct/range {v1 .. v7}, LV1/k;-><init>(Ljava/lang/String;LW1/b;ZLW1/a;Ljava/lang/String;Li0/f;)V

    const v1, 0x6a78abe3

    invoke-static {v1, v10, v9}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v5

    const/16 v10, 0x10

    const/4 v4, 0x0

    const v7, 0x30db6

    move v1, v8

    move-object v2, v15

    move/from16 v3, v16

    move-object/from16 v6, p4

    move v8, v10

    invoke-static/range {v0 .. v8}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    move v4, v14

    :goto_8
    invoke-virtual/range {p4 .. p4}, LJ/p;->u()LJ/s0;

    move-result-object v7

    if-eqz v7, :cond_c

    new-instance v8, LV1/c;

    move-object v0, v8

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v5, p5

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, LV1/c;-><init>(Li0/f;Ljava/lang/String;Ljava/lang/String;ZII)V

    iput-object v8, v7, LJ/s0;->d:LD2/e;

    :cond_c
    return-void
.end method

.method public static final e(LD2/a;LJ/p;I)V
    .locals 24

    move-object/from16 v8, p0

    move-object/from16 v15, p1

    move/from16 v14, p2

    const-string v0, "onClose"

    invoke-static {v0, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, 0x786c812a

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    const/4 v2, 0x2

    if-nez v0, :cond_1

    invoke-virtual {v15, v8}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    or-int/2addr v0, v14

    goto :goto_1

    :cond_1
    move v0, v14

    :goto_1
    and-int/lit8 v3, v0, 0x3

    if-ne v3, v2, :cond_3

    invoke-virtual/range {p1 .. p1}, LJ/p;->C()Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual/range {p1 .. p1}, LJ/p;->Q()V

    move v0, v14

    move-object v3, v15

    goto/16 :goto_10

    :cond_3
    :goto_2
    sget-object v2, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v2}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LW1/a;

    sget-object v3, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v3}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LW1/b;

    invoke-static/range {p1 .. p1}, LV1/C0;->w(LJ/p;)Z

    move-result v3

    const v5, 0x6357a6f0

    invoke-virtual {v15, v5}, LJ/p;->V(I)V

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v5

    sget-object v6, LJ/l;->a:LJ/W;

    if-ne v5, v6, :cond_4

    sget-object v5, LJ/W;->i:LJ/W;

    const-string v7, ""

    invoke-static {v7, v5}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object v5

    invoke-virtual {v15, v5}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_4
    check-cast v5, LJ/c0;

    const/4 v7, 0x0

    invoke-virtual {v15, v7}, LJ/p;->q(Z)V

    invoke-interface {v5}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    invoke-static {v9}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    sget-object v10, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v9, v10}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v9

    const-string v10, "toLowerCase(...)"

    invoke-static {v10, v9}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const v11, 0x6357b325

    invoke-virtual {v15, v11}, LJ/p;->V(I)V

    invoke-virtual {v15, v9}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v11

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v11, :cond_5

    if-ne v12, v6, :cond_f

    :cond_5
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v11

    sget-object v12, LV1/q;->a:Ljava/util/List;

    if-nez v11, :cond_6

    goto/16 :goto_8

    :cond_6
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_3
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_e

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    move-object v1, v13

    check-cast v1, LV1/Q0;

    iget-object v7, v1, LV1/Q0;->b:Ljava/lang/String;

    move-object/from16 v18, v12

    sget-object v12, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v7, v12}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v10, v7}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v12, 0x0

    invoke-static {v7, v9, v12}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-nez v7, :cond_d

    iget-object v7, v1, LV1/Q0;->d:Ljava/util/List;

    if-eqz v7, :cond_7

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v12

    if-eqz v12, :cond_7

    goto :goto_5

    :cond_7
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_9

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    move-object/from16 v19, v7

    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v12, v7}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v10, v7}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v12, 0x0

    invoke-static {v7, v9, v12}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-eqz v7, :cond_8

    goto :goto_7

    :cond_8
    move-object/from16 v7, v19

    goto :goto_4

    :cond_9
    :goto_5
    iget-object v1, v1, LV1/Q0;->e:Ljava/util/List;

    if-eqz v1, :cond_a

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_a

    goto :goto_6

    :cond_a
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_b
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    sget-object v12, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v7, v12}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v10, v7}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v12, 0x0

    invoke-static {v7, v9, v12}, LN2/o;->v0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v7

    if-eqz v7, :cond_b

    goto :goto_7

    :cond_c
    :goto_6
    move-object/from16 v12, v18

    const/4 v7, 0x0

    goto/16 :goto_3

    :cond_d
    :goto_7
    invoke-virtual {v11, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_e
    move-object v12, v11

    :goto_8
    invoke-virtual {v15, v12}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_f
    move-object v7, v12

    check-cast v7, Ljava/util/List;

    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    sget-object v1, LV/n;->a:LV/n;

    iget-wide v10, v2, LW1/a;->u:J

    sget-object v12, Lc0/p;->a:LI0/E;

    sget-object v13, Landroidx/compose/foundation/layout/a;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-static {v13, v10, v11, v12}, Landroidx/compose/foundation/a;->b(LV/q;JLc0/P;)LV/q;

    move-result-object v18

    const v10, 0x6357e8f8

    invoke-virtual {v15, v10}, LJ/p;->V(I)V

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v6, :cond_10

    new-instance v10, Ls/i;

    invoke-direct {v10}, Ls/i;-><init>()V

    invoke-virtual {v15, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_10
    move-object/from16 v19, v10

    check-cast v19, Ls/i;

    const/4 v10, 0x0

    invoke-virtual {v15, v10}, LJ/p;->q(Z)V

    const v10, 0x6357f05e

    invoke-virtual {v15, v10}, LJ/p;->V(I)V

    and-int/lit8 v0, v0, 0xe

    const/4 v10, 0x4

    if-ne v0, v10, :cond_11

    const/4 v0, 0x1

    goto :goto_9

    :cond_11
    const/4 v0, 0x0

    :goto_9
    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_12

    if-ne v10, v6, :cond_13

    :cond_12
    new-instance v10, LV1/a;

    const/4 v0, 0x0

    invoke-direct {v10, v8, v0}, LV1/a;-><init>(LD2/a;I)V

    invoke-virtual {v15, v10}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_13
    move-object/from16 v22, v10

    check-cast v22, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {v15, v0}, LJ/p;->q(Z)V

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x1c

    invoke-static/range {v18 .. v23}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v0

    sget-object v10, LV/b;->h:LV/i;

    const/4 v11, 0x0

    invoke-static {v10, v11}, Lt/n;->e(LV/d;Z)Ls0/H;

    move-result-object v10

    iget v11, v15, LJ/p;->P:I

    invoke-virtual/range {p1 .. p1}, LJ/p;->n()LJ/n0;

    move-result-object v12

    invoke-static {v15, v0}, LV/a;->d(LJ/p;LV/q;)LV/q;

    move-result-object v0

    sget-object v16, Lu0/k;->c:Lu0/j;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, Lu0/j;->b:Lu0/i;

    invoke-virtual/range {p1 .. p1}, LJ/p;->Z()V

    iget-boolean v14, v15, LJ/p;->O:Z

    if-eqz v14, :cond_14

    invoke-virtual {v15, v13}, LJ/p;->m(LD2/a;)V

    goto :goto_a

    :cond_14
    invoke-virtual/range {p1 .. p1}, LJ/p;->i0()V

    :goto_a
    sget-object v13, Lu0/j;->f:Lu0/h;

    invoke-static {v13, v15, v10}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->e:Lu0/h;

    invoke-static {v10, v15, v12}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    sget-object v10, Lu0/j;->g:Lu0/h;

    iget-boolean v12, v15, LJ/p;->O:Z

    if-nez v12, :cond_15

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v12, v13}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_16

    :cond_15
    invoke-static {v11, v15, v11, v10}, Lm0/a;->h(ILJ/p;ILu0/h;)V

    :cond_16
    sget-object v10, Lu0/j;->d:Lu0/h;

    invoke-static {v10, v15, v0}, LJ/d;->V(LD2/e;LJ/p;Ljava/lang/Object;)V

    const/16 v0, 0x18

    if-eqz v3, :cond_17

    const/16 v10, 0x8

    int-to-float v10, v10

    goto :goto_b

    :cond_17
    int-to-float v10, v0

    :goto_b
    if-eqz v3, :cond_18

    const/16 v11, 0xa

    :goto_c
    int-to-float v11, v11

    goto :goto_d

    :cond_18
    const/16 v11, 0x1a

    goto :goto_c

    :goto_d
    invoke-static {v1, v10, v11}, Landroidx/compose/foundation/layout/a;->o(LV/q;FF)LV/q;

    move-result-object v1

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-static {v1, v10}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v1

    const/16 v10, 0x384

    int-to-float v10, v10

    invoke-static {v1, v10}, Landroidx/compose/foundation/layout/a;->y(LV/q;F)LV/q;

    move-result-object v1

    const v10, 0x3f75c28f    # 0.96f

    invoke-static {v1, v10}, Landroidx/compose/foundation/layout/a;->f(LV/q;F)LV/q;

    move-result-object v18

    const v1, 0x3bac90b7

    invoke-virtual {v15, v1}, LJ/p;->V(I)V

    invoke-virtual/range {p1 .. p1}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v6, :cond_19

    new-instance v1, Ls/i;

    invoke-direct {v1}, Ls/i;-><init>()V

    invoke-virtual {v15, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_19
    move-object/from16 v19, v1

    check-cast v19, Ls/i;

    const v1, 0x3bac9813

    const/4 v10, 0x0

    invoke-static {v15, v10, v1}, LB/j;->f(LJ/p;ZI)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v6, :cond_1a

    new-instance v1, LF1/e;

    const/4 v6, 0x3

    invoke-direct {v1, v6}, LF1/e;-><init>(I)V

    invoke-virtual {v15, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_1a
    move-object/from16 v22, v1

    check-cast v22, LD2/a;

    const/4 v1, 0x0

    invoke-virtual {v15, v1}, LJ/p;->q(Z)V

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x1c

    invoke-static/range {v18 .. v23}, Landroidx/compose/foundation/a;->e(LV/q;Ls/i;Lp/Z;ZLD2/a;I)LV/q;

    move-result-object v10

    if-eqz v3, :cond_1b

    const/16 v1, 0x1c

    :goto_e
    int-to-float v1, v1

    move v11, v1

    const/4 v1, 0x0

    goto :goto_f

    :cond_1b
    const/16 v1, 0x24

    goto :goto_e

    :goto_f
    int-to-float v1, v1

    new-instance v12, Lt/Z;

    invoke-direct {v12, v1, v1, v1, v1}, Lt/Z;-><init>(FFFF)V

    int-to-float v13, v0

    new-instance v14, LV1/o;

    move-object v0, v14

    move v1, v3

    move-object/from16 v3, p0

    move-object v6, v7

    move-object v7, v9

    invoke-direct/range {v0 .. v7}, LV1/o;-><init>(ZLW1/a;LD2/a;LW1/b;LJ/c0;Ljava/util/List;Ljava/lang/String;)V

    const v0, -0x4bd433cd    # -1.5999903E-7f

    invoke-static {v0, v14, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v14

    const/16 v17, 0x10

    const/4 v0, 0x0

    const v1, 0x30d80

    move-object v9, v10

    move v10, v11

    move-object v11, v12

    move v12, v13

    const/4 v2, 0x1

    move v13, v0

    move/from16 v0, p2

    move-object v3, v15

    move-object/from16 v15, p1

    move/from16 v16, v1

    invoke-static/range {v9 .. v17}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    invoke-virtual {v3, v2}, LJ/p;->q(Z)V

    :goto_10
    invoke-virtual/range {p1 .. p1}, LJ/p;->u()LJ/s0;

    move-result-object v1

    if-eqz v1, :cond_1c

    new-instance v2, LV1/b;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3, v8}, LV1/b;-><init>(IILD2/a;)V

    iput-object v2, v1, LJ/s0;->d:LD2/e;

    :cond_1c
    return-void
.end method

.method public static final f(LV1/j4;LV1/S2;LJ/p;I)V
    .locals 4

    const-string v0, "state"

    invoke-static {v0, p0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "vm"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const v0, -0x152f137b

    invoke-virtual {p2, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, p3, 0x30

    const/16 v1, 0x10

    if-nez v0, :cond_1

    invoke-virtual {p2, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x20

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v0, v0, 0x11

    if-ne v0, v1, :cond_3

    invoke-virtual {p2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p2}, LJ/p;->Q()V

    goto :goto_3

    :cond_3
    :goto_2
    const v0, 0x4e8ffda2

    invoke-virtual {p2, v0}, LJ/p;->V(I)V

    invoke-virtual {p2, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v1

    sget-object v2, LJ/l;->a:LJ/W;

    if-nez v0, :cond_4

    if-ne v1, v2, :cond_5

    :cond_4
    new-instance v1, LV1/f;

    const/4 v0, 0x0

    invoke-direct {v1, p1, v0}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {p2, v1}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_5
    check-cast v1, LD2/a;

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    const/4 v3, 0x1

    invoke-static {v0, v1, p2, v0, v3}, Lp3/l;->c(ZLD2/a;LJ/p;II)V

    const v1, 0x4e900462

    invoke-virtual {p2, v1}, LJ/p;->V(I)V

    invoke-virtual {p2, p1}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p2}, LJ/p;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_6

    if-ne v3, v2, :cond_7

    :cond_6
    new-instance v3, LV1/f;

    const/4 v1, 0x1

    invoke-direct {v3, p1, v1}, LV1/f;-><init>(LV1/S2;I)V

    invoke-virtual {p2, v3}, LJ/p;->f0(Ljava/lang/Object;)V

    :cond_7
    check-cast v3, LD2/a;

    invoke-virtual {p2, v0}, LJ/p;->q(Z)V

    invoke-static {v3, p2, v0}, LV1/q;->e(LD2/a;LJ/p;I)V

    :goto_3
    invoke-virtual {p2}, LJ/p;->u()LJ/s0;

    move-result-object p2

    if-eqz p2, :cond_8

    new-instance v0, LV1/g;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p3, v1}, LV1/g;-><init>(LV1/j4;LV1/S2;II)V

    iput-object v0, p2, LJ/s0;->d:LD2/e;

    :cond_8
    return-void
.end method

.method public static final g(LV1/Q0;Ljava/lang/String;LJ/p;I)V
    .locals 17

    move-object/from16 v6, p0

    move-object/from16 v7, p1

    move-object/from16 v15, p2

    move/from16 v14, p3

    const v0, -0x4f3c28e8

    invoke-virtual {v15, v0}, LJ/p;->X(I)LJ/p;

    and-int/lit8 v0, v14, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v15, v6}, LJ/p;->i(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v14

    goto :goto_1

    :cond_1
    move v0, v14

    :goto_1
    and-int/lit8 v1, v14, 0x30

    if-nez v1, :cond_3

    invoke-virtual {v15, v7}, LJ/p;->g(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v0, v0, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_5

    invoke-virtual/range {p2 .. p2}, LJ/p;->C()Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->Q()V

    move v1, v14

    goto :goto_4

    :cond_5
    :goto_3
    sget-object v0, LW1/c;->c:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, LW1/a;

    sget-object v0, LW1/c;->d:LJ/Y0;

    invoke-virtual {v15, v0}, LJ/p;->l(LJ/p0;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LW1/b;

    sget-object v0, LV/n;->a:LV/n;

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v0, v2}, Landroidx/compose/foundation/layout/a;->h(LV/q;F)LV/q;

    move-result-object v8

    const/16 v0, 0x1a

    int-to-float v9, v0

    int-to-float v0, v1

    new-instance v10, Lt/Z;

    invoke-direct {v10, v0, v0, v0, v0}, Lt/Z;-><init>(FFFF)V

    const/4 v0, 0x6

    int-to-float v11, v0

    new-instance v12, LV1/p;

    const/4 v5, 0x0

    move-object v0, v12

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    invoke-direct/range {v0 .. v5}, LV1/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const v0, -0x679df919

    invoke-static {v0, v12, v15}, LR/f;->b(ILq2/e;LJ/p;)LR/a;

    move-result-object v13

    const/16 v16, 0x10

    const/4 v12, 0x0

    const v0, 0x30db6

    move v1, v14

    move-object/from16 v14, p2

    move v15, v0

    invoke-static/range {v8 .. v16}, LV1/C0;->l(LV/q;FLt/Z;FFLR/a;LJ/p;II)V

    :goto_4
    invoke-virtual/range {p2 .. p2}, LJ/p;->u()LJ/s0;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v2, LV1/e;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3, v6, v7}, LV1/e;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    iput-object v2, v0, LJ/s0;->d:LD2/e;

    :cond_6
    return-void
.end method
