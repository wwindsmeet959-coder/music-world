.class public final synthetic Landroidx/media3/session/k0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lcom/google/common/util/concurrent/A;

.field public final synthetic f:Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/util/concurrent/A;Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;I)V
    .locals 0

    iput p3, p0, Landroidx/media3/session/k0;->d:I

    iput-object p1, p0, Landroidx/media3/session/k0;->e:Lcom/google/common/util/concurrent/A;

    iput-object p2, p0, Landroidx/media3/session/k0;->f:Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Landroidx/media3/session/k0;->d:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/k0;->e:Lcom/google/common/util/concurrent/A;

    iget-object v1, p0, Landroidx/media3/session/k0;->f:Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->p(Lcom/google/common/util/concurrent/A;Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/k0;->e:Lcom/google/common/util/concurrent/A;

    iget-object v1, p0, Landroidx/media3/session/k0;->f:Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->i(Lcom/google/common/util/concurrent/A;Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Landroidx/media3/session/k0;->e:Lcom/google/common/util/concurrent/A;

    iget-object v1, p0, Landroidx/media3/session/k0;->f:Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;

    invoke-static {v0, v1}, Landroidx/media3/session/MediaLibraryServiceLegacyStub;->d(Lcom/google/common/util/concurrent/A;Landroidx/media3/session/legacy/MediaBrowserServiceCompat$Result;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
