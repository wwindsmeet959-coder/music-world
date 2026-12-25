.class public final synthetic Landroidx/media3/session/M;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Landroidx/media3/session/MediaControllerImplBase;

.field public final synthetic e:Lcom/google/common/util/concurrent/A;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/session/MediaControllerImplBase;Lcom/google/common/util/concurrent/A;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/session/M;->d:Landroidx/media3/session/MediaControllerImplBase;

    iput-object p2, p0, Landroidx/media3/session/M;->e:Lcom/google/common/util/concurrent/A;

    iput p3, p0, Landroidx/media3/session/M;->f:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, Landroidx/media3/session/M;->f:I

    iget-object v1, p0, Landroidx/media3/session/M;->d:Landroidx/media3/session/MediaControllerImplBase;

    iget-object v2, p0, Landroidx/media3/session/M;->e:Lcom/google/common/util/concurrent/A;

    invoke-static {v1, v2, v0}, Landroidx/media3/session/MediaControllerImplBase;->V0(Landroidx/media3/session/MediaControllerImplBase;Lcom/google/common/util/concurrent/A;I)V

    return-void
.end method
