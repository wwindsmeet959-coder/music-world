.class public final synthetic Landroidx/media3/session/S0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Landroidx/media3/session/MediaSessionStub;

.field public final synthetic e:Landroidx/media3/session/MediaSession$ControllerInfo;

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:Landroidx/media3/session/MediaSessionImpl;

.field public final synthetic i:Landroidx/media3/session/MediaSessionStub$SessionTask;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaSessionStub;Landroidx/media3/session/MediaSession$ControllerInfo;IILandroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSessionStub$SessionTask;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/S0;->d:Landroidx/media3/session/MediaSessionStub;

    iput-object p2, p0, Landroidx/media3/session/S0;->e:Landroidx/media3/session/MediaSession$ControllerInfo;

    iput p3, p0, Landroidx/media3/session/S0;->f:I

    iput p4, p0, Landroidx/media3/session/S0;->g:I

    iput-object p5, p0, Landroidx/media3/session/S0;->h:Landroidx/media3/session/MediaSessionImpl;

    iput-object p6, p0, Landroidx/media3/session/S0;->i:Landroidx/media3/session/MediaSessionStub$SessionTask;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v4, p0, Landroidx/media3/session/S0;->h:Landroidx/media3/session/MediaSessionImpl;

    iget v2, p0, Landroidx/media3/session/S0;->f:I

    iget v3, p0, Landroidx/media3/session/S0;->g:I

    iget-object v0, p0, Landroidx/media3/session/S0;->d:Landroidx/media3/session/MediaSessionStub;

    iget-object v1, p0, Landroidx/media3/session/S0;->e:Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v5, p0, Landroidx/media3/session/S0;->i:Landroidx/media3/session/MediaSessionStub$SessionTask;

    invoke-static/range {v0 .. v5}, Landroidx/media3/session/MediaSessionStub;->T(Landroidx/media3/session/MediaSessionStub;Landroidx/media3/session/MediaSession$ControllerInfo;IILandroidx/media3/session/MediaSessionImpl;Landroidx/media3/session/MediaSessionStub$SessionTask;)V

    return-void
.end method
