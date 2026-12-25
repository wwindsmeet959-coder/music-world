.class public final synthetic Landroidx/media3/session/Q0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/Consumer;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(III)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/media3/session/Q0;->d:I

    iput p2, p0, Landroidx/media3/session/Q0;->e:I

    iput p3, p0, Landroidx/media3/session/Q0;->f:I

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    check-cast p1, Landroidx/media3/session/PlayerWrapper;

    iget v0, p0, Landroidx/media3/session/Q0;->d:I

    iget v1, p0, Landroidx/media3/session/Q0;->e:I

    iget v2, p0, Landroidx/media3/session/Q0;->f:I

    invoke-static {v0, v1, v2, p1}, Landroidx/media3/session/MediaSessionStub;->O(IIILandroidx/media3/session/PlayerWrapper;)V

    return-void
.end method
