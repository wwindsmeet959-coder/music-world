.class public final synthetic Landroidx/media3/exoplayer/drm/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Landroidx/media3/exoplayer/drm/OfflineLicenseHelper;

.field public final synthetic e:I

.field public final synthetic f:[B

.field public final synthetic g:Lcom/google/common/util/concurrent/G;

.field public final synthetic h:Landroidx/media3/common/Format;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/drm/OfflineLicenseHelper;I[BLcom/google/common/util/concurrent/G;Landroidx/media3/common/Format;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/drm/l;->d:Landroidx/media3/exoplayer/drm/OfflineLicenseHelper;

    iput p2, p0, Landroidx/media3/exoplayer/drm/l;->e:I

    iput-object p3, p0, Landroidx/media3/exoplayer/drm/l;->f:[B

    iput-object p4, p0, Landroidx/media3/exoplayer/drm/l;->g:Lcom/google/common/util/concurrent/G;

    iput-object p5, p0, Landroidx/media3/exoplayer/drm/l;->h:Landroidx/media3/common/Format;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Landroidx/media3/exoplayer/drm/l;->g:Lcom/google/common/util/concurrent/G;

    iget v1, p0, Landroidx/media3/exoplayer/drm/l;->e:I

    iget-object v2, p0, Landroidx/media3/exoplayer/drm/l;->f:[B

    iget-object v3, p0, Landroidx/media3/exoplayer/drm/l;->d:Landroidx/media3/exoplayer/drm/OfflineLicenseHelper;

    iget-object v4, p0, Landroidx/media3/exoplayer/drm/l;->h:Landroidx/media3/common/Format;

    invoke-static {v3, v1, v2, v0, v4}, Landroidx/media3/exoplayer/drm/OfflineLicenseHelper;->d(Landroidx/media3/exoplayer/drm/OfflineLicenseHelper;I[BLcom/google/common/util/concurrent/G;Landroidx/media3/common/Format;)V

    return-void
.end method
