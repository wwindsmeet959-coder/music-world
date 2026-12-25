.class public final synthetic Landroidx/media3/exoplayer/analytics/v;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/common/util/ListenerSet$Event;


# instance fields
.field public final synthetic d:Landroidx/media3/exoplayer/analytics/AnalyticsListener$EventTime;

.field public final synthetic e:I

.field public final synthetic f:Landroidx/media3/common/Player$PositionInfo;

.field public final synthetic g:Landroidx/media3/common/Player$PositionInfo;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/exoplayer/analytics/AnalyticsListener$EventTime;Landroidx/media3/common/Player$PositionInfo;Landroidx/media3/common/Player$PositionInfo;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/media3/exoplayer/analytics/v;->d:Landroidx/media3/exoplayer/analytics/AnalyticsListener$EventTime;

    iput p4, p0, Landroidx/media3/exoplayer/analytics/v;->e:I

    iput-object p2, p0, Landroidx/media3/exoplayer/analytics/v;->f:Landroidx/media3/common/Player$PositionInfo;

    iput-object p3, p0, Landroidx/media3/exoplayer/analytics/v;->g:Landroidx/media3/common/Player$PositionInfo;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)V
    .locals 4

    check-cast p1, Landroidx/media3/exoplayer/analytics/AnalyticsListener;

    iget v0, p0, Landroidx/media3/exoplayer/analytics/v;->e:I

    iget-object v1, p0, Landroidx/media3/exoplayer/analytics/v;->f:Landroidx/media3/common/Player$PositionInfo;

    iget-object v2, p0, Landroidx/media3/exoplayer/analytics/v;->d:Landroidx/media3/exoplayer/analytics/AnalyticsListener$EventTime;

    iget-object v3, p0, Landroidx/media3/exoplayer/analytics/v;->g:Landroidx/media3/common/Player$PositionInfo;

    invoke-static {v2, v0, v1, v3, p1}, Landroidx/media3/exoplayer/analytics/DefaultAnalyticsCollector;->O(Landroidx/media3/exoplayer/analytics/AnalyticsListener$EventTime;ILandroidx/media3/common/Player$PositionInfo;Landroidx/media3/common/Player$PositionInfo;Landroidx/media3/exoplayer/analytics/AnalyticsListener;)V

    return-void
.end method
