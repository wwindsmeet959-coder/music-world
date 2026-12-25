.class public final synthetic Landroidx/media3/session/H0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Landroidx/media3/session/MediaSessionLegacyStub;

.field public final synthetic e:I

.field public final synthetic f:Landroidx/media3/session/legacy/MediaSessionManager$RemoteUserInfo;

.field public final synthetic g:Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;

.field public final synthetic h:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaSessionLegacyStub;ILandroidx/media3/session/legacy/MediaSessionManager$RemoteUserInfo;Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/H0;->d:Landroidx/media3/session/MediaSessionLegacyStub;

    iput p2, p0, Landroidx/media3/session/H0;->e:I

    iput-object p3, p0, Landroidx/media3/session/H0;->f:Landroidx/media3/session/legacy/MediaSessionManager$RemoteUserInfo;

    iput-object p4, p0, Landroidx/media3/session/H0;->g:Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;

    iput-boolean p5, p0, Landroidx/media3/session/H0;->h:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, Landroidx/media3/session/H0;->e:I

    iget-object v1, p0, Landroidx/media3/session/H0;->f:Landroidx/media3/session/legacy/MediaSessionManager$RemoteUserInfo;

    iget-object v2, p0, Landroidx/media3/session/H0;->d:Landroidx/media3/session/MediaSessionLegacyStub;

    iget-object v3, p0, Landroidx/media3/session/H0;->g:Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;

    iget-boolean v4, p0, Landroidx/media3/session/H0;->h:Z

    invoke-static {v2, v0, v1, v3, v4}, Landroidx/media3/session/MediaSessionLegacyStub;->B(Landroidx/media3/session/MediaSessionLegacyStub;ILandroidx/media3/session/legacy/MediaSessionManager$RemoteUserInfo;Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;Z)V

    return-void
.end method
