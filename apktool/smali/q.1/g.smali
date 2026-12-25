.class public final Lq/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LS0/w;


# instance fields
.field public final a:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lq/g;->a:J

    return-void
.end method


# virtual methods
.method public final a(LP0/i;JLP0/k;J)J
    .locals 7

    iget v0, p1, LP0/i;->a:I

    iget-wide v1, p0, Lq/g;->a:J

    const/16 v3, 0x20

    shr-long v4, v1, v3

    long-to-int v4, v4

    add-int/2addr v0, v4

    shr-long v4, p5, v3

    long-to-int v4, v4

    shr-long v5, p2, v3

    long-to-int v3, v5

    sget-object v5, LP0/k;->d:LP0/k;

    const/4 v6, 0x1

    if-ne p4, v5, :cond_0

    move p4, v6

    goto :goto_0

    :cond_0
    const/4 p4, 0x0

    :goto_0
    invoke-static {p4, v0, v4, v3}, Lr2/x;->d(ZIII)I

    move-result p4

    const-wide v3, 0xffffffffL

    and-long v0, v1, v3

    long-to-int v0, v0

    iget p1, p1, LP0/i;->b:I

    add-int/2addr p1, v0

    and-long/2addr p5, v3

    long-to-int p5, p5

    and-long/2addr p2, v3

    long-to-int p2, p2

    invoke-static {v6, p1, p5, p2}, Lr2/x;->d(ZIII)I

    move-result p1

    invoke-static {p4, p1}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide p1

    return-wide p1
.end method
