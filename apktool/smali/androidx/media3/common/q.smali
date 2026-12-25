.class public final synthetic Landroidx/media3/common/q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LY1/j;


# instance fields
.field public final synthetic d:Landroidx/media3/common/SimpleBasePlayer;

.field public final synthetic e:Z

.field public final synthetic f:Landroidx/media3/common/SimpleBasePlayer$State;

.field public final synthetic g:I

.field public final synthetic h:J


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/SimpleBasePlayer;ZLandroidx/media3/common/SimpleBasePlayer$State;IJ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/common/q;->d:Landroidx/media3/common/SimpleBasePlayer;

    iput-boolean p2, p0, Landroidx/media3/common/q;->e:Z

    iput-object p3, p0, Landroidx/media3/common/q;->f:Landroidx/media3/common/SimpleBasePlayer$State;

    iput p4, p0, Landroidx/media3/common/q;->g:I

    iput-wide p5, p0, Landroidx/media3/common/q;->h:J

    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 6

    iget-boolean v1, p0, Landroidx/media3/common/q;->e:Z

    iget-object v2, p0, Landroidx/media3/common/q;->f:Landroidx/media3/common/SimpleBasePlayer$State;

    iget-object v0, p0, Landroidx/media3/common/q;->d:Landroidx/media3/common/SimpleBasePlayer;

    iget v3, p0, Landroidx/media3/common/q;->g:I

    iget-wide v4, p0, Landroidx/media3/common/q;->h:J

    invoke-static/range {v0 .. v5}, Landroidx/media3/common/SimpleBasePlayer;->e(Landroidx/media3/common/SimpleBasePlayer;ZLandroidx/media3/common/SimpleBasePlayer$State;IJ)Landroidx/media3/common/SimpleBasePlayer$State;

    move-result-object v0

    return-object v0
.end method
