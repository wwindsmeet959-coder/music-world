.class public final Lcom/ar/music/app/playback/AudioEffectsManager$refreshVisualizer$2$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/audiofx/Visualizer$OnDataCaptureListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/playback/AudioEffectsManager;->refreshVisualizer()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic $this_runCatching:Lcom/ar/music/app/playback/AudioEffectsManager;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/playback/AudioEffectsManager;)V
    .locals 0

    iput-object p1, p0, Lcom/ar/music/app/playback/AudioEffectsManager$refreshVisualizer$2$1;->$this_runCatching:Lcom/ar/music/app/playback/AudioEffectsManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onFftDataCapture(Landroid/media/audiofx/Visualizer;[BI)V
    .locals 0

    return-void
.end method

.method public onWaveFormDataCapture(Landroid/media/audiofx/Visualizer;[BI)V
    .locals 5

    if-nez p2, :cond_0

    return-void

    :cond_0
    const/16 p1, 0x40

    new-array p3, p1, [F

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    if-ge v1, p1, :cond_1

    array-length v2, p2

    mul-int/2addr v2, v1

    div-int/2addr v2, p1

    array-length v3, p2

    add-int/lit8 v3, v3, -0x1

    invoke-static {v2, v0, v3}, LE1/b;->C(III)I

    move-result v2

    aget-byte v2, p2, v2

    and-int/lit16 v2, v2, 0xff

    add-int/lit8 v2, v2, -0x80

    int-to-float v2, v2

    const/high16 v3, 0x43000000    # 128.0f

    div-float/2addr v2, v3

    const/high16 v3, -0x40800000    # -1.0f

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v2, v3, v4}, LE1/b;->B(FFF)F

    move-result v2

    aput v2, p3, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iget-object p1, p0, Lcom/ar/music/app/playback/AudioEffectsManager$refreshVisualizer$2$1;->$this_runCatching:Lcom/ar/music/app/playback/AudioEffectsManager;

    invoke-static {p1}, Lcom/ar/music/app/playback/AudioEffectsManager;->access$get_waveform$p(Lcom/ar/music/app/playback/AudioEffectsManager;)LT2/y;

    move-result-object p1

    check-cast p1, LT2/Q;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 p2, 0x0

    invoke-virtual {p1, p2, p3}, LT2/Q;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method
