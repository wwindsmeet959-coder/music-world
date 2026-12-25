.class public final synthetic Landroidx/media3/session/y0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/session/MediaSessionImpl$RemoteControllerTask;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroid/app/PendingIntent;


# direct methods
.method public synthetic constructor <init>(ILandroid/app/PendingIntent;)V
    .locals 0

    iput p1, p0, Landroidx/media3/session/y0;->d:I

    iput-object p2, p0, Landroidx/media3/session/y0;->e:Landroid/app/PendingIntent;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run(Landroidx/media3/session/MediaSession$ControllerCb;I)V
    .locals 1

    iget v0, p0, Landroidx/media3/session/y0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/y0;->e:Landroid/app/PendingIntent;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl;->x(Landroid/app/PendingIntent;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/y0;->e:Landroid/app/PendingIntent;

    invoke-static {v0, p1, p2}, Landroidx/media3/session/MediaSessionImpl;->D(Landroid/app/PendingIntent;Landroidx/media3/session/MediaSession$ControllerCb;I)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
