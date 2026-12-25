.class public final synthetic Landroidx/media3/session/E0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaSessionLegacyStub$SessionTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/MediaSessionLegacyStub;

.field public final synthetic f:J


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaSessionLegacyStub;JI)V
    .locals 0

    iput p4, p0, Landroidx/media3/session/E0;->d:I

    iput-object p1, p0, Landroidx/media3/session/E0;->e:Landroidx/media3/session/MediaSessionLegacyStub;

    iput-wide p2, p0, Landroidx/media3/session/E0;->f:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run(Landroidx/media3/session/MediaSession$ControllerInfo;)V
    .locals 3

    iget v0, p0, Landroidx/media3/session/E0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/E0;->e:Landroidx/media3/session/MediaSessionLegacyStub;

    iget-wide v1, p0, Landroidx/media3/session/E0;->f:J

    invoke-static {v0, v1, v2, p1}, Landroidx/media3/session/MediaSessionLegacyStub;->y(Landroidx/media3/session/MediaSessionLegacyStub;JLandroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/E0;->e:Landroidx/media3/session/MediaSessionLegacyStub;

    iget-wide v1, p0, Landroidx/media3/session/E0;->f:J

    invoke-static {v0, v1, v2, p1}, Landroidx/media3/session/MediaSessionLegacyStub;->f(Landroidx/media3/session/MediaSessionLegacyStub;JLandroidx/media3/session/MediaSession$ControllerInfo;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
