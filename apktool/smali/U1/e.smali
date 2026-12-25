.class public final synthetic LU1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnDrawListener;


# instance fields
.field public final synthetic d:LU1/g;


# direct methods
.method public synthetic constructor <init>(LU1/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU1/e;->d:LU1/g;

    return-void
.end method


# virtual methods
.method public final onDraw()V
    .locals 7

    iget-object v0, p0, LU1/e;->d:LU1/g;

    iget-wide v1, v0, LU1/g;->i:J

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-lez v1, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v1

    iget-wide v5, v0, LU1/g;->m:J

    iput-wide v1, v0, LU1/g;->m:J

    cmp-long v3, v5, v3

    if-eqz v3, :cond_2

    sub-long v3, v1, v5

    const-wide/32 v5, 0xee6b280

    cmp-long v5, v3, v5

    if-lez v5, :cond_1

    goto :goto_0

    :cond_1
    long-to-float v3, v3

    const v4, 0x49742400    # 1000000.0f

    div-float/2addr v3, v4

    sget-object v4, LU1/b;->f:LU1/b;

    invoke-virtual {v0, v1, v2, v3, v4}, LU1/g;->a(JFLU1/b;)V

    goto :goto_1

    :cond_2
    :goto_0
    invoke-virtual {v0, v1, v2}, LU1/g;->b(J)V

    :goto_1
    return-void
.end method
