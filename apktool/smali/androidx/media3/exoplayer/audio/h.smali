.class public final synthetic Landroidx/media3/exoplayer/audio/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p5, p0, Landroidx/media3/exoplayer/audio/h;->d:I

    iput-object p1, p0, Landroidx/media3/exoplayer/audio/h;->e:Ljava/lang/Object;

    iput-object p2, p0, Landroidx/media3/exoplayer/audio/h;->f:Ljava/lang/Object;

    iput-object p3, p0, Landroidx/media3/exoplayer/audio/h;->g:Ljava/lang/Object;

    iput-object p4, p0, Landroidx/media3/exoplayer/audio/h;->h:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, Landroidx/media3/exoplayer/audio/h;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h;->e:Ljava/lang/Object;

    check-cast v0, LE2/s;

    iget-object v1, p0, Landroidx/media3/exoplayer/audio/h;->f:Ljava/lang/Object;

    check-cast v1, Lcom/ar/music/app/data/remote/StreamResolver;

    iget-object v2, p0, Landroidx/media3/exoplayer/audio/h;->g:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, Landroidx/media3/exoplayer/audio/h;->h:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-static {v0, v1, v2, v3}, Lcom/ar/music/app/data/remote/StreamResolver;->a(LE2/s;Lcom/ar/music/app/data/remote/StreamResolver;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/exoplayer/audio/h;->g:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    iget-object v1, p0, Landroidx/media3/exoplayer/audio/h;->e:Ljava/lang/Object;

    check-cast v1, Landroid/media/AudioTrack;

    iget-object v2, p0, Landroidx/media3/exoplayer/audio/h;->f:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/exoplayer/audio/AudioSink$Listener;

    iget-object v3, p0, Landroidx/media3/exoplayer/audio/h;->h:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/exoplayer/audio/AudioSink$AudioTrackConfig;

    invoke-static {v1, v2, v0, v3}, Landroidx/media3/exoplayer/audio/DefaultAudioSink;->c(Landroid/media/AudioTrack;Landroidx/media3/exoplayer/audio/AudioSink$Listener;Landroid/os/Handler;Landroidx/media3/exoplayer/audio/AudioSink$AudioTrackConfig;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
