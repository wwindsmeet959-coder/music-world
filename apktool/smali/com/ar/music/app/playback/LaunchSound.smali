.class public final Lcom/ar/music/app/playback/LaunchSound;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/ar/music/app/playback/LaunchSound;

.field private static final SAMPLE_RATE:I = 0xac44

.field private static volatile activeTrack:Landroid/media/AudioTrack;

.field private static volatile generation:I

.field private static volatile pcm:[S


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ar/music/app/playback/LaunchSound;

    invoke-direct {v0}, Lcom/ar/music/app/playback/LaunchSound;-><init>()V

    sput-object v0, Lcom/ar/music/app/playback/LaunchSound;->INSTANCE:Lcom/ar/music/app/playback/LaunchSound;

    const/16 v0, 0x8

    sput v0, Lcom/ar/music/app/playback/LaunchSound;->$stable:I

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(I)V
    .locals 0

    invoke-static {p0}, Lcom/ar/music/app/playback/LaunchSound;->play$lambda$11$lambda$3$lambda$2(I)V

    return-void
.end method

.method public static synthetic b(Landroid/content/Context;I[S)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ar/music/app/playback/LaunchSound;->play$lambda$11(Landroid/content/Context;I[S)V

    return-void
.end method

.method public static synthetic play$default(Lcom/ar/music/app/playback/LaunchSound;Landroid/content/Context;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    :cond_0
    invoke-virtual {p0, p1}, Lcom/ar/music/app/playback/LaunchSound;->play(Landroid/content/Context;)V

    return-void
.end method

.method private static final play$lambda$11(Landroid/content/Context;I[S)V
    .locals 12

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    const-class v1, Landroid/media/AudioManager;

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/media/AudioManager;

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    const/16 v2, 0xd

    const/4 v3, 0x4

    const/4 v4, 0x0

    if-eqz p0, :cond_1

    new-instance p0, Landroid/media/AudioFocusRequest$Builder;

    const/4 v5, 0x3

    invoke-direct {p0, v5}, Landroid/media/AudioFocusRequest$Builder;-><init>(I)V

    new-instance v5, Landroid/media/AudioAttributes$Builder;

    invoke-direct {v5}, Landroid/media/AudioAttributes$Builder;-><init>()V

    invoke-virtual {v5, v2}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    move-result-object v5

    invoke-virtual {v5, v3}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    move-result-object v5

    invoke-virtual {v5}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    move-result-object v5

    invoke-virtual {p0, v5}, Landroid/media/AudioFocusRequest$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioFocusRequest$Builder;

    move-result-object p0

    invoke-virtual {p0, v4}, Landroid/media/AudioFocusRequest$Builder;->setWillPauseWhenDucked(Z)Landroid/media/AudioFocusRequest$Builder;

    move-result-object p0

    new-instance v5, Lcom/ar/music/app/playback/a;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0, v5}, Landroid/media/AudioFocusRequest$Builder;->setOnAudioFocusChangeListener(Landroid/media/AudioManager$OnAudioFocusChangeListener;)Landroid/media/AudioFocusRequest$Builder;

    move-result-object p0

    invoke-virtual {p0}, Landroid/media/AudioFocusRequest$Builder;->build()Landroid/media/AudioFocusRequest;

    move-result-object p0

    goto :goto_1

    :cond_1
    move-object p0, v0

    :goto_1
    :try_start_0
    sget v5, Lcom/ar/music/app/playback/LaunchSound;->generation:I

    if-eq p1, v5, :cond_2

    return-void

    :cond_2
    const/4 v5, 0x1

    if-eqz v1, :cond_4

    if-eqz p0, :cond_4

    invoke-virtual {v1, p0}, Landroid/media/AudioManager;->requestAudioFocus(Landroid/media/AudioFocusRequest;)I

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-ne v6, v5, :cond_3

    goto :goto_2

    :cond_3
    move v6, v4

    goto :goto_3

    :catchall_0
    move-object v2, v0

    goto/16 :goto_19

    :cond_4
    :goto_2
    move v6, v5

    :goto_3
    if-eqz v6, :cond_14

    :try_start_1
    sget v7, Lcom/ar/music/app/playback/LaunchSound;->generation:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    if-eq p1, v7, :cond_5

    goto/16 :goto_17

    :cond_5
    if-eqz v1, :cond_6

    :try_start_2
    invoke-virtual {v1}, Landroid/media/AudioManager;->getRingerMode()I

    move-result v7

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception v7

    :try_start_3
    invoke-static {v7}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    move-result-object v7

    goto :goto_4

    :catchall_2
    move-object v2, v0

    :catchall_3
    move v4, v6

    goto/16 :goto_19

    :cond_6
    move-object v7, v0

    :goto_4
    instance-of v8, v7, Lq2/k;

    if-eqz v8, :cond_7

    move-object v7, v0

    :cond_7
    check-cast v7, Ljava/lang/Integer;

    if-nez v7, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v8

    if-eqz v8, :cond_12

    :goto_5
    if-nez v7, :cond_9

    goto :goto_6

    :cond_9
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    if-ne v7, v5, :cond_a

    goto/16 :goto_15

    :cond_a
    :goto_6
    const v7, 0xac44

    const/4 v8, 0x2

    invoke-static {v7, v3, v8}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    move-result v9

    new-instance v10, Landroid/media/AudioTrack$Builder;

    invoke-direct {v10}, Landroid/media/AudioTrack$Builder;-><init>()V

    new-instance v11, Landroid/media/AudioAttributes$Builder;

    invoke-direct {v11}, Landroid/media/AudioAttributes$Builder;-><init>()V

    invoke-virtual {v11, v2}, Landroid/media/AudioAttributes$Builder;->setUsage(I)Landroid/media/AudioAttributes$Builder;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/media/AudioAttributes$Builder;->setContentType(I)Landroid/media/AudioAttributes$Builder;

    move-result-object v2

    invoke-virtual {v2}, Landroid/media/AudioAttributes$Builder;->build()Landroid/media/AudioAttributes;

    move-result-object v2

    invoke-virtual {v10, v2}, Landroid/media/AudioTrack$Builder;->setAudioAttributes(Landroid/media/AudioAttributes;)Landroid/media/AudioTrack$Builder;

    move-result-object v2

    new-instance v10, Landroid/media/AudioFormat$Builder;

    invoke-direct {v10}, Landroid/media/AudioFormat$Builder;-><init>()V

    invoke-virtual {v10, v8}, Landroid/media/AudioFormat$Builder;->setEncoding(I)Landroid/media/AudioFormat$Builder;

    move-result-object v10

    invoke-virtual {v10, v7}, Landroid/media/AudioFormat$Builder;->setSampleRate(I)Landroid/media/AudioFormat$Builder;

    move-result-object v7

    invoke-virtual {v7, v3}, Landroid/media/AudioFormat$Builder;->setChannelMask(I)Landroid/media/AudioFormat$Builder;

    move-result-object v3

    invoke-virtual {v3}, Landroid/media/AudioFormat$Builder;->build()Landroid/media/AudioFormat;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/media/AudioTrack$Builder;->setAudioFormat(Landroid/media/AudioFormat;)Landroid/media/AudioTrack$Builder;

    move-result-object v2

    array-length v3, p2

    mul-int/2addr v3, v8

    invoke-static {v9, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/media/AudioTrack$Builder;->setBufferSizeInBytes(I)Landroid/media/AudioTrack$Builder;

    move-result-object v2

    invoke-virtual {v2, v5}, Landroid/media/AudioTrack$Builder;->setTransferMode(I)Landroid/media/AudioTrack$Builder;

    move-result-object v2

    invoke-virtual {v2}, Landroid/media/AudioTrack$Builder;->build()Landroid/media/AudioTrack;

    move-result-object v2

    const-string v3, "build(...)"

    invoke-static {v3, v2}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    sget-object v3, Lcom/ar/music/app/playback/LaunchSound;->INSTANCE:Lcom/ar/music/app/playback/LaunchSound;

    monitor-enter v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :try_start_5
    sget v7, Lcom/ar/music/app/playback/LaunchSound;->generation:I

    if-ne p1, v7, :cond_b

    sput-object v2, Lcom/ar/music/app/playback/LaunchSound;->activeTrack:Landroid/media/AudioTrack;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    goto :goto_7

    :catchall_4
    move-exception p1

    goto/16 :goto_14

    :cond_b
    move v5, v4

    :goto_7
    :try_start_6
    monitor-exit v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    if-nez v5, :cond_e

    :try_start_7
    invoke-virtual {v2}, Landroid/media/AudioTrack;->stop()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    goto :goto_8

    :catchall_5
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_8
    :try_start_8
    invoke-virtual {v2}, Landroid/media/AudioTrack;->flush()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    goto :goto_9

    :catchall_6
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_9
    :try_start_9
    invoke-virtual {v2}, Landroid/media/AudioTrack;->release()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    goto :goto_a

    :catchall_7
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_a
    sget-object p1, Lcom/ar/music/app/playback/LaunchSound;->INSTANCE:Lcom/ar/music/app/playback/LaunchSound;

    monitor-enter p1

    :try_start_a
    sget-object p2, Lcom/ar/music/app/playback/LaunchSound;->activeTrack:Landroid/media/AudioTrack;

    if-ne p2, v2, :cond_c

    sput-object v0, Lcom/ar/music/app/playback/LaunchSound;->activeTrack:Landroid/media/AudioTrack;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    goto :goto_b

    :catchall_8
    move-exception p0

    goto :goto_d

    :cond_c
    :goto_b
    monitor-exit p1

    if-eqz v6, :cond_d

    if-eqz v1, :cond_d

    if-eqz p0, :cond_d

    :try_start_b
    invoke-virtual {v1, p0}, Landroid/media/AudioManager;->abandonAudioFocusRequest(Landroid/media/AudioFocusRequest;)I
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_9

    goto :goto_c

    :catchall_9
    move-exception p0

    invoke-static {p0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_d
    :goto_c
    return-void

    :goto_d
    monitor-exit p1

    throw p0

    :cond_e
    :try_start_c
    array-length v3, p2

    invoke-virtual {v2, p2, v4, v3}, Landroid/media/AudioTrack;->write([SII)I

    sget p2, Lcom/ar/music/app/playback/LaunchSound;->generation:I

    if-ne p1, p2, :cond_f

    invoke-virtual {v2}, Landroid/media/AudioTrack;->play()V

    :cond_f
    :goto_e
    const/16 p2, 0x41a

    if-ge v4, p2, :cond_10

    sget p2, Lcom/ar/music/app/playback/LaunchSound;->generation:I

    if-ne p1, p2, :cond_10

    const-wide/16 v7, 0x19

    invoke-static {v7, v8}, Ljava/lang/Thread;->sleep(J)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    add-int/lit8 v4, v4, 0x19

    goto :goto_e

    :cond_10
    :try_start_d
    invoke-virtual {v2}, Landroid/media/AudioTrack;->stop()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_a

    goto :goto_f

    :catchall_a
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_f
    :try_start_e
    invoke-virtual {v2}, Landroid/media/AudioTrack;->flush()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_b

    goto :goto_10

    :catchall_b
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_10
    :try_start_f
    invoke-virtual {v2}, Landroid/media/AudioTrack;->release()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_c

    goto :goto_11

    :catchall_c
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_11
    sget-object p1, Lcom/ar/music/app/playback/LaunchSound;->INSTANCE:Lcom/ar/music/app/playback/LaunchSound;

    monitor-enter p1

    :try_start_10
    sget-object p2, Lcom/ar/music/app/playback/LaunchSound;->activeTrack:Landroid/media/AudioTrack;

    if-ne p2, v2, :cond_11

    sput-object v0, Lcom/ar/music/app/playback/LaunchSound;->activeTrack:Landroid/media/AudioTrack;
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_d

    goto :goto_12

    :catchall_d
    move-exception p0

    goto :goto_13

    :cond_11
    :goto_12
    monitor-exit p1

    if-eqz v6, :cond_18

    if-eqz v1, :cond_18

    if-eqz p0, :cond_18

    :try_start_11
    invoke-virtual {v1, p0}, Landroid/media/AudioManager;->abandonAudioFocusRequest(Landroid/media/AudioFocusRequest;)I
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_e

    goto :goto_20

    :catchall_e
    move-exception p0

    invoke-static {p0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    goto :goto_20

    :goto_13
    monitor-exit p1

    throw p0

    :goto_14
    :try_start_12
    monitor-exit v3

    throw p1
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_3

    :cond_12
    :goto_15
    if-eqz v6, :cond_13

    if-eqz v1, :cond_13

    if-eqz p0, :cond_13

    :try_start_13
    invoke-virtual {v1, p0}, Landroid/media/AudioManager;->abandonAudioFocusRequest(Landroid/media/AudioFocusRequest;)I
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_f

    goto :goto_16

    :catchall_f
    move-exception p0

    invoke-static {p0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_13
    :goto_16
    return-void

    :cond_14
    :goto_17
    if-eqz v6, :cond_15

    if-eqz v1, :cond_15

    if-eqz p0, :cond_15

    :try_start_14
    invoke-virtual {v1, p0}, Landroid/media/AudioManager;->abandonAudioFocusRequest(Landroid/media/AudioFocusRequest;)I
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_10

    goto :goto_18

    :catchall_10
    move-exception p0

    invoke-static {p0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_15
    :goto_18
    return-void

    :goto_19
    if-eqz v2, :cond_17

    :try_start_15
    invoke-virtual {v2}, Landroid/media/AudioTrack;->stop()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_11

    goto :goto_1a

    :catchall_11
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_1a
    :try_start_16
    invoke-virtual {v2}, Landroid/media/AudioTrack;->flush()V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_12

    goto :goto_1b

    :catchall_12
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_1b
    :try_start_17
    invoke-virtual {v2}, Landroid/media/AudioTrack;->release()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_13

    goto :goto_1c

    :catchall_13
    move-exception p1

    invoke-static {p1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_1c
    sget-object p1, Lcom/ar/music/app/playback/LaunchSound;->INSTANCE:Lcom/ar/music/app/playback/LaunchSound;

    monitor-enter p1

    :try_start_18
    sget-object p2, Lcom/ar/music/app/playback/LaunchSound;->activeTrack:Landroid/media/AudioTrack;

    if-ne p2, v2, :cond_16

    sput-object v0, Lcom/ar/music/app/playback/LaunchSound;->activeTrack:Landroid/media/AudioTrack;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_14

    goto :goto_1d

    :catchall_14
    move-exception p0

    goto :goto_1e

    :cond_16
    :goto_1d
    monitor-exit p1

    goto :goto_1f

    :goto_1e
    monitor-exit p1

    throw p0

    :cond_17
    :goto_1f
    if-eqz v4, :cond_18

    if-eqz v1, :cond_18

    if-eqz p0, :cond_18

    :try_start_19
    invoke-virtual {v1, p0}, Landroid/media/AudioManager;->abandonAudioFocusRequest(Landroid/media/AudioFocusRequest;)I
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_e

    :cond_18
    :goto_20
    return-void
.end method

.method private static final play$lambda$11$lambda$3$lambda$2(I)V
    .locals 0

    return-void
.end method

.method private final synthesize()[S
    .locals 31

    const/4 v0, 0x1

    const v1, 0xac44

    int-to-double v1, v1

    const-wide v3, 0x3feccccccccccccdL    # 0.9

    mul-double/2addr v3, v1

    double-to-int v3, v3

    new-array v4, v3, [S

    const/4 v5, 0x2

    new-array v6, v5, [D

    fill-array-data v6, :array_0

    const/16 v7, 0xf81

    new-array v8, v7, [D

    const/4 v9, 0x0

    move v10, v9

    :goto_0
    if-ge v10, v7, :cond_0

    sget-object v11, LI2/e;->d:LI2/d;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v11, LI2/e;->e:LI2/a;

    invoke-virtual {v11}, LI2/a;->c()Ljava/util/Random;

    move-result-object v11

    invoke-virtual {v11}, Ljava/util/Random;->nextDouble()D

    move-result-wide v11

    int-to-double v13, v5

    mul-double/2addr v11, v13

    int-to-double v13, v0

    sub-double/2addr v11, v13

    aput-wide v11, v8, v10

    add-int/2addr v10, v0

    goto :goto_0

    :cond_0
    move v10, v9

    :goto_1
    if-ge v10, v3, :cond_6

    int-to-double v11, v10

    div-double/2addr v11, v1

    move v15, v9

    const-wide/16 v16, 0x0

    :goto_2
    const-wide/high16 v18, 0x3ff0000000000000L    # 1.0

    if-ge v15, v5, :cond_3

    aget-wide v20, v6, v15

    const-wide v22, 0x3fb47ae147ae147bL    # 0.08

    div-double v24, v11, v22

    cmpl-double v26, v24, v18

    if-lez v26, :cond_1

    move-wide/from16 v24, v18

    :cond_1
    const-wide v26, 0x3fc3333333333333L    # 0.15

    mul-double v24, v24, v26

    add-double v24, v24, v18

    mul-double v24, v24, v20

    mul-double v18, v20, v11

    cmpg-double v28, v11, v22

    const-wide/high16 v29, 0x3fe0000000000000L    # 0.5

    if-gez v28, :cond_2

    sub-double v24, v24, v20

    mul-double v24, v24, v29

    mul-double v24, v24, v11

    goto :goto_3

    :cond_2
    mul-double v26, v26, v20

    mul-double v26, v26, v29

    mul-double v26, v26, v22

    sub-double v24, v24, v20

    sub-double v20, v11, v22

    mul-double v20, v20, v24

    add-double v24, v20, v26

    :goto_3
    add-double v18, v18, v24

    const-wide v20, 0x401921fb54442d18L    # 6.283185307179586

    mul-double v18, v18, v20

    neg-double v13, v11

    const-wide v22, 0x3fcc28f5c28f5c29L    # 0.22

    div-double v13, v13, v22

    invoke-static {v13, v14}, Ljava/lang/Math;->exp(D)D

    move-result-wide v13

    const-wide v22, 0x3fe199999999999aL    # 0.55

    mul-double v13, v13, v22

    const-wide v22, 0x3fd851eb851eb852L    # 0.38

    mul-double v13, v13, v22

    invoke-static/range {v18 .. v19}, Ljava/lang/Math;->sin(D)D

    move-result-wide v18

    mul-double v18, v18, v13

    add-double v16, v18, v16

    add-int/2addr v15, v0

    goto :goto_2

    :cond_3
    const-wide v13, 0x3fb70a3d70a3d70aL    # 0.09

    cmpg-double v13, v11, v13

    if-gez v13, :cond_5

    mul-double/2addr v11, v1

    double-to-int v11, v11

    const/16 v12, 0xf80

    invoke-static {v11, v9, v12}, LE1/b;->C(III)I

    move-result v11

    if-lez v11, :cond_4

    add-int/lit8 v12, v11, -0x1

    aget-wide v13, v8, v12

    goto :goto_4

    :cond_4
    const-wide/16 v13, 0x0

    :goto_4
    aget-wide v20, v8, v11

    sub-double v20, v20, v13

    int-to-double v11, v11

    int-to-double v13, v7

    div-double/2addr v11, v13

    sub-double v11, v18, v11

    int-to-double v13, v5

    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v11

    const-wide v13, 0x3fbeb851eb851eb8L    # 0.12

    mul-double/2addr v11, v13

    mul-double v11, v11, v20

    add-double v16, v11, v16

    :cond_5
    move-wide/from16 v18, v16

    const-wide/high16 v20, -0x4010000000000000L    # -1.0

    const-wide/high16 v22, 0x3ff0000000000000L    # 1.0

    invoke-static/range {v18 .. v23}, LE1/b;->A(DDD)D

    move-result-wide v11

    const/16 v13, 0x7fff

    int-to-double v13, v13

    mul-double/2addr v11, v13

    const-wide v13, 0x3fe999999999999aL    # 0.8

    mul-double/2addr v11, v13

    double-to-int v11, v11

    int-to-short v11, v11

    aput-short v11, v4, v10

    add-int/2addr v10, v0

    goto/16 :goto_1

    :cond_6
    return-object v4

    nop

    :array_0
    .array-data 8
        0x40805a0000000000L    # 523.25
        0x40887feb851eb852L    # 783.99
    .end array-data
.end method


# virtual methods
.method public final play(Landroid/content/Context;)V
    .locals 5

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    monitor-enter p0

    :try_start_0
    sget v0, Lcom/ar/music/app/playback/LaunchSound;->generation:I

    add-int/lit8 v0, v0, 0x1

    sput v0, Lcom/ar/music/app/playback/LaunchSound;->generation:I

    sget v0, Lcom/ar/music/app/playback/LaunchSound;->generation:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    sget-object v1, Lcom/ar/music/app/playback/LaunchSound;->pcm:[S

    if-nez v1, :cond_1

    invoke-direct {p0}, Lcom/ar/music/app/playback/LaunchSound;->synthesize()[S

    move-result-object v1

    sput-object v1, Lcom/ar/music/app/playback/LaunchSound;->pcm:[S

    :cond_1
    new-instance v2, Ljava/lang/Thread;

    new-instance v3, Landroidx/media3/common/util/b;

    const/4 v4, 0x3

    invoke-direct {v3, v0, v4, p1, v1}, Landroidx/media3/common/util/b;-><init>(IILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v2, v3}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v2}, Ljava/lang/Thread;->start()V

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final stop()V
    .locals 2

    monitor-enter p0

    :try_start_0
    sget v0, Lcom/ar/music/app/playback/LaunchSound;->generation:I

    add-int/lit8 v0, v0, 0x1

    sput v0, Lcom/ar/music/app/playback/LaunchSound;->generation:I

    sget-object v0, Lcom/ar/music/app/playback/LaunchSound;->activeTrack:Landroid/media/AudioTrack;

    const/4 v1, 0x0

    sput-object v1, Lcom/ar/music/app/playback/LaunchSound;->activeTrack:Landroid/media/AudioTrack;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    monitor-exit p0

    if-eqz v0, :cond_0

    :try_start_1
    invoke-virtual {v0}, Landroid/media/AudioTrack;->pause()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-static {v1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_0
    :try_start_2
    invoke-virtual {v0}, Landroid/media/AudioTrack;->flush()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v1

    invoke-static {v1}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :goto_1
    :try_start_3
    invoke-virtual {v0}, Landroid/media/AudioTrack;->release()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v0

    invoke-static {v0}, Lq2/a;->b(Ljava/lang/Throwable;)Lq2/k;

    :cond_0
    :goto_2
    return-void

    :catchall_3
    move-exception v0

    monitor-exit p0

    throw v0
.end method
