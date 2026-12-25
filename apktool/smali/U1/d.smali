.class public final synthetic LU1/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/Window$OnFrameMetricsAvailableListener;


# instance fields
.field public final synthetic a:LU1/g;


# direct methods
.method public synthetic constructor <init>(LU1/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU1/d;->a:LU1/g;

    return-void
.end method


# virtual methods
.method public final onFrameMetricsAvailable(Landroid/view/Window;Landroid/view/FrameMetrics;I)V
    .locals 10

    const/16 p1, 0x8

    invoke-virtual {p2, p1}, Landroid/view/FrameMetrics;->getMetric(I)J

    move-result-wide p1

    const-wide/16 v0, 0x0

    cmp-long p3, p1, v0

    if-gtz p3, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v2

    iget-object p3, p0, LU1/d;->a:LU1/g;

    iget-wide v4, p3, LU1/g;->l:J

    iput-wide v2, p3, LU1/g;->l:J

    iget-wide v6, p3, LU1/g;->i:J

    const-wide/16 v8, 0x1

    add-long/2addr v6, v8

    iput-wide v6, p3, LU1/g;->i:J

    cmp-long v0, v4, v0

    if-eqz v0, :cond_2

    sub-long v0, v2, v4

    const-wide/32 v4, 0xee6b280

    cmp-long v0, v0, v4

    if-lez v0, :cond_1

    goto :goto_0

    :cond_1
    long-to-float p1, p1

    const p2, 0x49742400    # 1000000.0f

    div-float/2addr p1, p2

    sget-object p2, LU1/b;->e:LU1/b;

    invoke-virtual {p3, v2, v3, p1, p2}, LU1/g;->a(JFLU1/b;)V

    goto :goto_1

    :cond_2
    :goto_0
    invoke-virtual {p3, v2, v3}, LU1/g;->b(J)V

    :goto_1
    return-void
.end method
