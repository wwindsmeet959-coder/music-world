.class public final synthetic Landroidx/media3/session/t0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/common/util/concurrent/r;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:J


# direct methods
.method public synthetic constructor <init>(IJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/media3/session/t0;->d:I

    iput-wide p2, p0, Landroidx/media3/session/t0;->e:J

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Lcom/google/common/util/concurrent/A;
    .locals 3

    check-cast p1, Ljava/util/List;

    iget v0, p0, Landroidx/media3/session/t0;->d:I

    iget-wide v1, p0, Landroidx/media3/session/t0;->e:J

    invoke-static {v0, v1, v2, p1}, Landroidx/media3/session/MediaSession$Callback;->a(IJLjava/util/List;)Lcom/google/common/util/concurrent/A;

    move-result-object p1

    return-object p1
.end method
