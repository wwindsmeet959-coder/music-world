.class public final Lcom/ar/music/app/playback/AudioEffectsManager;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final _active:LT2/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/y;"
        }
    .end annotation
.end field

.field private final _waveform:LT2/y;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/y;"
        }
    .end annotation
.end field

.field private final active:LT2/O;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/O;"
        }
    .end annotation
.end field

.field private eqBands:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private eqEnabled:Z

.field private equalizer:Landroid/media/audiofx/Equalizer;

.field private sessionId:I

.field private final uiFrequenciesMilliHz:[I

.field private visualizer:Landroid/media/audiofx/Visualizer;

.field private visualizerPermitted:Z

.field private visualizerWanted:Z

.field private final waveform:LT2/O;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LT2/O;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    filled-new-array {v0, v0, v0, v0, v0}, [Ljava/lang/Float;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->eqBands:Ljava/util/List;

    const/16 v0, 0x40

    new-array v0, v0, [F

    invoke-static {v0}, LT2/F;->b(Ljava/lang/Object;)LT2/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->_waveform:LT2/y;

    iput-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->waveform:LT2/O;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, LT2/F;->b(Ljava/lang/Object;)LT2/Q;

    move-result-object v0

    iput-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->_active:LT2/y;

    iput-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->active:LT2/O;

    const v0, 0x3a980

    const v1, 0xf4240

    const v2, 0xea60

    const v3, 0x3567e0

    const v4, 0x895440

    filled-new-array {v2, v0, v1, v3, v4}, [I

    move-result-object v0

    iput-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->uiFrequenciesMilliHz:[I

    return-void
.end method

.method public static final synthetic access$get_waveform$p(Lcom/ar/music/app/playback/AudioEffectsManager;)LT2/y;
    .locals 0

    iget-object p0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->_waveform:LT2/y;

    return-object p0
.end method

.method private final refreshVisualizer()V
    .locals 6

    iget-boolean v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->visualizerWanted:Z

    const/4 v1, 0x0

    const/4 v2, 0x0

    if-eqz v0, :cond_4

    iget-boolean v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->visualizerPermitted:Z

    if-eqz v0, :cond_4

    iget v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->sessionId:I

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->visualizer:Landroid/media/audiofx/Visualizer;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->_active:LT2/y;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    check-cast v0, LT2/Q;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v2, v1}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void

    :cond_1
    :try_start_0
    invoke-static {}, Landroid/media/audiofx/Visualizer;->getCaptureSizeRange()[I

    move-result-object v0

    aget v0, v0, v1

    const/16 v3, 0x80

    if-ge v0, v3, :cond_2

    move v0, v3

    :cond_2
    new-instance v3, Landroid/media/audiofx/Visualizer;

    iget v4, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->sessionId:I

    invoke-direct {v3, v4}, Landroid/media/audiofx/Visualizer;-><init>(I)V

    invoke-virtual {v3, v0}, Landroid/media/audiofx/Visualizer;->setCaptureSize(I)I

    new-instance v0, Lcom/ar/music/app/playback/AudioEffectsManager$refreshVisualizer$2$1;

    invoke-direct {v0, p0}, Lcom/ar/music/app/playback/AudioEffectsManager$refreshVisualizer$2$1;-><init>(Lcom/ar/music/app/playback/AudioEffectsManager;)V

    invoke-static {}, Landroid/media/audiofx/Visualizer;->getMaxCaptureRate()I

    move-result v4

    div-int/lit8 v4, v4, 0x2

    const/4 v5, 0x1

    invoke-virtual {v3, v0, v4, v5, v1}, Landroid/media/audiofx/Visualizer;->setDataCaptureListener(Landroid/media/audiofx/Visualizer$OnDataCaptureListener;IZZ)I

    invoke-virtual {v3, v5}, Landroid/media/audiofx/Visualizer;->setEnabled(Z)I

    iput-object v3, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->visualizer:Landroid/media/audiofx/Visualizer;

    iget-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->_active:LT2/y;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    check-cast v0, LT2/Q;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v2, v1}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    sget-object v0, Lq2/y;->a:Lq2/y;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v0

    :goto_0
    invoke-static {v0}, Lq2/l;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_3

    iput-object v2, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->visualizer:Landroid/media/audiofx/Visualizer;

    iget-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->_active:LT2/y;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    check-cast v0, LT2/Q;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v2, v1}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    :cond_3
    return-void

    :cond_4
    :goto_1
    iget-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->visualizer:Landroid/media/audiofx/Visualizer;

    if-eqz v0, :cond_5

    :try_start_1
    invoke-virtual {v0, v1}, Landroid/media/audiofx/Visualizer;->setEnabled(Z)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v1

    invoke-static {v1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_2
    :try_start_2
    invoke-virtual {v0}, Landroid/media/audiofx/Visualizer;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_3

    :catchall_2
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_5
    :goto_3
    iput-object v2, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->visualizer:Landroid/media/audiofx/Visualizer;

    iget-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->_active:LT2/y;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    check-cast v0, LT2/Q;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v2, v1}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method private final releaseEffects()V
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->equalizer:Landroid/media/audiofx/Equalizer;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    :try_start_0
    invoke-virtual {v0, v1}, Landroid/media/audiofx/AudioEffect;->setEnabled(Z)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v2

    invoke-static {v2}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_0
    :try_start_1
    invoke-virtual {v0}, Landroid/media/audiofx/AudioEffect;->release()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_0
    :goto_1
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->equalizer:Landroid/media/audiofx/Equalizer;

    iget-object v2, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->visualizer:Landroid/media/audiofx/Visualizer;

    if-eqz v2, :cond_1

    :try_start_2
    invoke-virtual {v2, v1}, Landroid/media/audiofx/Visualizer;->setEnabled(Z)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v1

    invoke-static {v1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_2
    :try_start_3
    invoke-virtual {v2}, Landroid/media/audiofx/Visualizer;->release()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception v1

    invoke-static {v1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_1
    :goto_3
    iput-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->visualizer:Landroid/media/audiofx/Visualizer;

    iget-object v1, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->_active:LT2/y;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    check-cast v1, LT2/Q;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v0, v2}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method


# virtual methods
.method public final applyEqualizer(ZLjava/util/List;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;)V"
        }
    .end annotation

    const-string v0, "bands"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iput-boolean p1, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->eqEnabled:Z

    const/4 v0, 0x5

    invoke-static {p2, v0}, Lr2/l;->U(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    if-ne v1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p2

    filled-new-array {v1, v2, v3, v4, p2}, [Ljava/lang/Float;

    move-result-object p2

    invoke-static {p2}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    :goto_0
    iput-object p2, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->eqBands:Ljava/util/List;

    iget-object p2, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->equalizer:Landroid/media/audiofx/Equalizer;

    const/4 v1, 0x0

    if-eqz p2, :cond_1

    :try_start_0
    invoke-virtual {p2, v1}, Landroid/media/audiofx/AudioEffect;->setEnabled(Z)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v2

    invoke-static {v2}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_1
    :try_start_1
    invoke-virtual {p2}, Landroid/media/audiofx/AudioEffect;->release()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p2

    invoke-static {p2}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_1
    :goto_2
    const/4 p2, 0x0

    iput-object p2, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->equalizer:Landroid/media/audiofx/Equalizer;

    if-eqz p1, :cond_9

    iget p1, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->sessionId:I

    if-nez p1, :cond_2

    goto/16 :goto_9

    :cond_2
    :try_start_2
    new-instance p1, Landroid/media/audiofx/Equalizer;

    iget p2, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->sessionId:I

    invoke-direct {p1, v1, p2}, Landroid/media/audiofx/Equalizer;-><init>(II)V

    invoke-virtual {p1}, Landroid/media/audiofx/Equalizer;->getBandLevelRange()[S

    move-result-object p2

    aget-short v2, p2, v1

    const/4 v3, 0x1

    aget-short p2, p2, v3

    invoke-virtual {p1}, Landroid/media/audiofx/Equalizer;->getNumberOfBands()S

    move-result v4

    if-lez v4, :cond_8

    new-array v5, v4, [I

    move v6, v1

    :goto_3
    const/high16 v7, -0x80000000

    if-ge v6, v4, :cond_3

    aput v7, v5, v6

    add-int/lit8 v6, v6, 0x1

    goto :goto_3

    :catchall_2
    move-exception p1

    goto :goto_8

    :cond_3
    move v6, v1

    :goto_4
    if-ge v6, v0, :cond_6

    const v8, 0x7fffffff

    move v9, v1

    move v10, v9

    :goto_5
    if-ge v9, v4, :cond_5

    int-to-short v11, v9

    invoke-virtual {p1, v11}, Landroid/media/audiofx/Equalizer;->getCenterFreq(S)I

    move-result v11

    iget-object v12, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->uiFrequenciesMilliHz:[I

    aget v12, v12, v6

    sub-int/2addr v11, v12

    invoke-static {v11}, Ljava/lang/Math;->abs(I)I

    move-result v11

    if-ge v11, v8, :cond_4

    move v10, v9

    move v8, v11

    :cond_4
    add-int/lit8 v9, v9, 0x1

    goto :goto_5

    :cond_5
    iget-object v8, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->eqBands:Ljava/util/List;

    invoke-interface {v8, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->floatValue()F

    move-result v8

    const/high16 v9, -0x40800000    # -1.0f

    const/high16 v11, 0x3f800000    # 1.0f

    invoke-static {v8, v9, v11}, LE1/b;->B(FFF)F

    move-result v8

    const/high16 v9, 0x44960000    # 1200.0f

    mul-float/2addr v8, v9

    float-to-int v8, v8

    invoke-static {v8, v2, p2}, LE1/b;->C(III)I

    move-result v8

    aput v8, v5, v10

    add-int/lit8 v6, v6, 0x1

    goto :goto_4

    :cond_6
    move v0, v1

    :goto_6
    if-ge v0, v4, :cond_8

    aget v6, v5, v0

    if-ne v6, v7, :cond_7

    invoke-static {v1, v2, p2}, LE1/b;->C(III)I

    move-result v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :cond_7
    int-to-short v8, v0

    int-to-short v6, v6

    :try_start_3
    invoke-virtual {p1, v8, v6}, Landroid/media/audiofx/Equalizer;->setBandLevel(SS)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_7

    :catchall_3
    move-exception v6

    :try_start_4
    invoke-static {v6}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_7
    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    :cond_8
    invoke-virtual {p1, v3}, Landroid/media/audiofx/AudioEffect;->setEnabled(Z)I

    iput-object p1, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->equalizer:Landroid/media/audiofx/Equalizer;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_9

    :goto_8
    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_9
    :goto_9
    return-void
.end method

.method public final attachSession(I)V
    .locals 1

    iget v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->sessionId:I

    if-ne p1, v0, :cond_0

    if-eqz p1, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/ar/music/app/playback/AudioEffectsManager;->releaseEffects()V

    iput p1, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->sessionId:I

    if-eqz p1, :cond_1

    iget-boolean p1, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->eqEnabled:Z

    iget-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->eqBands:Ljava/util/List;

    invoke-virtual {p0, p1, v0}, Lcom/ar/music/app/playback/AudioEffectsManager;->applyEqualizer(ZLjava/util/List;)V

    invoke-direct {p0}, Lcom/ar/music/app/playback/AudioEffectsManager;->refreshVisualizer()V

    :cond_1
    return-void
.end method

.method public final detachSession()V
    .locals 3

    invoke-direct {p0}, Lcom/ar/music/app/playback/AudioEffectsManager;->releaseEffects()V

    const/4 v0, 0x0

    iput v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->sessionId:I

    iget-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->_active:LT2/y;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    check-cast v0, LT2/Q;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method public final getActive()LT2/O;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LT2/O;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->active:LT2/O;

    return-object v0
.end method

.method public final getWaveform()LT2/O;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LT2/O;"
        }
    .end annotation

    iget-object v0, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->waveform:LT2/O;

    return-object v0
.end method

.method public final setVisualizerPermission(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->visualizerPermitted:Z

    invoke-direct {p0}, Lcom/ar/music/app/playback/AudioEffectsManager;->refreshVisualizer()V

    return-void
.end method

.method public final setVisualizerWanted(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/ar/music/app/playback/AudioEffectsManager;->visualizerWanted:Z

    invoke-direct {p0}, Lcom/ar/music/app/playback/AudioEffectsManager;->refreshVisualizer()V

    return-void
.end method
