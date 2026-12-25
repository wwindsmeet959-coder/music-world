.class public final LV1/S2;
.super Landroidx/lifecycle/T;
.source "SourceFile"


# instance fields
.field public A:Z

.field public final B:Ljava/util/ArrayList;

.field public C:Z

.field public D:I

.field public E:LQ2/B;

.field public F:Z

.field public G:LQ2/B;

.field public H:LQ2/B;

.field public I:Ljava/lang/String;

.field public J:LQ2/B;

.field public K:I

.field public L:LQ2/B;

.field public M:LQ2/B;

.field public N:J

.field public final O:Ljava/util/LinkedHashMap;

.field public final P:LV1/t2;

.field public final b:Landroid/content/Context;

.field public final c:Lcom/ar/music/app/data/remote/ArApi;

.field public final d:Lcom/ar/music/app/data/prefs/UserPrefsStore;

.field public final e:Lcom/ar/music/app/data/db/TrackDao;

.field public final f:Lcom/ar/music/app/data/db/PlaylistDao;

.field public final g:Lcom/ar/music/app/data/db/DownloadDao;

.field public final h:Lcom/ar/music/app/playback/OfflineDownloadManager;

.field public final i:Lcom/ar/music/app/playback/AudioEffectsManager;

.field public final j:Le3/c;

.field public final k:Lcom/ar/music/app/data/ProfileRepository;

.field public final l:LU1/l;

.field public final m:LT2/Q;

.field public final n:LT2/A;

.field public final o:LT2/Q;

.field public final p:LT2/A;

.field public final q:LT2/Q;

.field public final r:LT2/A;

.field public final s:LT2/O;

.field public final t:LT2/O;

.field public u:Landroidx/media3/session/MediaController;

.field public v:Z

.field public w:Z

.field public x:Z

.field public y:Z

