.class public final synthetic Landroidx/media3/session/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/Consumer;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Landroidx/media3/session/MediaBrowserImplBase;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:I

.field public final synthetic h:Landroidx/media3/session/MediaLibraryService$LibraryParams;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaBrowserImplBase;Ljava/lang/String;IILandroidx/media3/session/MediaLibraryService$LibraryParams;)V
    .locals 0

    iput p4, p0, Landroidx/media3/session/g;->d:I

    iput-object p1, p0, Landroidx/media3/session/g;->e:Landroidx/media3/session/MediaBrowserImplBase;

    iput-object p2, p0, Landroidx/media3/session/g;->f:Ljava/lang/String;

    iput p3, p0, Landroidx/media3/session/g;->g:I

    iput-object p5, p0, Landroidx/media3/session/g;->h:Landroidx/media3/session/MediaLibraryService$LibraryParams;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 4

    iget v0, p0, Landroidx/media3/session/g;->d:I

    check-cast p1, Landroidx/media3/session/MediaBrowser$Listener;

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Landroidx/media3/session/g;->f:Ljava/lang/String;

    iget v1, p0, Landroidx/media3/session/g;->g:I

    iget-object v2, p0, Landroidx/media3/session/g;->e:Landroidx/media3/session/MediaBrowserImplBase;

    iget-object v3, p0, Landroidx/media3/session/g;->h:Landroidx/media3/session/MediaLibraryService$LibraryParams;

    invoke-static {v2, v0, v1, v3, p1}, Landroidx/media3/session/MediaBrowserImplBase;->p1(Landroidx/media3/session/MediaBrowserImplBase;Ljava/lang/String;ILandroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/session/MediaBrowser$Listener;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Landroidx/media3/session/g;->f:Ljava/lang/String;

    iget v1, p0, Landroidx/media3/session/g;->g:I

    iget-object v2, p0, Landroidx/media3/session/g;->e:Landroidx/media3/session/MediaBrowserImplBase;

    iget-object v3, p0, Landroidx/media3/session/g;->h:Landroidx/media3/session/MediaLibraryService$LibraryParams;

    invoke-static {v2, v0, v1, v3, p1}, Landroidx/media3/session/MediaBrowserImplBase;->o1(Landroidx/media3/session/MediaBrowserImplBase;Ljava/lang/String;ILandroidx/media3/session/MediaLibraryService$LibraryParams;Landroidx/media3/session/MediaBrowser$Listener;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
