.class public final synthetic Landroidx/media3/session/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/MediaLibraryServiceLegacyStub;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Landroidx/media3/session/MediaSession$ControllerInfo;

.field public final synthetic h:Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;

.field public final synthetic i:Landroid/os/Bundle;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaLibraryServiceLegacyStub;Landroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;Landroid/os/Bundle;Ljava/lang/String;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, Landroidx/media3/session/l0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/l0;->e:Landroidx/media3/session/MediaLibraryServiceLegacyStub;

    iput-object p2, p0, Landroidx/media3/session/l0;->g:Landroidx/media3/session/MediaSession$ControllerInfo;

    iput-object p3, p0, Landroidx/media3/session/l0;->h:Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;

    iput-object p4, p0, Landroidx/media3/session/l0;->i:Landroid/os/Bundle;

    iput-object p5, p0, Landroidx/media3/session/l0;->f:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/media3/session/MediaLibraryServiceLegacyStub;Landroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Landroidx/media3/session/l0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/l0;->e:Landroidx/media3/session/MediaLibraryServiceLegacyStub;

    iput-object p2, p0, Landroidx/media3/session/l0;->g:Landroidx/media3/session/MediaSession$ControllerInfo;

    iput-object p3, p0, Landroidx/media3/session/l0;->h:Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;

    iput-object p4, p0, Landroidx/media3/session/l0;->f:Ljava/lang/String;

    iput-object p5, p0, Landroidx/media3/session/l0;->i:Landroid/os/Bundle;

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/media3/session/MediaLibraryServiceLegacyStub;Ljava/lang/String;Landroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;Landroid/os/Bundle;)V
    .locals 1

    .line 3
    const/4 v0, 0x1

    iput v0, p0, Landroidx/media3/session/l0;->d:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/l0;->e:Landroidx/media3/session/MediaLibraryServiceLegacyStub;

    iput-object p2, p0, Landroidx/media3/session/l0;->f:Ljava/lang/String;

    iput-object p3, p0, Landroidx/media3/session/l0;->g:Landroidx/media3/session/MediaSession$ControllerInfo;

    iput-object p4, p0, Landroidx/media3/session/l0;->h:Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;

    iput-object p5, p0, Landroidx/media3/session/l0;->i:Landroid/os/Bundle;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, Landroidx/media3/session/l0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/l0;->g:Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v1, p0, Landroidx/media3/session/l0;->h:Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;

    iget-object v2, p0, Landroidx/media3/session/l0;->e:Landroidx/media3/session/MediaLibraryServiceLegacyStub;

    iget-object v3, p0, Landroidx/media3/session/l0;->i:Landroid/os/Bundle;

    iget-object v4, p0, Landroidx/media3/session/l0;->f:Ljava/lang/String;

    invoke-static {v2, v0, v1, v3, v4}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->g(Landroidx/media3/session/MediaLibraryServiceLegacyStub;Landroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;Landroid/os/Bundle;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/l0;->g:Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v1, p0, Landroidx/media3/session/l0;->e:Landroidx/media3/session/MediaLibraryServiceLegacyStub;

    iget-object v2, p0, Landroidx/media3/session/l0;->f:Ljava/lang/String;

    iget-object v3, p0, Landroidx/media3/session/l0;->h:Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;

    iget-object v4, p0, Landroidx/media3/session/l0;->i:Landroid/os/Bundle;

    invoke-static {v1, v0, v3, v4, v2}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->m(Landroidx/media3/session/MediaLibraryServiceLegacyStub;Landroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;Landroid/os/Bundle;Ljava/lang/String;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/l0;->g:Landroidx/media3/session/MediaSession$ControllerInfo;

    iget-object v1, p0, Landroidx/media3/session/l0;->h:Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;

    iget-object v2, p0, Landroidx/media3/session/l0;->e:Landroidx/media3/session/MediaLibraryServiceLegacyStub;

    iget-object v3, p0, Landroidx/media3/session/l0;->f:Ljava/lang/String;

    iget-object v4, p0, Landroidx/media3/session/l0;->i:Landroid/os/Bundle;

    invoke-static {v2, v0, v1, v4, v3}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->e(Landroidx/media3/session/MediaLibraryServiceLegacyStub;Landroidx/media3/session/MediaSession$ControllerInfo;Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;Landroid/os/Bundle;Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