.field public z:Lcom/ar/music/app/data/PlaybackSnapshot;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/ar/music/app/data/remote/ArApi;Lcom/ar/music/app/data/prefs/UserPrefsStore;Lcom/ar/music/app/data/db/TrackDao;Lcom/ar/music/app/data/db/PlaylistDao;Lcom/ar/music/app/data/db/DownloadDao;Lcom/ar/music/app/playback/OfflineDownloadManager;Lcom/ar/music/app/playback/AudioEffectsManager;Le3/c;Lcom/ar/music/app/data/ProfileRepository;LU1/l;)V
    .locals 63

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    const-string v12, "appContext"

    invoke-static {v12, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "api"

    invoke-static {v12, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "prefs"

    invoke-static {v12, v3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "trackDao"

    invoke-static {v12, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "playlistDao"

    invoke-static {v12, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "downloadDao"

    invoke-static {v12, v6}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "offline"

    invoke-static {v12, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "effects"

    invoke-static {v12, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "json"

    invoke-static {v12, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "profileRepo"

    invoke-static {v12, v10}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v12, "governor"

    invoke-static {v12, v11}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct/range {p0 .. p0}, Landroidx/lifecycle/T;-><init>()V

    iput-object v1, v0, LV1/S2;->b:Landroid/content/Context;

    iput-object v2, v0, LV1/S2;->c:Lcom/ar/music/app/data/remote/ArApi;

    iput-object v3, v0, LV1/S2;->d:Lcom/ar/music/app/data/prefs/UserPrefsStore;

    iput-object v4, v0, LV1/S2;->e:Lcom/ar/music/app/data/db/TrackDao;

    iput-object v5, v0, LV1/S2;->f:Lcom/ar/music/app/data/db/PlaylistDao;

    iput-object v6, v0, LV1/S2;->g:Lcom/ar/music/app/data/db/DownloadDao;

    iput-object v7, v0, LV1/S2;->h:Lcom/ar/music/app/playback/OfflineDownloadManager;

    iput-object v8, v0, LV1/S2;->i:Lcom/ar/music/app/playback/AudioEffectsManager;

    iput-object v9, v0, LV1/S2;->j:Le3/c;

    iput-object v10, v0, LV1/S2;->k:Lcom/ar/music/app/data/ProfileRepository;

    iput-object v11, v0, LV1/S2;->l:LU1/l;

    new-instance v2, LV1/j4;

    new-instance v3, Lcom/ar/music/app/data/Settings;

    move-object v9, v3

    const v33, 0x7fffff

    const/16 v34, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    invoke-direct/range {v9 .. v34}, Lcom/ar/music/app/data/Settings;-><init>(Ljava/lang/String;Ljava/lang/String;FFFFFFFZLjava/lang/String;Ljava/lang/String;ZIZFZLjava/util/List;FZZZFILE2/g;)V

    new-instance v17, Lcom/ar/music/app/data/LibrarySnapshot;

    const/16 v41, 0x1f

    const/16 v42, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    move-object/from16 v35, v17

    invoke-direct/range {v35 .. v42}, Lcom/ar/music/app/data/LibrarySnapshot;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;ILE2/g;)V

    sget-object v24, Lr2/u;->d:Lr2/u;

    sget-object v48, Lr2/t;->d:Lr2/t;

    sget-object v23, Lr2/v;->d:Lr2/v;

    sget-object v25, LV1/T2;->e:LV1/T2;

    sget-object v26, LV1/C1;->d:LV1/C1;

    new-instance v57, LV1/R0;

    const/4 v4, 0x0

    const-string v5, "idle"

    const-string v6, ""

    move-object/from16 p2, v57

    move-object/from16 p3, v5

    move-object/from16 p4, v48

    move-object/from16 p5, v48

    move-object/from16 p6, v6

    move-object/from16 p7, v4

    invoke-direct/range {p2 .. p7}, LV1/R0;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v58, LV1/Q3;

    invoke-direct/range {v58 .. v58}, LV1/Q3;-><init>()V

    new-instance v4, LV1/W3;

    const/16 v5, 0xf

    const/4 v6, 0x0

    invoke-direct {v4, v6, v6, v5}, LV1/W3;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v5, LV1/a2;

    const/4 v7, 0x0

    const-string v9, ""

    invoke-direct {v5, v9, v7, v6, v6}, LV1/a2;-><init>(Ljava/lang/String;ZLcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;)V

    new-instance v62, LU1/n;

    invoke-direct/range {v62 .. v62}, LU1/n;-><init>()V

    const/16 v56, 0x0

    const/16 v61, 0x0

    const/4 v14, 0x1

    const/16 v16, 0x0

    const/16 v22, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v45, 0x0

    const-wide/16 v46, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const-string v51, "off"

    const/16 v52, 0x0

    const-string v53, "normal"

    const/16 v54, 0x0

    const/16 v55, 0x0

    move-object v13, v2

    move-object v15, v3

    move-object/from16 v18, v24

    move-object/from16 v19, v48

    move-object/from16 v20, v48

    move-object/from16 v21, v48

    move-object/from16 v44, v9

    move-object/from16 v59, v4

    move-object/from16 v60, v5

    invoke-direct/range {v13 .. v62}, LV1/j4;-><init>(ZLcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;)V

    invoke-static {v2}, LT2/F;->b(Ljava/lang/Object;)LT2/Q;

    move-result-object v2

    iput-object v2, v0, LV1/S2;->m:LT2/Q;

    new-instance v3, LT2/A;

    invoke-direct {v3, v2}, LT2/A;-><init>(LT2/y;)V

    iput-object v3, v0, LV1/S2;->n:LT2/A;

    new-instance v2, LV1/X2;

    invoke-direct {v2}, LV1/X2;-><init>()V

    invoke-static {v2}, LT2/F;->b(Ljava/lang/Object;)LT2/Q;

    move-result-object v2

    iput-object v2, v0, LV1/S2;->o:LT2/Q;

    new-instance v3, LT2/A;

    invoke-direct {v3, v2}, LT2/A;-><init>(LT2/y;)V

    iput-object v3, v0, LV1/S2;->p:LT2/A;

    new-instance v2, LU1/c;

    sget-object v21, LU1/b;->e:LU1/b;

    const/high16 v19, 0x42700000    # 60.0f

    const/16 v20, 0x0

    const-wide/16 v10, 0x0

    const-wide/16 v12, 0x0

    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object v9, v2

    invoke-direct/range {v9 .. v21}, LU1/c;-><init>(JJJFFFFFLU1/b;)V

    invoke-static {v2}, LT2/F;->b(Ljava/lang/Object;)LT2/Q;

    move-result-object v2

    iput-object v2, v0, LV1/S2;->q:LT2/Q;

    new-instance v3, LT2/A;

    invoke-direct {v3, v2}, LT2/A;-><init>(LT2/y;)V

    iput-object v3, v0, LV1/S2;->r:LT2/A;

    invoke-virtual/range {p8 .. p8}, Lcom/ar/music/app/playback/AudioEffectsManager;->getWaveform()LT2/O;

    move-result-object v2

    iput-object v2, v0, LV1/S2;->s:LT2/O;

    invoke-virtual/range {p8 .. p8}, Lcom/ar/music/app/playback/AudioEffectsManager;->getActive()LT2/O;

    move-result-object v2

    iput-object v2, v0, LV1/S2;->t:LT2/O;

    new-instance v2, Lcom/ar/music/app/data/PlaybackSnapshot;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v11, 0x7f

    const/4 v12, 0x0

    move-object/from16 p2, v2

    move-object/from16 p3, v5

    move/from16 p4, v7

    move-object/from16 p5, v8

    move/from16 p6, v9

    move-object/from16 p7, v10

    move/from16 p8, v3

    move-object/from16 p9, v4

    move/from16 p10, v11

    move-object/from16 p11, v12

    invoke-direct/range {p2 .. p11}, Lcom/ar/music/app/data/PlaybackSnapshot;-><init>(Ljava/util/List;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;ILE2/g;)V

    iput-object v2, v0, LV1/S2;->z:Lcom/ar/music/app/data/PlaybackSnapshot;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, v0, LV1/S2;->B:Ljava/util/ArrayList;

    const-string v2, ""

    iput-object v2, v0, LV1/S2;->I:Ljava/lang/String;

    new-instance v2, Ljava/util/LinkedHashMap;

    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v2, v0, LV1/S2;->O:Ljava/util/LinkedHashMap;

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    new-instance v3, LV1/i2;

    invoke-direct {v3, v0, v6}, LV1/i2;-><init>(LV1/S2;Lu2/d;)V

    const/4 v4, 0x3

    invoke-static {v2, v6, v6, v3, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    new-instance v3, LV1/j2;

    invoke-direct {v3, v0, v6}, LV1/j2;-><init>(LV1/S2;Lu2/d;)V

    invoke-static {v2, v6, v6, v3, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    new-instance v3, LV1/k2;

    invoke-direct {v3, v0, v6}, LV1/k2;-><init>(LV1/S2;Lu2/d;)V

    invoke-static {v2, v6, v6, v3, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    new-instance v3, LV1/l2;

    invoke-direct {v3, v0, v6}, LV1/l2;-><init>(LV1/S2;Lu2/d;)V

    invoke-static {v2, v6, v6, v3, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    new-instance v3, LV1/m2;

    invoke-direct {v3, v0, v6}, LV1/m2;-><init>(LV1/S2;Lu2/d;)V

    invoke-static {v2, v6, v6, v3, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    new-instance v3, LV1/n2;

    invoke-direct {v3, v0, v6}, LV1/n2;-><init>(LV1/S2;Lu2/d;)V

    invoke-static {v2, v6, v6, v3, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    new-instance v3, LV1/o2;

    invoke-direct {v3, v0, v6}, LV1/o2;-><init>(LV1/S2;Lu2/d;)V

    invoke-static {v2, v6, v6, v3, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    new-instance v3, LV1/p2;

    invoke-direct {v3, v0, v6}, LV1/p2;-><init>(LV1/S2;Lu2/d;)V

    invoke-static {v2, v6, v6, v3, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    new-instance v3, LV1/q2;

    invoke-direct {v3, v0, v6}, LV1/q2;-><init>(LV1/S2;Lu2/d;)V

    invoke-static {v2, v6, v6, v3, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    new-instance v2, Landroidx/media3/session/SessionToken;

    new-instance v3, Landroid/content/ComponentName;

    const-class v5, Lcom/ar/music/app/playback/PlaybackService;

    invoke-direct {v3, v1, v5}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-direct {v2, v1, v3}, Landroidx/media3/session/SessionToken;-><init>(Landroid/content/Context;Landroid/content/ComponentName;)V

    new-instance v3, Landroidx/media3/session/MediaController$Builder;

    invoke-direct {v3, v1, v2}, Landroidx/media3/session/MediaController$Builder;-><init>(Landroid/content/Context;Landroidx/media3/session/SessionToken;)V

    invoke-virtual {v3}, Landroidx/media3/session/MediaController$Builder;->buildAsync()Lcom/google/common/util/concurrent/A;

    move-result-object v2

    const-string v3, "buildAsync(...)"

    invoke-static {v3, v2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v3, LV1/f2;

    const/4 v5, 0x0

    invoke-direct {v3, v2, v0, v5}, LV1/f2;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x1c

    if-lt v5, v7, :cond_0

    invoke-static/range {p1 .. p1}, LV0/a;->d(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    move-result-object v1

    goto :goto_0

    :cond_0
    new-instance v5, Landroid/os/Handler;

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v5, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, LZ0/c;

    invoke-direct {v1, v5}, LZ0/c;-><init>(Landroid/os/Handler;)V

    :goto_0
    invoke-interface {v2, v3, v1}, Lcom/google/common/util/concurrent/A;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    invoke-virtual/range {p0 .. p0}, LV1/S2;->M()V

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v1

    new-instance v2, LV1/s2;

    invoke-direct {v2, v0, v6}, LV1/s2;-><init>(LV1/S2;Lu2/d;)V

    invoke-static {v1, v6, v6, v2, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v1

    new-instance v2, LV1/M2;

    invoke-direct {v2, v0, v6}, LV1/M2;-><init>(LV1/S2;Lu2/d;)V

    invoke-static {v1, v6, v6, v2, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    new-instance v1, LV1/t2;

    invoke-direct {v1, v0}, LV1/t2;-><init>(LV1/S2;)V

    iput-object v1, v0, LV1/S2;->P:LV1/t2;

    return-void
.end method

.method public static synthetic F(LV1/S2;Ljava/lang/String;Ljava/lang/Integer;I)V
    .locals 1

    and-int/lit8 p3, p3, 0x2

    const/4 v0, 0x0

    if-eqz p3, :cond_0

    move-object p2, v0

    :cond_0
    invoke-virtual {p0, p1, p2, v0}, LV1/S2;->E(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    return-void
.end method

.method public static P(Ljava/lang/String;)I
    .locals 1

    const-string v0, "all"

    invoke-static {p0, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p0, 0x2

    goto :goto_0

    :cond_0
    const-string v0, "one"

    invoke-static {p0, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    const/4 p0, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static final f(LV1/S2;Ljava/util/List;)V
    .locals 54

    move-object/from16 v0, p0

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    goto/16 :goto_2

    :cond_0
    :goto_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    iget-object v4, v3, LV1/j4;->e:Ljava/util/Map;

    invoke-static {v4}, Lr2/x;->t(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v7

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/Track;

    invoke-virtual {v5}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v6

    invoke-interface {v7, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    const/16 v50, 0x0

    const v53, 0xffff

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v51, 0x0

    const/16 v52, -0x11

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v1

    sget-object v2, LQ2/F;->a:LX2/e;

    sget-object v2, LX2/d;->f:LX2/d;

    new-instance v3, LV1/D2;

    const/4 v4, 0x0

    move-object/from16 v5, p1

    invoke-direct {v3, v0, v5, v4}, LV1/D2;-><init>(LV1/S2;Ljava/util/List;Lu2/d;)V

    const/4 v0, 0x2

    invoke-static {v1, v2, v4, v3, v0}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    :goto_2
    return-void

    :cond_2
    move-object/from16 v5, p1

    goto/16 :goto_0
.end method

.method public static final g(LV1/S2;Ljava/util/List;Lw2/i;)Ljava/lang/Object;
    .locals 55

    move-object/from16 v0, p0

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    sget-object v2, Lq2/y;->a:Lq2/y;

    if-eqz v1, :cond_0

    goto/16 :goto_2

    :cond_0
    :goto_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LV1/j4;

    iget-object v5, v4, LV1/j4;->e:Ljava/util/Map;

    invoke-static {v5}, Lr2/x;->t(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v8

    invoke-interface/range {p1 .. p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ar/music/app/data/Track;

    invoke-virtual {v6}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v8, v7, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    const/16 v51, 0x0

    const v54, 0xffff

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v52, 0x0

    const/16 v53, -0x11

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    sget-object v1, LQ2/F;->a:LX2/e;

    sget-object v1, LX2/d;->f:LX2/d;

    new-instance v3, LV1/E2;

    const/4 v4, 0x0

    move-object/from16 v5, p1

    invoke-direct {v3, v0, v5, v4}, LV1/E2;-><init>(LV1/S2;Ljava/util/List;Lu2/d;)V

    move-object/from16 v4, p2

    invoke-static {v1, v3, v4}, LQ2/y;->y(Lu2/i;LD2/e;Lu2/d;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lv2/a;->d:Lv2/a;

    if-ne v0, v1, :cond_2

    move-object v2, v0

    :cond_2
    :goto_2
    return-object v2

    :cond_3
    move-object/from16 v5, p1

    move-object/from16 v4, p2

    goto/16 :goto_0
.end method

.method public static g0(LV1/S2;Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "trackId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/j4;

    iget-object v1, v1, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, LV1/S2;->f0()V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, LV1/S2;->I(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public static final h(LV1/S2;)V
    .locals 65

    move-object/from16 v0, p0

    iget-object v1, v0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v1, :cond_0

    goto/16 :goto_6

    :cond_0
    iget-object v2, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    invoke-virtual {v1}, Landroidx/media3/session/MediaController;->getMediaItemCount()I

    move-result v4

    if-nez v4, :cond_1

    goto/16 :goto_6

    :cond_1
    invoke-virtual {v1}, Landroidx/media3/session/MediaController;->getCurrentPosition()J

    move-result-wide v4

    const-wide/16 v6, 0x0

    cmp-long v8, v4, v6

    if-gez v8, :cond_2

    move-wide v4, v6

    :cond_2
    long-to-double v4, v4

    const-wide v8, 0x408f400000000000L    # 1000.0

    div-double/2addr v4, v8

    invoke-virtual {v1}, Landroidx/media3/session/MediaController;->getDuration()J

    move-result-wide v10

    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v12, v10, v12

    const/4 v13, 0x0

    if-eqz v12, :cond_3

    cmp-long v12, v10, v6

    if-lez v12, :cond_3

    long-to-double v10, v10

    div-double/2addr v10, v8

    invoke-static {v10, v11}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v10

    goto :goto_0

    :cond_3
    move-object v10, v13

    :goto_0
    if-eqz v10, :cond_4

    invoke-virtual {v10}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v10

    goto :goto_1

    :cond_4
    iget-wide v10, v3, LV1/j4;->G:D

    :goto_1
    invoke-virtual {v1}, Landroidx/media3/session/MediaController;->getBufferedPosition()J

    move-result-wide v14

    cmp-long v12, v14, v6

    if-gez v12, :cond_5

    goto :goto_2

    :cond_5
    move-wide v6, v14

    :goto_2
    long-to-double v6, v6

    div-double/2addr v6, v8

    invoke-virtual {v1}, Landroidx/media3/session/MediaController;->getCurrentMediaItemIndex()I

    move-result v1

    if-gez v1, :cond_6

    const/4 v1, 0x0

    :cond_6
    iget-boolean v8, v3, LV1/j4;->C:Z

    if-nez v8, :cond_7

    goto/16 :goto_6

    :cond_7
    invoke-static {v4, v5}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v8

    iget-object v0, v0, LV1/S2;->o:LT2/Q;

    if-nez v8, :cond_8

    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    move-result v8

    if-nez v8, :cond_8

    goto :goto_3

    :cond_8
    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LV1/X2;

    iget-wide v4, v4, LV1/X2;->a:D

    :goto_3
    invoke-static {v6, v7}, Ljava/lang/Double;->isInfinite(D)Z

    move-result v8

    if-nez v8, :cond_9

    invoke-static {v6, v7}, Ljava/lang/Double;->isNaN(D)Z

    move-result v8

    if-nez v8, :cond_9

    goto :goto_4

    :cond_9
    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LV1/X2;

    iget-wide v6, v6, LV1/X2;->b:D

    :goto_4
    new-instance v8, LV1/X2;

    invoke-direct {v8, v4, v5, v6, v7}, LV1/X2;-><init>(DD)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v13, v8}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    const-wide/16 v4, 0x0

    cmpl-double v0, v10, v4

    if-lez v0, :cond_a

    iget-wide v4, v3, LV1/j4;->G:D

    sub-double v4, v10, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    move-result-wide v4

    const-wide v6, 0x3fa999999999999aL    # 0.05

    cmpl-double v4, v4, v6

    if-gtz v4, :cond_b

    :cond_a
    iget v3, v3, LV1/j4;->I:I

    if-eq v1, v3, :cond_d

    :cond_b
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v14, v3

    check-cast v14, LV1/j4;

    if-lez v0, :cond_c

    move-wide/from16 v46, v10

    goto :goto_5

    :cond_c
    iget-wide v4, v14, LV1/j4;->G:D

    move-wide/from16 v46, v4

    :goto_5
    const/16 v61, 0x0

    const v64, 0xfffa

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v48, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const/16 v57, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const/16 v60, 0x0

    const/16 v62, 0x0

    const/16 v63, -0x1

    move/from16 v49, v1

    invoke-static/range {v14 .. v64}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_b

    :cond_d
    :goto_6
    return-void
.end method

.method public static j0(LV1/S2;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;I)V
    .locals 7

    and-int/lit8 v0, p8, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v0, v1

    goto :goto_0

    :cond_0
    move-object v0, p1

    :goto_0
    and-int/lit8 p1, p8, 0x2

    if-eqz p1, :cond_1

    move-object v2, v1

    goto :goto_1

    :cond_1
    move-object v2, p2

    :goto_1
    and-int/lit8 p1, p8, 0x4

    if-eqz p1, :cond_2

    move-object v3, v1

    goto :goto_2

    :cond_2
    move-object v3, p3

    :goto_2
    and-int/lit8 p1, p8, 0x8

    if-eqz p1, :cond_3

    move-object v4, v1

    goto :goto_3

    :cond_3
    move-object v4, p4

    :goto_3
    and-int/lit8 p1, p8, 0x10

    if-eqz p1, :cond_4

    move-object v5, v1

    goto :goto_4

    :cond_4
    move-object v5, p5

    :goto_4
    and-int/lit8 p1, p8, 0x20

    if-eqz p1, :cond_5

    move-object v6, v1

    goto :goto_5

    :cond_5
    move-object v6, p6

    :goto_5
    and-int/lit8 p1, p8, 0x40

    if-eqz p1, :cond_6

    move-object p8, v1

    goto :goto_6

    :cond_6
    move-object p8, p7

    :goto_6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LV1/e2;

    move-object p1, v1

    move-object p2, v0

    move-object p3, v2

    move-object p4, v3

    move-object p5, v4

    move-object p6, v5

    move-object p7, v6

    invoke-direct/range {p1 .. p8}, LV1/e2;-><init>(Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;Ljava/lang/Float;)V

    invoke-virtual {p0, v1}, LV1/S2;->n0(LD2/c;)V

    return-void
.end method


# virtual methods
.method public final A(LV1/C1;)V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    sget-object v14, LV1/T2;->g:LV1/T2;

    const/16 v51, 0x0

    const v52, -0x803801    # -3.3999158E38f

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    move-object/from16 v15, p1

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final B()V
    .locals 55

    move-object/from16 v0, p0

    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-object v3, v2, LV1/j4;->e:Ljava/util/Map;

    iget-object v2, v2, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/Track;

    :cond_0
    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LV1/j4;

    const/16 v52, 0x0

    const v53, -0x818001

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x1

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const v54, 0xffff

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v1, v3, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    if-eqz v2, :cond_1

    invoke-virtual {v0, v2}, LV1/S2;->s(Lcom/ar/music/app/data/Track;)V

    :cond_1
    return-void
.end method

.method public final C()V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, -0x80c001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x1

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final D(Ljava/lang/String;)V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, -0x300001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x1

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    move-object/from16 v24, p1

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final E(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 55

    move-object/from16 v0, p1

    const-string v1, "trackId"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v1, p0

    :cond_0
    iget-object v2, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LV1/j4;

    new-instance v5, LV1/i4;

    move-object/from16 v27, v5

    move-object/from16 v15, p2

    move-object/from16 v14, p3

    invoke-direct {v5, v0, v15, v14}, LV1/i4;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V

    const/16 v52, 0x0

    const v53, -0x800001

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 v14, v16

    move-object/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const v54, 0xffff

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-void
.end method

.method public final G()V
    .locals 10

    iget-object v0, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    new-instance v9, Lcom/ar/music/app/data/PlaybackSnapshot;

    iget-object v2, v0, LV1/j4;->H:Ljava/util/List;

    iget-boolean v7, v0, LV1/j4;->L:Z

    iget-object v8, v0, LV1/j4;->M:Ljava/lang/String;

    iget v3, v0, LV1/j4;->I:I

    iget-object v4, v0, LV1/j4;->E:Ljava/lang/String;

    iget-boolean v5, v0, LV1/j4;->J:Z

    iget-object v6, v0, LV1/j4;->K:Ljava/lang/String;

    move-object v1, v9

    invoke-direct/range {v1 .. v8}, Lcom/ar/music/app/data/PlaybackSnapshot;-><init>(Ljava/util/List;ILjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;)V

    iput-object v9, p0, LV1/S2;->z:Lcom/ar/music/app/data/PlaybackSnapshot;

    invoke-static {p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v0

    new-instance v1, LV1/B2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v9, v2}, LV1/B2;-><init>(LV1/S2;Lcom/ar/music/app/data/PlaybackSnapshot;Lu2/d;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    return-void
.end method

.method public final H(I)V
    .locals 4

    iget-object v0, p0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/j4;

    if-ltz p1, :cond_3

    iget-object v2, v1, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    if-ge p1, v2, :cond_3

    iget v2, v1, LV1/j4;->I:I

    if-ne p1, v2, :cond_2

    iget-boolean p1, v1, LV1/j4;->F:Z

    if-nez p1, :cond_1

    invoke-virtual {p0}, LV1/S2;->f0()V

    :cond_1
    return-void

    :cond_2
    const-wide/16 v2, 0x0

    invoke-virtual {v0, p1, v2, v3}, Landroidx/media3/session/MediaController;->seekTo(IJ)V

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Landroidx/media3/session/MediaController;->setPlayWhenReady(Z)V

    :try_start_0
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->play()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_0
    invoke-virtual {p0}, LV1/S2;->b0()V

    iget-boolean v0, v1, LV1/j4;->L:Z

    if-eqz v0, :cond_3

    invoke-virtual {p0, p1}, LV1/S2;->t(I)V

    :cond_3
    return-void
.end method

.method public final I(Ljava/lang/String;Ljava/lang/String;)V
    .locals 59

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "trackId"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-object v3, v3, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v3, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/Track;

    if-nez v3, :cond_0

    return-void

    :cond_0
    if-eqz p2, :cond_1

    invoke-static/range {p2 .. p2}, Lcom/ar/music/app/data/MoodsKt;->isMoodId(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1

    move-object/from16 v3, p2

    goto :goto_0

    :cond_1
    invoke-static {v3}, Lcom/ar/music/app/data/MoodsKt;->resolveTrackMood(Lcom/ar/music/app/data/Track;)Ljava/lang/String;

    move-result-object v3

    :goto_0
    iget v4, v0, LV1/S2;->D:I

    const/4 v5, 0x1

    add-int/2addr v4, v5

    iput v4, v0, LV1/S2;->D:I

    iget-object v6, v0, LV1/S2;->E:LQ2/B;

    if-eqz v6, :cond_2

    const/4 v7, 0x0

    invoke-virtual {v6, v7}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    const/4 v6, 0x0

    iput-boolean v6, v0, LV1/S2;->F:Z

    :cond_3
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, LV1/j4;

    const/16 v56, 0x0

    const/16 v57, -0x1

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const-wide/16 v40, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x1

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const v58, 0xfe7f

    invoke-static/range {v8 .. v58}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v8

    invoke-virtual {v2, v7, v8}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-static/range {p1 .. p1}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1, v6, v5, v3}, LV1/S2;->a0(Ljava/util/List;IZLjava/lang/String;)V

    invoke-virtual {v0, v4, v3}, LV1/S2;->r(ILjava/lang/String;)V

    return-void
.end method

.method public final J(Ljava/util/List;)V
    .locals 56

    move-object/from16 v0, p0

    const-string v1, "trackIds"

    move-object/from16 v2, p1

    invoke-static {v1, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    iget-object v4, v0, LV1/S2;->m:LT2/Q;

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LV1/j4;

    iget-object v4, v4, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v4, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_2

    return-void

    :cond_2
    invoke-static {v1}, Lr2/l;->a0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Collections;->shuffle(Ljava/util/List;)V

    invoke-static {v1}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2, v1}, LV1/S2;->K(Ljava/lang/String;Ljava/util/List;)V

    iget-object v1, v0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-eqz v1, :cond_3

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroidx/media3/session/MediaController;->setShuffleModeEnabled(Z)V

    :cond_3
    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v5, v1

    check-cast v5, LV1/j4;

    const/16 v53, 0x0

    const/16 v54, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x1

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const v55, 0xfff7

    invoke-static/range {v5 .. v55}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v2

    invoke-virtual {v4, v1, v2}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual/range {p0 .. p0}, LV1/S2;->G()V

    const-string v1, "Shuffling this collection"

    const-string v2, "success"

    invoke-virtual {v0, v1, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final K(Ljava/lang/String;Ljava/util/List;)V
    .locals 3

    const-string v0, "trackId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v1, v0, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x0

    if-eqz p2, :cond_2

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    move-object p2, v1

    :goto_0
    if-nez p2, :cond_4

    :cond_2
    iget-object p2, v0, LV1/j4;->H:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    move-object p2, v1

    :goto_1
    if-nez p2, :cond_4

    invoke-static {p1}, Le1/f;->l(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    :cond_4
    invoke-static {p2}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_5

    invoke-virtual {p2, v2, p1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    :cond_5
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result p1

    iget v0, p0, LV1/S2;->D:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, LV1/S2;->D:I

    iget-object v0, p0, LV1/S2;->E:LQ2/B;

    if-eqz v0, :cond_6

    invoke-virtual {v0, v1}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_6
    iput-boolean v2, p0, LV1/S2;->F:Z

    const-string v0, "normal"

    invoke-virtual {p0, p2, p1, v2, v0}, LV1/S2;->a0(Ljava/util/List;IZLjava/lang/String;)V

    return-void
.end method

.method public final L()V
    .locals 8

    iget-object v0, p0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/j4;

    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->getCurrentPosition()J

    move-result-wide v2

    const-wide/16 v4, 0xfa0

    cmp-long v2, v2, v4

    const-wide/16 v3, 0x0

    if-lez v2, :cond_1

    invoke-virtual {v0, v3, v4}, Landroidx/media3/session/MediaController;->seekTo(J)V

    iget-object v0, p0, LV1/S2;->o:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/X2;

    const-wide/16 v2, 0x0

    invoke-static {v1, v2, v3}, LV1/X2;->a(LV1/X2;D)LV1/X2;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void

    :cond_1
    iget-object v2, p0, LV1/S2;->B:Ljava/util/ArrayList;

    invoke-static {v2}, Lr2/l;->I(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    const/4 v6, 0x1

    if-eqz v5, :cond_2

    iget-object v7, v1, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v7, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    iget-object v7, v1, LV1/j4;->E:Ljava/lang/String;

    invoke-virtual {v5, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_2

    const/4 v7, 0x0

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    iput-boolean v6, p0, LV1/S2;->C:Z

    iget-object v1, v1, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v1, v5}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v1

    invoke-virtual {v0, v1, v3, v4}, Landroidx/media3/session/MediaController;->seekTo(IJ)V

    invoke-virtual {v0, v6}, Landroidx/media3/session/MediaController;->setPlayWhenReady(Z)V

    :try_start_0
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->play()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_0
    invoke-virtual {p0}, LV1/S2;->b0()V

    return-void

    :cond_2
    iput-boolean v6, p0, LV1/S2;->C:Z

    iget-object v2, v1, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-le v2, v6, :cond_3

    iget v2, v1, LV1/j4;->I:I

    sub-int/2addr v2, v6

    iget-object v1, v1, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    add-int/2addr v5, v2

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    rem-int/2addr v5, v1

    invoke-virtual {v0, v5, v3, v4}, Landroidx/media3/session/MediaController;->seekTo(IJ)V

    invoke-virtual {v0, v6}, Landroidx/media3/session/MediaController;->setPlayWhenReady(Z)V

    :try_start_1
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->play()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_1
    invoke-virtual {p0}, LV1/S2;->b0()V

    goto :goto_2

    :cond_3
    invoke-virtual {v0, v3, v4}, Landroidx/media3/session/MediaController;->seekTo(J)V

    :goto_2
    return-void
.end method

.method public final M()V
    .locals 54

    move-object/from16 v0, p0

    iget-object v1, v0, LV1/S2;->G:LQ2/B;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LQ2/f0;->isActive()Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    return-void

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    iget-object v4, v3, LV1/j4;->Q:LV1/R0;

    iget-object v7, v4, LV1/R0;->b:Ljava/util/List;

    const-string v5, "latestIds"

    invoke-static {v5, v7}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v5, "trendingIds"

    iget-object v8, v4, LV1/R0;->c:Ljava/util/List;

    invoke-static {v5, v8}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v5, "trendingLabel"

    iget-object v9, v4, LV1/R0;->d:Ljava/lang/String;

    invoke-static {v5, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v46, LV1/R0;

    const-string v6, "loading"

    const/4 v10, 0x0

    move-object/from16 v5, v46

    invoke-direct/range {v5 .. v10}, LV1/R0;-><init>(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V

    const/16 v51, 0x0

    const/16 v52, -0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xfbff

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v1

    new-instance v2, LV1/C2;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3}, LV1/C2;-><init>(LV1/S2;Lu2/d;)V

    const/4 v4, 0x3

    invoke-static {v1, v3, v3, v2, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object v1

    iput-object v1, v0, LV1/S2;->G:LQ2/B;

    return-void
.end method

.method public final N(Ljava/lang/String;Ljava/lang/String;)V
    .locals 58

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "playlistId"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "trackId"

    invoke-static {v3, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v3, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v3}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LV1/j4;

    iget-object v4, v4, LV1/j4;->f:Ljava/util/List;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, 0x0

    if-eqz v5, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v7}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    goto :goto_0

    :cond_1
    move-object v5, v6

    :goto_0
    move-object v7, v5

    check-cast v7, Lcom/ar/music/app/data/UserPlaylist;

    if-nez v7, :cond_2

    return-void

    :cond_2
    invoke-virtual {v7}, Lcom/ar/music/app/data/UserPlaylist;->getTrackIds()Ljava/util/List;

    move-result-object v4

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_3
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v8, v5

    check-cast v8, Ljava/lang/String;

    invoke-static {v8, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_3

    invoke-virtual {v11, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/16 v16, 0x77

    const/16 v17, 0x0

    invoke-static/range {v7 .. v17}, Lcom/ar/music/app/data/UserPlaylist;->copy$default(Lcom/ar/music/app/data/UserPlaylist;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Lcom/ar/music/app/data/UserPlaylist;

    move-result-object v2

    :cond_5
    invoke-virtual {v3}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v7, v4

    check-cast v7, LV1/j4;

    iget-object v5, v7, LV1/j4;->f:Ljava/util/List;

    new-instance v12, Ljava/util/ArrayList;

    const/16 v8, 0xa

    invoke-static {v5, v8}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v12, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/ar/music/app/data/UserPlaylist;

    invoke-virtual {v8}, Lcom/ar/music/app/data/UserPlaylist;->getId()Ljava/lang/String;

    move-result-object v9

    invoke-static {v9, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_6

    move-object v8, v2

    :cond_6
    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_7
    const/16 v55, 0x0

    const/16 v56, -0x21

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v39, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const v57, 0xffff

    invoke-static/range {v7 .. v57}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v5

    invoke-virtual {v3, v4, v5}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v1

    new-instance v3, LV1/F2;

    invoke-direct {v3, v0, v2, v6}, LV1/F2;-><init>(LV1/S2;Lcom/ar/music/app/data/UserPlaylist;Lu2/d;)V

    const/4 v2, 0x3

    invoke-static {v1, v6, v6, v3, v2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    return-void
.end method

.method public final O(II)V
    .locals 56

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    iget-object v3, v0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v3, :cond_0

    return-void

    :cond_0
    iget-object v4, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LV1/j4;

    iget-object v6, v5, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    if-eq v1, v2, :cond_3

    if-ltz v1, :cond_3

    if-ge v1, v6, :cond_3

    if-ltz v2, :cond_3

    if-ge v2, v6, :cond_3

    invoke-virtual {v3, v1, v2}, Landroidx/media3/session/MediaController;->moveMediaItem(II)V

    iget-object v3, v5, LV1/j4;->H:Ljava/util/List;

    invoke-static {v3}, Lr2/l;->Z(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v3, v2, v1}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    :cond_1
    invoke-virtual {v4}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v5, v1

    check-cast v5, LV1/j4;

    iget-object v2, v5, LV1/j4;->E:Ljava/lang/String;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v2

    if-gez v2, :cond_2

    const/4 v2, 0x0

    :cond_2
    move/from16 v40, v2

    const/16 v53, 0x0

    const/16 v54, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const v55, 0xfff9

    move-object/from16 v39, v3

    invoke-static/range {v5 .. v55}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v2

    invoke-virtual {v4, v1, v2}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual/range {p0 .. p0}, LV1/S2;->G()V

    :cond_3
    return-void
.end method

.method public final Q()V
    .locals 55

    move-object/from16 v1, p0

    iget-object v0, v1, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v2, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-object v3, v3, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v3}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_1

    return-void

    :cond_1
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LV1/j4;

    const/16 v52, 0x0

    const v53, 0x7fffffff

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x1

    const-wide/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const v54, 0xfdff

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    iget-object v2, v1, LV1/S2;->o:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/X2;

    const-wide/16 v4, 0x0

    invoke-static {v3, v4, v5}, LV1/X2;->a(LV1/X2;D)LV1/X2;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v4, 0x0

    invoke-virtual {v2, v4, v3}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v2, v3}, Landroidx/media3/session/MediaController;->seekTo(J)V

    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->prepare()V

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Landroidx/media3/session/MediaController;->setPlayWhenReady(Z)V

    :try_start_0
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->play()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object v2, v0

    invoke-static {v2}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_0
    invoke-virtual/range {p0 .. p0}, LV1/S2;->b0()V

    return-void
.end method

.method public final R(Ljava/lang/String;)V
    .locals 60

    move-object/from16 v6, p0

    move-object/from16 v4, p1

    const-string v0, "query"

    invoke-static {v0, v4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static/range {p1 .. p1}, LN2/o;->b1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    iget v0, v6, LV1/S2;->K:I

    add-int/lit8 v3, v0, 0x1

    iput v3, v6, LV1/S2;->K:I

    iget-object v0, v6, LV1/S2;->J:LQ2/B;

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v7}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0xc

    const/4 v5, 0x2

    iget-object v8, v6, LV1/S2;->m:LT2/Q;

    if-ge v0, v5, :cond_2

    :cond_1
    invoke-virtual {v8}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v9, v0

    check-cast v9, LV1/j4;

    new-instance v2, LV1/W3;

    move-object/from16 v54, v2

    const-string v3, "idle"

    invoke-direct {v2, v4, v3, v1}, LV1/W3;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    const/16 v57, 0x0

    const/16 v58, -0x1

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const-wide/16 v41, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const v59, 0xefff

    invoke-static/range {v9 .. v59}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v2

    invoke-virtual {v8, v0, v2}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_2
    invoke-virtual {v8}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v9, v0

    check-cast v9, LV1/j4;

    new-instance v5, LV1/W3;

    move-object/from16 v54, v5

    const-string v10, "loading"

    invoke-direct {v5, v4, v10, v1}, LV1/W3;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    const/16 v57, 0x0

    const/16 v58, -0x1

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const-wide/16 v41, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const v59, 0xefff

    invoke-static/range {v9 .. v59}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v5

    invoke-virtual {v8, v0, v5}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v8

    new-instance v9, LV1/I2;

    const/4 v5, 0x0

    move-object v0, v9

    move-object/from16 v1, p0

    move-object/from16 v4, p1

    invoke-direct/range {v0 .. v5}, LV1/I2;-><init>(LV1/S2;Ljava/lang/String;ILjava/lang/String;Lu2/d;)V

    const/4 v0, 0x3

    invoke-static {v8, v7, v7, v9, v0}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object v0

    iput-object v0, v6, LV1/S2;->J:LQ2/B;

    return-void
.end method

.method public final S(D)V
    .locals 4

    iget-object v0, p0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v0, :cond_0

    return-void

    :cond_0
    const-wide/16 v1, 0x0

    cmpg-double v3, p1, v1

    if-gez v3, :cond_1

    move-wide p1, v1

    :cond_1
    const/16 v1, 0x3e8

    int-to-double v1, v1

    mul-double/2addr v1, p1

    double-to-long v1, v1

    invoke-virtual {v0, v1, v2}, Landroidx/media3/session/MediaController;->seekTo(J)V

    iget-object v0, p0, LV1/S2;->o:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/X2;

    invoke-static {v1, p1, p2}, LV1/X2;->a(LV1/X2;D)LV1/X2;

    move-result-object p1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x0

    invoke-virtual {v0, p2, p1}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method public final T(Z)V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, -0x40001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    move/from16 v21, p1

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final U(Z)V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, -0x80001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    move/from16 v22, p1

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final V(LV1/C1;)V
    .locals 54

    const-string v0, "tab"

    move-object/from16 v13, p1

    invoke-static {v0, v13}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v0, p0

    :goto_0
    iget-object v15, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v15}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v14

    move-object v1, v14

    check-cast v1, LV1/j4;

    const/16 v49, 0x0

    const v50, -0x801001

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v16, 0x0

    move-object/from16 v52, v14

    move-object/from16 v14, v16

    const/16 v16, 0x0

    move-object/from16 v53, v15

    move/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-wide/16 v33, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const v51, 0xffff

    move-object/from16 v13, p1

    invoke-static/range {v1 .. v51}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v1

    move-object/from16 v3, v52

    move-object/from16 v2, v53

    invoke-virtual {v2, v3, v1}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    move-object/from16 v13, p1

    goto :goto_0
.end method

.method public final W(Z)V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, -0xc00001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    move/from16 v25, p1

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final X(Z)V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, -0x808001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    move/from16 v18, p1

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final Y(Z)V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, -0x820001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    move/from16 v20, p1

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final Z(Ljava/lang/String;Ljava/lang/String;)V
    .locals 58

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "message"

    invoke-static {v3, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v3, "tone"

    invoke-static {v3, v2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-wide v3, v0, LV1/S2;->N:J

    const-wide/16 v5, 0x1

    add-long/2addr v3, v5

    iput-wide v3, v0, LV1/S2;->N:J

    :cond_0
    iget-object v5, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v5}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LV1/j4;

    new-instance v8, LV1/h4;

    move-object/from16 v34, v8

    invoke-direct {v8, v3, v4, v1, v2}, LV1/h4;-><init>(JLjava/lang/String;Ljava/lang/String;)V

    const/16 v55, 0x0

    const v56, -0x8000001

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v39, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const v57, 0xffff

    invoke-static/range {v7 .. v57}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v7

    invoke-virtual {v5, v6, v7}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    iget-object v1, v0, LV1/S2;->M:LQ2/B;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1, v2}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v1

    new-instance v5, LV1/K2;

    invoke-direct {v5, v0, v3, v4, v2}, LV1/K2;-><init>(LV1/S2;JLu2/d;)V

    const/4 v3, 0x3

    invoke-static {v1, v2, v2, v5, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object v1

    iput-object v1, v0, LV1/S2;->M:LQ2/B;

    return-void
.end method

.method public final a0(Ljava/util/List;IZLjava/lang/String;)V
    .locals 62

    move-object/from16 v1, p0

    iget-object v0, v1, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v0, :cond_0

    const-string v0, "Player is still starting. Try again in a moment."

    const-string v2, "warning"

    invoke-virtual {v1, v0, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v2, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_1
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Ljava/lang/String;

    iget-object v8, v3, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v8, v7}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_3

    return-void

    :cond_3
    invoke-static {v4}, Lr2/m;->t(Ljava/util/List;)I

    move-result v5

    const/4 v15, 0x0

    move/from16 v6, p2

    invoke-static {v6, v15, v5}, LE1/b;->C(III)I

    move-result v14

    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v13, v5

    check-cast v13, Ljava/lang/String;

    new-instance v12, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v4, v5}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v12, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    iget-object v7, v3, LV1/j4;->e:Ljava/util/Map;

    invoke-static {v6, v7}, Lr2/x;->l(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ar/music/app/data/Track;

    invoke-virtual {v1, v6}, LV1/S2;->j(Lcom/ar/music/app/data/Track;)Landroidx/media3/common/MediaItem;

    move-result-object v6

    invoke-virtual {v12, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    iget-object v5, v3, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v5, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/Track;

    if-eqz v5, :cond_5

    invoke-virtual {v5}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v5

    goto :goto_2

    :cond_5
    move v5, v15

    :goto_2
    int-to-double v10, v5

    :goto_3
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v9

    move-object v8, v9

    check-cast v8, LV1/j4;

    if-eqz p3, :cond_6

    iget-boolean v5, v8, LV1/j4;->N:Z

    move/from16 v44, v5

    goto :goto_4

    :cond_6
    move/from16 v44, v15

    :goto_4
    const/16 v52, 0x0

    const v53, 0x3fffffff    # 1.9999999f

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v16, 0x0

    move-object/from16 v34, v8

    move-object/from16 v8, v16

    move-object/from16 v55, v9

    move-object/from16 v9, v16

    move-wide/from16 v56, v10

    move-object/from16 v10, v16

    const/4 v11, 0x0

    move-object/from16 v58, v12

    move-object/from16 v12, v16

    move-object/from16 p1, v13

    move-object/from16 v13, v16

    move/from16 p2, v14

    move-object/from16 v14, v16

    move/from16 v59, v15

    move-object/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/4 v5, 0x1

    move/from16 v35, v5

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const v54, 0xfc18

    move-object/from16 v60, v4

    move-object/from16 v4, v34

    move-object/from16 v34, p1

    move-wide/from16 v36, v56

    move-object/from16 v38, v60

    move/from16 v39, p2

    move/from16 v42, p3

    move-object/from16 v43, p4

    move-object/from16 v61, v3

    move v3, v5

    const/4 v5, 0x0

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    move-object/from16 v5, v55

    invoke-virtual {v2, v5, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_8

    new-instance v2, LV1/X2;

    invoke-direct {v2}, LV1/X2;-><init>()V

    iget-object v4, v1, LV1/S2;->o:LT2/Q;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x0

    invoke-virtual {v4, v5, v2}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-static/range {p1 .. p1}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_7

    goto :goto_5

    :cond_7
    new-instance v2, LG1/C;

    const/4 v4, 0x2

    move-object/from16 v5, p1

    invoke-direct {v2, v5, v4}, LG1/C;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v1, v2}, LV1/S2;->k0(LD2/c;)V

    :goto_5
    const-wide/16 v4, 0x0

    move/from16 v6, p2

    move-object/from16 v7, v58

    invoke-virtual {v0, v7, v6, v4, v5}, Landroidx/media3/session/MediaController;->setMediaItems(Ljava/util/List;IJ)V

    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->prepare()V

    invoke-virtual {v0, v3}, Landroidx/media3/session/MediaController;->setPlayWhenReady(Z)V

    invoke-virtual/range {p0 .. p0}, LV1/S2;->b0()V

    :try_start_0
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->play()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_6
    move-object/from16 v3, v61

    goto :goto_7

    :catchall_0
    move-exception v0

    move-object v2, v0

    invoke-static {v2}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    goto :goto_6

    :goto_7
    iget-object v0, v3, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v1, v0}, LV1/S2;->i(Lcom/ar/music/app/data/Settings;)V

    invoke-virtual/range {p0 .. p0}, LV1/S2;->G()V

    return-void

    :cond_8
    move-object/from16 v13, p1

    move/from16 v14, p2

    move-wide/from16 v10, v56

    move-object/from16 v12, v58

    move/from16 v15, v59

    move-object/from16 v4, v60

    move-object/from16 v3, v61

    goto/16 :goto_3
.end method

.method public final b0()V
    .locals 3

    iget-object v0, p0, LV1/S2;->b:Landroid/content/Context;

    :try_start_0
    new-instance v1, Landroid/content/Intent;

    const-class v2, Lcom/ar/music/app/playback/PlaybackService;

    invoke-direct {v1, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v1}, Landroid/content/Context;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_0
    return-void
.end method

.method public final c0()V
    .locals 56

    move-object/from16 v0, p0

    iget-object v1, v0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v1, :cond_0

    return-void

    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual {v1}, Landroidx/media3/session/MediaController;->getMediaItemCount()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, Landroidx/media3/session/MediaController;->getMediaItemCount()I

    move-result v3

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v5, v3, :cond_1

    invoke-virtual {v1, v5}, Landroidx/media3/session/MediaController;->getMediaItemAt(I)Landroidx/media3/common/MediaItem;

    move-result-object v6

    iget-object v6, v6, Landroidx/media3/common/MediaItem;->mediaId:Ljava/lang/String;

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Landroidx/media3/session/MediaController;->getCurrentMediaItemIndex()I

    move-result v1

    if-gez v1, :cond_2

    move v1, v4

    :cond_2
    :goto_1
    iget-object v15, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v15}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v14

    move-object v13, v14

    check-cast v13, LV1/j4;

    iget-object v3, v13, LV1/j4;->H:Ljava/util/List;

    invoke-static {v3, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    iget v3, v13, LV1/j4;->I:I

    if-eq v3, v1, :cond_3

    goto :goto_2

    :cond_3
    move-object/from16 v55, v2

    move-object v3, v14

    move-object v2, v15

    goto :goto_3

    :cond_4
    :goto_2
    const/16 v50, 0x0

    const/16 v51, -0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v16, 0x0

    move-object/from16 v36, v13

    move-object/from16 v13, v16

    move-object/from16 v53, v14

    move-object/from16 v14, v16

    move-object/from16 v54, v15

    move-object/from16 v15, v16

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const-wide/16 v34, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const v52, 0xfff9

    move-object/from16 v55, v2

    move-object/from16 v2, v36

    move-object/from16 v36, v55

    move/from16 v37, v1

    invoke-static/range {v2 .. v52}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v13

    move-object/from16 v3, v53

    move-object/from16 v2, v54

    :goto_3
    invoke-virtual {v2, v3, v13}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    return-void

    :cond_5
    move-object/from16 v2, v55

    goto/16 :goto_1
.end method

.method public final d0(Ljava/lang/String;)V
    .locals 58

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "trackId"

    invoke-static {v2, v1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v2, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-object v4, v3, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v4, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/Track;

    if-nez v4, :cond_0

    return-void

    :cond_0
    iget-object v5, v3, LV1/j4;->j:Ljava/util/Set;

    invoke-interface {v5, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    return-void

    :cond_1
    iget-object v3, v3, LV1/j4;->g:Ljava/util/List;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v6, 0x0

    if-eqz v5, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Lcom/ar/music/app/data/DownloadRecord;

    invoke-virtual {v7}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    goto :goto_0

    :cond_3
    move-object v5, v6

    :goto_0
    check-cast v5, Lcom/ar/music/app/data/DownloadRecord;

    if-eqz v5, :cond_4

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    sget-object v3, LQ2/F;->a:LX2/e;

    sget-object v3, LX2/d;->f:LX2/d;

    new-instance v4, LV1/O2;

    invoke-direct {v4, v0, v1, v6}, LV1/O2;-><init>(LV1/S2;Ljava/lang/String;Lu2/d;)V

    const/4 v1, 0x2

    invoke-static {v2, v3, v6, v4, v1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    return-void

    :cond_4
    invoke-virtual {v4}, Lcom/ar/music/app/data/Track;->getVideoId()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_7

    invoke-static {v3}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_5

    goto/16 :goto_2

    :cond_5
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v7, v3

    check-cast v7, LV1/j4;

    iget-object v5, v7, LV1/j4;->j:Ljava/util/Set;

    const-string v8, "<this>"

    invoke-static {v8, v5}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v15, Ljava/util/LinkedHashSet;

    invoke-interface {v5}, Ljava/util/Set;->size()I

    move-result v9

    add-int/lit8 v9, v9, 0x1

    invoke-static {v9}, Lr2/x;->n(I)I

    move-result v9

    invoke-direct {v15, v9}, Ljava/util/LinkedHashSet;-><init>(I)V

    check-cast v5, Ljava/util/Collection;

    invoke-virtual {v15, v5}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v15, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const/4 v5, 0x0

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    iget-object v9, v7, LV1/j4;->k:Ljava/util/Map;

    invoke-static {v8, v9}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-interface {v9}, Ljava/util/Map;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-static {v1, v5}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v5

    const-string v8, "singletonMap(...)"

    invoke-static {v8, v5}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v17, v5

    goto :goto_1

    :cond_6
    new-instance v8, Ljava/util/LinkedHashMap;

    invoke-direct {v8, v9}, Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V

    invoke-virtual {v8, v1, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v17, v8

    :goto_1
    const/16 v55, 0x0

    const/16 v56, -0x601

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v5, 0x0

    move-object/from16 v16, v15

    move-object v15, v5

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const-wide/16 v39, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const v57, 0xffff

    invoke-static/range {v7 .. v57}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v5

    invoke-virtual {v2, v3, v5}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v2

    new-instance v3, LV1/P2;

    invoke-direct {v3, v0, v4, v1, v6}, LV1/P2;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;Ljava/lang/String;Lu2/d;)V

    const/4 v1, 0x3

    invoke-static {v2, v6, v6, v3, v1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    return-void

    :cond_7
    :goto_2
    const-string v1, "This track cannot be downloaded."

    const-string v2, "warning"

    invoke-virtual {v0, v1, v2}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final e()V
    .locals 2

    iget-object v0, p0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-eqz v0, :cond_0

    iget-object v1, p0, LV1/S2;->P:LV1/t2;

    invoke-virtual {v0, v1}, Landroidx/media3/session/MediaController;->removeListener(Landroidx/media3/common/Player$Listener;)V

    :cond_0
    :try_start_0
    iget-object v0, p0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_1
    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    return-void
.end method

.method public final e0(Ljava/lang/String;)V
    .locals 3

    const-string v0, "trackId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v0}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, LV1/b2;

    const/4 v2, 0x0

    invoke-direct {v1, v0, p1, v2}, LV1/b2;-><init>(ZLjava/lang/String;I)V

    invoke-virtual {p0, v1}, LV1/S2;->k0(LD2/c;)V

    if-eqz v0, :cond_0

    const-string p1, "Removed from Liked Songs"

    goto :goto_0

    :cond_0
    const-string p1, "Added to Liked Songs"

    :goto_0
    const-string v0, "success"

    invoke-virtual {p0, p1, v0}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final f0()V
    .locals 54

    move-object/from16 v1, p0

    iget-object v0, v1, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v2, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-object v4, v3, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v4}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_1

    return-void

    :cond_1
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->isPlaying()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->pause()V

    return-void

    :cond_2
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->getPlaybackState()I

    move-result v4

    const/4 v5, 0x1

    if-eq v4, v5, :cond_6

    const/4 v6, 0x4

    if-eq v4, v6, :cond_3

    invoke-virtual {v0, v5}, Landroidx/media3/session/MediaController;->setPlayWhenReady(Z)V

    :try_start_0
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->play()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object v3, v0

    invoke-static {v3}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_0
    invoke-virtual/range {p0 .. p0}, LV1/S2;->b0()V

    goto :goto_3

    :cond_3
    iget-boolean v4, v3, LV1/j4;->L:Z

    if-eqz v4, :cond_4

    iput-boolean v5, v1, LV1/S2;->F:Z

    iget-boolean v0, v3, LV1/j4;->N:Z

    if-nez v0, :cond_7

    iget v0, v1, LV1/S2;->D:I

    iget-object v3, v3, LV1/j4;->M:Ljava/lang/String;

    invoke-virtual {v1, v0, v3}, LV1/S2;->r(ILjava/lang/String;)V

    goto :goto_3

    :cond_4
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->getCurrentMediaItemIndex()I

    move-result v3

    if-gez v3, :cond_5

    const/4 v3, 0x0

    :cond_5
    const-wide/16 v6, 0x0

    invoke-virtual {v0, v3, v6, v7}, Landroidx/media3/session/MediaController;->seekTo(IJ)V

    invoke-virtual {v0, v5}, Landroidx/media3/session/MediaController;->setPlayWhenReady(Z)V

    :try_start_1
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->play()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v3, v0

    invoke-static {v3}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_1
    invoke-virtual/range {p0 .. p0}, LV1/S2;->b0()V

    goto :goto_3

    :cond_6
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->prepare()V

    invoke-virtual {v0, v5}, Landroidx/media3/session/MediaController;->setPlayWhenReady(Z)V

    :try_start_2
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->play()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v0

    move-object v3, v0

    invoke-static {v3}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_2
    invoke-virtual/range {p0 .. p0}, LV1/S2;->b0()V

    :cond_7
    :goto_3
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const/16 v52, -0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xfdff

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v2, v0, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    return-void
.end method

.method public final h0(Ljava/lang/String;Ljava/util/List;)V
    .locals 1

    const-string v0, "trackId"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->E:Ljava/lang/String;

    invoke-static {v0, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LV1/S2;->f0()V

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1, p2}, LV1/S2;->K(Ljava/lang/String;Ljava/util/List;)V

    :goto_0
    return-void
.end method

.method public final i(Lcom/ar/music/app/data/Settings;)V
    .locals 4

    iget-object v0, p0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-eqz v0, :cond_1

    :try_start_0
    invoke-virtual {p1}, Lcom/ar/music/app/data/Settings;->getMuted()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lcom/ar/music/app/data/Settings;->getVolume()F

    move-result v1

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v1, v2, v3}, LE1/b;->B(FFF)F

    move-result v2

    :goto_0
    invoke-virtual {v0, v2}, Landroidx/media3/session/MediaController;->setVolume(F)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v1

    invoke-static {v1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_1
    :try_start_1
    invoke-virtual {p1}, Lcom/ar/music/app/data/Settings;->getPlaybackSpeed()F

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/media3/session/MediaController;->setPlaybackSpeed(F)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_1
    :goto_2
    invoke-virtual {p1}, Lcom/ar/music/app/data/Settings;->getEqualizerEnabled()Z

    move-result v0

    invoke-virtual {p1}, Lcom/ar/music/app/data/Settings;->getEqualizer()Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, LV1/S2;->i:Lcom/ar/music/app/playback/AudioEffectsManager;

    invoke-virtual {v2, v0, v1}, Lcom/ar/music/app/playback/AudioEffectsManager;->applyEqualizer(ZLjava/util/List;)V

    iget-object v0, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v0, v0, LV1/j4;->U:Z

    invoke-virtual {v2, v0}, Lcom/ar/music/app/playback/AudioEffectsManager;->setVisualizerPermission(Z)V

    invoke-virtual {p1}, Lcom/ar/music/app/data/Settings;->getVisualizer()Z

    move-result p1

    if-eqz p1, :cond_2

    if-eqz v0, :cond_2

    const/4 p1, 0x1

    goto :goto_3

    :cond_2
    const/4 p1, 0x0

    :goto_3
    invoke-virtual {v2, p1}, Lcom/ar/music/app/playback/AudioEffectsManager;->setVisualizerWanted(Z)V

    return-void
.end method

.method public final i0(Ljava/util/List;)V
    .locals 6

    const-string v0, "preset"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    if-ltz v2, :cond_0

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_0

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    goto :goto_1

    :cond_0
    const/4 v3, 0x0

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    :goto_1
    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    const/high16 v4, -0x40800000    # -1.0f

    const/high16 v5, 0x3f800000    # 1.0f

    invoke-static {v3, v4, v5}, LE1/b;->B(FFF)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    new-instance p1, LV1/g2;

    const/4 v1, 0x1

    invoke-direct {p1, v1, v0}, LV1/g2;-><init>(ILjava/util/ArrayList;)V

    invoke-virtual {p0, p1}, LV1/S2;->n0(LD2/c;)V

    const-string p1, "Equalizer preset applied"

    const-string v0, "default"

    invoke-virtual {p0, p1, v0}, LV1/S2;->Z(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final j(Lcom/ar/music/app/data/Track;)Landroidx/media3/common/MediaItem;
    .locals 7

    iget-object v0, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->g:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lcom/ar/music/app/data/DownloadRecord;

    invoke-virtual {v3}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    new-instance v4, Ljava/io/File;

    invoke-virtual {v3}, Lcom/ar/music/app/data/DownloadRecord;->getFilePath()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v4, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4}, Ljava/io/File;->exists()Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    move-object v1, v2

    :goto_0
    check-cast v1, Lcom/ar/music/app/data/DownloadRecord;

    if-eqz v1, :cond_2

    new-instance v0, Ljava/io/File;

    invoke-virtual {v1}, Lcom/ar/music/app/data/DownloadRecord;->getFilePath()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    move-result-object v0

    goto :goto_1

    :cond_2
    iget-object v0, p0, LV1/S2;->c:Lcom/ar/music/app/data/remote/ArApi;

    invoke-virtual {v0, p1}, Lcom/ar/music/app/data/remote/ArApi;->audioUrl(Lcom/ar/music/app/data/Track;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    :goto_1
    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getArtworkUrl()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    if-eqz v3, :cond_4

    const-string v5, "http"

    invoke-static {v3, v4, v5}, LN2/v;->s0(Ljava/lang/String;ZLjava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_3

    move-object v2, v3

    :cond_3
    if-eqz v2, :cond_4

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    if-eqz v2, :cond_4

    goto :goto_2

    :cond_4
    iget-object v2, p0, LV1/S2;->b:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "android.resource://"

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "/2131099649"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    :goto_2
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    const-string v5, "trackId"

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v5, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v5, "mood"

    invoke-static {p1}, Lcom/ar/music/app/data/MoodsKt;->resolveTrackMood(Lcom/ar/music/app/data/Track;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v5, v6}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v1, :cond_5

    const/4 v4, 0x1

    :cond_5
    const-string v1, "offline"

    invoke-virtual {v3, v1, v4}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    new-instance v1, Landroidx/media3/common/MediaItem$Builder;

    invoke-direct {v1}, Landroidx/media3/common/MediaItem$Builder;-><init>()V

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroidx/media3/common/MediaItem$Builder;->setMediaId(Ljava/lang/String;)Landroidx/media3/common/MediaItem$Builder;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroidx/media3/common/MediaItem$Builder;->setUri(Landroid/net/Uri;)Landroidx/media3/common/MediaItem$Builder;

    move-result-object v0

    new-instance v1, Landroidx/media3/common/MediaMetadata$Builder;

    invoke-direct {v1}, Landroidx/media3/common/MediaMetadata$Builder;-><init>()V

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getTitle()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroidx/media3/common/MediaMetadata$Builder;->setTitle(Ljava/lang/CharSequence;)Landroidx/media3/common/MediaMetadata$Builder;

    move-result-object v1

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getArtistLineDisplay()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroidx/media3/common/MediaMetadata$Builder;->setArtist(Ljava/lang/CharSequence;)Landroidx/media3/common/MediaMetadata$Builder;

    move-result-object v1

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getAlbumTitle()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroidx/media3/common/MediaMetadata$Builder;->setAlbumTitle(Ljava/lang/CharSequence;)Landroidx/media3/common/MediaMetadata$Builder;

    move-result-object p1

    invoke-virtual {p1, v2}, Landroidx/media3/common/MediaMetadata$Builder;->setArtworkUri(Landroid/net/Uri;)Landroidx/media3/common/MediaMetadata$Builder;

    move-result-object p1

    invoke-virtual {p1, v3}, Landroidx/media3/common/MediaMetadata$Builder;->setExtras(Landroid/os/Bundle;)Landroidx/media3/common/MediaMetadata$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/MediaMetadata$Builder;->build()Landroidx/media3/common/MediaMetadata;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroidx/media3/common/MediaItem$Builder;->setMediaMetadata(Landroidx/media3/common/MediaMetadata;)Landroidx/media3/common/MediaItem$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/MediaItem$Builder;->build()Landroidx/media3/common/MediaItem;

    move-result-object p1

    const-string v0, "build(...)"

    invoke-static {v0, p1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-object p1
.end method

.method public final k()V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const/16 v52, -0x2001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final k0(LD2/c;)V
    .locals 54

    move-object/from16 v0, p0

    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-object v2, v2, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    move-object/from16 v3, p1

    invoke-interface {v3, v2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/LibrarySnapshot;

    :goto_0
    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v6

    move-object v3, v6

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const/16 v52, -0x9

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    move-object v0, v6

    move-object v6, v2

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v0, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v0

    new-instance v1, LV1/Q2;

    const/4 v3, 0x0

    move-object/from16 v4, p0

    invoke-direct {v1, v4, v2, v3}, LV1/Q2;-><init>(LV1/S2;Lcom/ar/music/app/data/LibrarySnapshot;Lu2/d;)V

    const/4 v2, 0x3

    invoke-static {v0, v3, v3, v1, v2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    invoke-virtual/range {p0 .. p0}, LV1/S2;->v()V

    return-void

    :cond_0
    move-object/from16 v0, p0

    goto :goto_0
.end method

.method public final l()V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, -0x10001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final l0(Ljava/lang/String;Z)V
    .locals 54

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p2

    new-instance v3, LV1/b2;

    invoke-direct {v3, v1, v2}, LV1/b2;-><init>(Ljava/lang/String;Z)V

    invoke-virtual {v0, v3}, LV1/S2;->n0(LD2/c;)V

    const-string v3, "reducedMotion"

    invoke-virtual {v1, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    if-eqz v2, :cond_2

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    iget-boolean v4, v3, LV1/j4;->y:Z

    if-eqz v4, :cond_1

    iget-boolean v4, v3, LV1/j4;->z:Z

    if-nez v4, :cond_1

    const/16 v51, 0x0

    const v52, -0x1000001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    :cond_1
    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    :cond_2
    return-void
.end method

.method public final m()V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, -0x1c001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final m0(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    const-string v0, "value"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, LR2/c;

    const/4 v1, 0x4

    invoke-direct {v0, p1, p2, v1}, LR2/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p0, v0}, LV1/S2;->n0(LD2/c;)V

    return-void
.end method

.method public final n()V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, -0x300001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final n0(LD2/c;)V
    .locals 54

    move-object/from16 v0, p0

    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LV1/j4;

    iget-object v2, v2, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    move-object/from16 v3, p1

    invoke-interface {v3, v2}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/Settings;

    :goto_0
    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v3, v4

    check-cast v3, LV1/j4;

    invoke-virtual {v2}, Lcom/ar/music/app/data/Settings;->getQuality()Ljava/lang/String;

    move-result-object v5

    iget-object v6, v0, LV1/S2;->l:LU1/l;

    iget-object v6, v6, LU1/l;->e:LT2/Q;

    invoke-virtual {v6}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LU1/a;

    invoke-static {v5, v6}, LU1/m;->a(Ljava/lang/String;LU1/a;)LU1/n;

    move-result-object v51

    const/16 v50, 0x0

    const/16 v52, -0x3

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v53, 0x7fff

    move-object v0, v4

    move-object v4, v2

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v0, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move-object/from16 v0, p0

    invoke-virtual {v0, v2}, LV1/S2;->i(Lcom/ar/music/app/data/Settings;)V

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v1

    new-instance v3, LV1/R2;

    const/4 v4, 0x0

    invoke-direct {v3, v0, v2, v4}, LV1/R2;-><init>(LV1/S2;Lcom/ar/music/app/data/Settings;Lu2/d;)V

    const/4 v2, 0x3

    invoke-static {v1, v4, v4, v3, v2}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    return-void

    :cond_0
    move-object/from16 v0, p0

    goto/16 :goto_0
.end method

.method public final o()V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const v52, -0x3000001

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const v53, 0xffff

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void
.end method

.method public final p(Lcom/ar/music/app/data/Track;)V
    .locals 3

    iget-object v0, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-object v0, v0, LV1/j4;->T:LV1/a2;

    iget-object v1, v0, LV1/a2;->a:Ljava/lang/String;

    invoke-virtual {p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-boolean v1, v0, LV1/a2;->b:Z

    if-nez v1, :cond_0

    iget-object v1, v0, LV1/a2;->c:Lcom/ar/music/app/data/LyricsDoc;

    if-nez v1, :cond_0

    iget-object v0, v0, LV1/a2;->d:Ljava/lang/String;

    if-eqz v0, :cond_1

    :cond_0
    return-void

    :cond_1
    invoke-virtual {p0, p1}, LV1/S2;->s(Lcom/ar/music/app/data/Track;)V

    return-void
.end method

.method public final q()Ljava/lang/String;
    .locals 15

    iget-object v0, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    invoke-static {}, Ljava/time/Instant;->now()Ljava/time/Instant;

    move-result-object v1

    invoke-virtual {v1}, Ljava/time/Instant;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v1, "toString(...)"

    invoke-static {v1, v3}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v6, v0, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    iget-object v1, v0, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v1}, Lcom/ar/music/app/data/LibrarySnapshot;->getLikedTrackIds()Ljava/util/List;

    move-result-object v8

    invoke-virtual {v1}, Lcom/ar/music/app/data/LibrarySnapshot;->getSavedAlbumIds()Ljava/util/List;

    move-result-object v9

    invoke-virtual {v1}, Lcom/ar/music/app/data/LibrarySnapshot;->getFollowedArtistIds()Ljava/util/List;

    move-result-object v10

    new-instance v11, Ljava/util/ArrayList;

    iget-object v2, v0, LV1/j4;->g:Ljava/util/List;

    const/16 v4, 0xa

    invoke-static {v2, v4}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v11, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/DownloadRecord;

    invoke-virtual {v4}, Lcom/ar/music/app/data/DownloadRecord;->getTrackId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentlyPlayedIds()Ljava/util/List;

    move-result-object v13

    invoke-virtual {v1}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentSearches()Ljava/util/List;

    move-result-object v14

    new-instance v1, Lcom/ar/music/app/data/ExportLibraryLists;

    iget-object v12, v0, LV1/j4;->f:Ljava/util/List;

    move-object v7, v1

    invoke-direct/range {v7 .. v14}, Lcom/ar/music/app/data/ExportLibraryLists;-><init>(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    new-instance v8, Lcom/ar/music/app/data/ExportQueue;

    iget-boolean v2, v0, LV1/j4;->J:Z

    iget-object v4, v0, LV1/j4;->K:Ljava/lang/String;

    iget-object v5, v0, LV1/j4;->H:Ljava/util/List;

    iget v0, v0, LV1/j4;->I:I

    invoke-direct {v8, v5, v0, v2, v4}, Lcom/ar/music/app/data/ExportQueue;-><init>(Ljava/util/List;IZLjava/lang/String;)V

    new-instance v0, Lcom/ar/music/app/data/LibraryExport;

    const/4 v9, 0x6

    const/4 v10, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v2, v0

    move-object v7, v1

    invoke-direct/range {v2 .. v10}, Lcom/ar/music/app/data/LibraryExport;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/ar/music/app/data/ExportProfile;Lcom/ar/music/app/data/Settings;Lcom/ar/music/app/data/ExportLibraryLists;Lcom/ar/music/app/data/ExportQueue;ILE2/g;)V

    iget-object v1, p0, LV1/S2;->j:Le3/c;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Lcom/ar/music/app/data/LibraryExport;->Companion:Lcom/ar/music/app/data/LibraryExport$Companion;

    invoke-virtual {v2}, Lcom/ar/music/app/data/LibraryExport$Companion;->serializer()Lkotlinx/serialization/KSerializer;

    move-result-object v2

    invoke-virtual {v1, v2, v0}, Le3/c;->b(Lkotlinx/serialization/KSerializer;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final r(ILjava/lang/String;)V
    .locals 3

    iget-object v0, p0, LV1/S2;->E:LQ2/B;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    invoke-static {p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v0

    new-instance v2, LV1/y2;

    invoke-direct {v2, p1, p0, p2, v1}, LV1/y2;-><init>(ILV1/S2;Ljava/lang/String;Lu2/d;)V

    const/4 p1, 0x3

    invoke-static {v0, v1, v1, v2, p1}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object p1

    iput-object p1, p0, LV1/S2;->E:LQ2/B;

    return-void
.end method

.method public final s(Lcom/ar/music/app/data/Track;)V
    .locals 56

    move-object/from16 v0, p0

    iget-object v1, v0, LV1/S2;->O:Ljava/util/LinkedHashMap;

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/LyricsDoc;

    iget-object v2, v0, LV1/S2;->m:LT2/Q;

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    :cond_0
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, LV1/j4;

    new-instance v6, LV1/a2;

    move-object/from16 v51, v6

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x0

    invoke-direct {v6, v7, v8, v1, v3}, LV1/a2;-><init>(Ljava/lang/String;ZLcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;)V

    const/16 v53, 0x0

    const/16 v54, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const-wide/16 v37, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v52, 0x0

    const v55, 0xdfff

    invoke-static/range {v5 .. v55}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    return-void

    :cond_1
    iget-object v1, v0, LV1/S2;->L:LQ2/B;

    if-eqz v1, :cond_2

    invoke-virtual {v1, v3}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    :goto_0
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v4, v1

    check-cast v4, LV1/j4;

    new-instance v5, LV1/a2;

    move-object/from16 v50, v5

    invoke-virtual/range {p1 .. p1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x1

    invoke-direct {v5, v6, v7, v3, v3}, LV1/a2;-><init>(Ljava/lang/String;ZLcom/ar/music/app/data/LyricsDoc;Ljava/lang/String;)V

    const/16 v52, 0x0

    const/16 v53, -0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v51, 0x0

    const v54, 0xdfff

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v2, v1, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v1

    new-instance v2, LV1/z2;

    move-object/from16 v4, p1

    invoke-direct {v2, v0, v4, v3}, LV1/z2;-><init>(LV1/S2;Lcom/ar/music/app/data/Track;Lu2/d;)V

    const/4 v4, 0x3

    invoke-static {v1, v3, v3, v2, v4}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object v1

    iput-object v1, v0, LV1/S2;->L:LQ2/B;

    return-void

    :cond_3
    move-object/from16 v4, p1

    goto/16 :goto_0
.end method

.method public final t(I)V
    .locals 4

    iget-object v0, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LV1/j4;

    iget-boolean v1, v0, LV1/j4;->L:Z

    if-eqz v1, :cond_4

    iget-boolean v1, v0, LV1/j4;->N:Z

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, v0, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    sub-int/2addr v1, p1

    const/4 p1, 0x3

    if-le v1, p1, :cond_1

    return-void

    :cond_1
    iget-object p1, p0, LV1/S2;->E:LQ2/B;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, LQ2/f0;->isActive()Z

    move-result p1

    if-ne p1, v2, :cond_2

    return-void

    :cond_2
    iget-object p1, v0, LV1/j4;->e:Ljava/util/Map;

    iget-object v1, v0, LV1/j4;->E:Ljava/lang/String;

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ar/music/app/data/Track;

    invoke-static {p1}, Lcom/ar/music/app/data/MoodsKt;->resolveTrackMood(Lcom/ar/music/app/data/Track;)Ljava/lang/String;

    move-result-object p1

    iget v1, p0, LV1/S2;->D:I

    const-string v2, "normal"

    invoke-static {p1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    iget-object v0, v0, LV1/j4;->M:Ljava/lang/String;

    invoke-static {v0, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    move-object p1, v0

    :cond_3
    invoke-virtual {p0, v1, p1}, LV1/S2;->r(ILjava/lang/String;)V

    :cond_4
    :goto_0
    return-void
.end method

.method public final u()V
    .locals 64

    move-object/from16 v0, p0

    iget-boolean v1, v0, LV1/S2;->w:Z

    if-nez v1, :cond_10

    iget-boolean v1, v0, LV1/S2;->v:Z

    if-eqz v1, :cond_10

    iget-boolean v1, v0, LV1/S2;->x:Z

    if-eqz v1, :cond_10

    iget-boolean v1, v0, LV1/S2;->y:Z

    if-nez v1, :cond_0

    goto/16 :goto_8

    :cond_0
    iget-object v1, v0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v1, :cond_1

    return-void

    :cond_1
    const/4 v2, 0x1

    iput-boolean v2, v0, LV1/S2;->w:Z

    iget-object v2, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LV1/j4;

    iget-object v4, v0, LV1/S2;->z:Lcom/ar/music/app/data/PlaybackSnapshot;

    invoke-virtual {v4}, Lcom/ar/music/app/data/PlaybackSnapshot;->getQueue()Ljava/util/List;

    move-result-object v5

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_2
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Ljava/lang/String;

    iget-object v9, v3, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v9, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_4

    return-void

    :cond_4
    invoke-virtual {v4}, Lcom/ar/music/app/data/PlaybackSnapshot;->getCurrentTrackId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v7

    const/4 v15, 0x0

    if-eqz v7, :cond_5

    goto :goto_1

    :cond_5
    move-object v5, v15

    :goto_1
    if-nez v5, :cond_6

    invoke-static {v6}, Lr2/l;->H(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    :cond_6
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    move-result v7

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_7
    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_9

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    iget-object v10, v3, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v10, v9}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/ar/music/app/data/Track;

    if-eqz v9, :cond_8

    invoke-virtual {v0, v9}, LV1/S2;->j(Lcom/ar/music/app/data/Track;)Landroidx/media3/common/MediaItem;

    move-result-object v9

    goto :goto_3

    :cond_8
    move-object v9, v15

    :goto_3
    if-eqz v9, :cond_7

    invoke-virtual {v14, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_9
    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_a

    return-void

    :cond_a
    invoke-static {v14}, Lr2/m;->t(Ljava/util/List;)I

    move-result v8

    const/4 v13, 0x0

    invoke-static {v7, v13, v8}, LE1/b;->C(III)I

    move-result v12

    const-string v7, "off"

    const-string v8, "all"

    const-string v9, "one"

    filled-new-array {v7, v8, v9}, [Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Lr2/A;->p([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v8

    invoke-virtual {v4}, Lcom/ar/music/app/data/PlaybackSnapshot;->getRepeat()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v8, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_b

    invoke-virtual {v4}, Lcom/ar/music/app/data/PlaybackSnapshot;->getRepeat()Ljava/lang/String;

    move-result-object v7

    :cond_b
    move-object/from16 v57, v7

    invoke-virtual {v4}, Lcom/ar/music/app/data/PlaybackSnapshot;->getRadioMood()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lcom/ar/music/app/data/MoodsKt;->isMoodId(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_c

    invoke-virtual {v4}, Lcom/ar/music/app/data/PlaybackSnapshot;->getRadioMood()Ljava/lang/String;

    move-result-object v7

    :goto_4
    move-object/from16 v58, v7

    goto :goto_5

    :cond_c
    const-string v7, "normal"

    goto :goto_4

    :goto_5
    iget-object v7, v3, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v7, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    move-object/from16 v59, v7

    check-cast v59, Lcom/ar/music/app/data/Track;

    :goto_6
    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v11

    move-object/from16 v36, v11

    check-cast v36, LV1/j4;

    if-eqz v59, :cond_d

    invoke-virtual/range {v59 .. v59}, Lcom/ar/music/app/data/Track;->getDurationSec()I

    move-result v7

    goto :goto_7

    :cond_d
    move v7, v13

    :goto_7
    int-to-double v7, v7

    move-wide/from16 v38, v7

    invoke-virtual {v4}, Lcom/ar/music/app/data/PlaybackSnapshot;->getShuffle()Z

    move-result v42

    invoke-virtual {v4}, Lcom/ar/music/app/data/PlaybackSnapshot;->getRadioActive()Z

    move-result v44

    const/16 v54, 0x0

    const v55, 0x2fffffff

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v16, 0x0

    move-object/from16 v60, v11

    move-object/from16 v11, v16

    move/from16 v61, v12

    move-object/from16 v12, v16

    move-object/from16 v13, v16

    move-object/from16 v62, v14

    move-object/from16 v14, v16

    move-object/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x1

    const/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const v56, 0xff80

    move-object/from16 v63, v6

    move-object/from16 v6, v36

    move-object/from16 v36, v5

    move-object/from16 v40, v63

    move/from16 v41, v61

    move-object/from16 v43, v57

    move-object/from16 v45, v58

    invoke-static/range {v6 .. v56}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v6

    move-object/from16 v7, v60

    invoke-virtual {v2, v7, v6}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_f

    new-instance v2, LV1/X2;

    invoke-direct {v2}, LV1/X2;-><init>()V

    iget-object v5, v0, LV1/S2;->o:LT2/Q;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v6, 0x0

    invoke-virtual {v5, v6, v2}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    const-wide/16 v5, 0x0

    move/from16 v8, v61

    move-object/from16 v7, v62

    invoke-virtual {v1, v7, v8, v5, v6}, Landroidx/media3/session/MediaController;->setMediaItems(Ljava/util/List;IJ)V

    invoke-virtual {v1}, Landroidx/media3/session/MediaController;->prepare()V

    const/4 v9, 0x0

    invoke-virtual {v1, v9}, Landroidx/media3/session/MediaController;->setPlayWhenReady(Z)V

    invoke-virtual {v4}, Lcom/ar/music/app/data/PlaybackSnapshot;->getShuffle()Z

    move-result v2

    invoke-virtual {v1, v2}, Landroidx/media3/session/MediaController;->setShuffleModeEnabled(Z)V

    invoke-static/range {v57 .. v57}, LV1/S2;->P(Ljava/lang/String;)I

    move-result v2

    invoke-virtual {v1, v2}, Landroidx/media3/session/MediaController;->setRepeatMode(I)V

    iget-object v1, v3, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v0, v1}, LV1/S2;->i(Lcom/ar/music/app/data/Settings;)V

    invoke-virtual {v4}, Lcom/ar/music/app/data/PlaybackSnapshot;->getRadioActive()Z

    move-result v1

    if-eqz v1, :cond_e

    iget-object v1, v3, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    :cond_e
    return-void

    :cond_f
    move/from16 v12, v61

    move-object/from16 v14, v62

    move-object/from16 v6, v63

    const/4 v13, 0x0

    const/4 v15, 0x0

    goto/16 :goto_6

    :cond_10
    :goto_8
    return-void
.end method

.method public final v()V
    .locals 66

    move-object/from16 v7, p0

    iget-object v0, v7, LV1/S2;->m:LT2/Q;

    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/j4;

    iget-object v2, v1, LV1/j4;->d:Lcom/ar/music/app/data/LibrarySnapshot;

    invoke-virtual {v2}, Lcom/ar/music/app/data/LibrarySnapshot;->getRecentlyPlayedIds()Ljava/util/List;

    move-result-object v2

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    iget-object v5, v1, LV1/j4;->e:Ljava/util/Map;

    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/ar/music/app/data/Track;

    if-eqz v4, :cond_0

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    const/16 v2, 0xc

    invoke-static {v3, v2}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    const/4 v14, 0x0

    const/4 v4, 0x2

    if-ge v3, v4, :cond_5

    iget-object v1, v1, LV1/j4;->R:LV1/Q3;

    iget-object v1, v1, LV1/Q3;->a:Ljava/lang/String;

    const-string v2, "idle"

    invoke-static {v1, v2}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    :cond_2
    invoke-virtual {v0}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v15, v1

    check-cast v15, LV1/j4;

    new-instance v2, LV1/Q3;

    move-object/from16 v59, v2

    invoke-direct {v2}, LV1/Q3;-><init>()V

    const/16 v63, 0x0

    const/16 v64, -0x1

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const-wide/16 v47, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const/16 v57, 0x0

    const/16 v58, 0x0

    const/16 v60, 0x0

    const/16 v61, 0x0

    const/16 v62, 0x0

    const v65, 0xf7ff

    invoke-static/range {v15 .. v65}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    :cond_3
    const-string v0, ""

    iput-object v0, v7, LV1/S2;->I:Ljava/lang/String;

    iget-object v0, v7, LV1/S2;->H:LQ2/B;

    if-eqz v0, :cond_4

    invoke-virtual {v0, v14}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_4
    return-void

    :cond_5
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_6
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/ar/music/app/data/Track;

    invoke-static {v5}, Lcom/ar/music/app/data/MoodsKt;->resolveTrackMood(Lcom/ar/music/app/data/Track;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    const/4 v9, 0x0

    if-eqz v8, :cond_7

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    goto :goto_2

    :cond_7
    move v8, v9

    :goto_2
    add-int/lit8 v8, v8, 0x1

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v0, v6, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v5}, Lcom/ar/music/app/data/Track;->getPrimaryArtist()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LN2/o;->G0(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_6

    const-string v6, "Unknown artist"

    invoke-virtual {v5, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_6

    invoke-virtual {v1, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    if-eqz v6, :cond_8

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v9

    :cond_8
    add-int/lit8 v9, v9, 0x1

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v1, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_9
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    const-string v3, "<get-entries>(...)"

    invoke-static {v3, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v5, LV1/h1;

    const/4 v6, 0x4

    invoke-direct {v5, v6}, LV1/h1;-><init>(I)V

    new-instance v6, LV1/i1;

    const/4 v8, 0x1

    invoke-direct {v6, v5, v8}, LV1/i1;-><init>(Ljava/util/Comparator;I)V

    invoke-static {v0, v6}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v4}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    new-instance v5, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v0, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v5, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/Map$Entry;

    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_a
    invoke-virtual {v1}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-static {v3, v0}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, LV1/h1;

    const/4 v3, 0x5

    invoke-direct {v1, v3}, LV1/h1;-><init>(I)V

    new-instance v3, LV1/i1;

    const/4 v8, 0x2

    invoke-direct {v3, v1, v8}, LV1/i1;-><init>(Ljava/util/Comparator;I)V

    invoke-static {v0, v3}, Lr2/l;->T(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0, v4}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    invoke-static {v0, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_b
    new-instance v12, LG1/c;

    const/16 v0, 0xe

    invoke-direct {v12, v0}, LG1/c;-><init>(I)V

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-string v9, ","

    const/16 v13, 0x1e

    move-object v8, v2

    invoke-static/range {v8 .. v13}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v0

    const/4 v12, 0x0

    const-string v9, ","

    const/16 v13, 0x3e

    move-object v8, v5

    invoke-static/range {v8 .. v13}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v1

    const-string v9, "|"

    move-object v8, v3

    invoke-static/range {v8 .. v13}, Lr2/l;->M(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LD2/c;I)Ljava/lang/String;

    move-result-object v4

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "|"

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    iget-object v0, v7, LV1/S2;->I:Ljava/lang/String;

    invoke-static {v8, v0}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    return-void

    :cond_c
    iput-object v8, v7, LV1/S2;->I:Ljava/lang/String;

    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v2, v6}, Lr2/n;->y(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/Track;

    invoke-virtual {v1}, Lcom/ar/music/app/data/Track;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_d
    iget-object v0, v7, LV1/S2;->H:LQ2/B;

    if-eqz v0, :cond_e

    invoke-virtual {v0, v14}, LQ2/f0;->b(Ljava/util/concurrent/CancellationException;)V

    :cond_e
    invoke-static/range {p0 .. p0}, Landroidx/lifecycle/N;->h(Landroidx/lifecycle/T;)Ls1/a;

    move-result-object v9

    new-instance v10, LV1/A2;

    const/4 v6, 0x0

    move-object v0, v10

    move-object/from16 v1, p0

    move-object v2, v5

    move-object v5, v8

    invoke-direct/range {v0 .. v6}, LV1/A2;-><init>(LV1/S2;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;Lu2/d;)V

    const/4 v0, 0x3

    invoke-static {v9, v14, v14, v10, v0}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    move-result-object v0

    iput-object v0, v7, LV1/S2;->H:LQ2/B;

    return-void
.end method

.method public final w(LV1/T2;)V
    .locals 54

    const-string v0, "nav"

    move-object/from16 v12, p1

    invoke-static {v0, v12}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v0, p0

    :goto_0
    iget-object v15, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v15}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v14

    move-object v1, v14

    check-cast v1, LV1/j4;

    const/16 v49, 0x0

    const v50, -0x802801

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 v52, v14

    move-object/from16 v14, v16

    const/16 v16, 0x0

    move-object/from16 v53, v15

    move/from16 v15, v16

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const-wide/16 v33, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const v51, 0xffff

    move-object/from16 v12, p1

    invoke-static/range {v1 .. v51}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v1

    move-object/from16 v3, v52

    move-object/from16 v2, v53

    invoke-virtual {v2, v3, v1}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    move-object/from16 v12, p1

    goto :goto_0
.end method

.method public final x()V
    .locals 7

    iget-object v0, p0, LV1/S2;->u:Landroidx/media3/session/MediaController;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/j4;

    iget-object v2, v1, LV1/j4;->H:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1

    return-void

    :cond_1
    iget-boolean v3, v1, LV1/j4;->J:Z

    const/4 v4, 0x1

    iget v1, v1, LV1/j4;->I:I

    if-eqz v3, :cond_4

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v3

    if-le v3, v4, :cond_4

    new-instance v3, LK2/d;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    sub-int/2addr v2, v4

    const/4 v5, 0x0

    invoke-direct {v3, v5, v2, v4}, LK2/b;-><init>(III)V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, LK2/b;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    :goto_0
    move-object v5, v3

    check-cast v5, LK2/c;

    iget-boolean v6, v5, LK2/c;->f:Z

    if-eqz v6, :cond_3

    invoke-virtual {v5}, LK2/c;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    if-eq v6, v1, :cond_2

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    sget-object v3, LI2/e;->d:LI2/d;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v5

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LI2/e;->e:LI2/a;

    invoke-virtual {v3}, LI2/a;->c()Ljava/util/Random;

    move-result-object v3

    invoke-virtual {v3, v5}, Ljava/util/Random;->nextInt(I)I

    move-result v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    goto :goto_1

    :cond_4
    add-int/lit8 v3, v1, 0x1

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    rem-int v2, v3, v2

    :goto_1
    const-wide/16 v5, 0x0

    if-ne v2, v1, :cond_5

    invoke-virtual {v0, v5, v6}, Landroidx/media3/session/MediaController;->seekTo(J)V

    invoke-virtual {v0, v4}, Landroidx/media3/session/MediaController;->setPlayWhenReady(Z)V

    :try_start_0
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->play()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_2
    invoke-virtual {p0}, LV1/S2;->b0()V

    return-void

    :cond_5
    invoke-virtual {v0, v2, v5, v6}, Landroidx/media3/session/MediaController;->seekTo(IJ)V

    invoke-virtual {v0, v4}, Landroidx/media3/session/MediaController;->setPlayWhenReady(Z)V

    :try_start_1
    invoke-virtual {v0}, Landroidx/media3/session/MediaController;->play()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_3
    invoke-virtual {p0}, LV1/S2;->b0()V

    return-void
.end method

.method public final y(Z)V
    .locals 54

    move-object/from16 v0, p0

    :cond_0
    iget-object v1, v0, LV1/S2;->m:LT2/Q;

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, LV1/j4;

    const/16 v51, 0x0

    const/16 v52, -0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const-wide/16 v35, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const v53, 0xbfff

    move/from16 v50, p1

    invoke-static/range {v3 .. v53}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LV1/j4;

    iget-object v1, v1, LV1/j4;->b:Lcom/ar/music/app/data/Settings;

    invoke-virtual {v0, v1}, LV1/S2;->i(Lcom/ar/music/app/data/Settings;)V

    return-void
.end method

.method public final z(Ljava/lang/String;Ljava/lang/String;)V
    .locals 55

    move-object/from16 v0, p2

    const-string v1, "id"

    invoke-static {v1, v0}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v1, p0

    :cond_0
    iget-object v2, v1, LV1/S2;->m:LT2/Q;

    invoke-virtual {v2}, LT2/Q;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LV1/j4;

    new-instance v5, LV1/F0;

    move-object/from16 v17, v5

    move-object/from16 v15, p1

    invoke-direct {v5, v15, v0}, LV1/F0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/16 v52, 0x0

    const v53, -0x81e001

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    move-object/from16 v15, v16

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const-wide/16 v36, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const v54, 0xffff

    invoke-static/range {v4 .. v54}, LV1/j4;->a(LV1/j4;Lcom/ar/music/app/data/Settings;ZLcom/ar/music/app/data/LibrarySnapshot;Ljava/util/LinkedHashMap;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/List;Ljava/lang/String;Ljava/util/LinkedHashSet;Ljava/util/Map;LV1/T2;LV1/C1;LV1/F0;ZZZZZZZLjava/lang/String;ZLV1/i4;ZZILV1/h4;ZLjava/lang/Boolean;Ljava/lang/String;ZDLjava/util/List;IZLjava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;LV1/R0;LV1/Q3;LV1/W3;LV1/a2;ZLU1/n;II)LV1/j4;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, LT2/Q;->h(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-void
.end method
