.class public final LC/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LS0/w;


# instance fields
.field public final a:LV/d;

.field public final b:LC/n;

.field public c:J


# direct methods
.method public constructor <init>(LV/d;LC/n;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LC/m;->a:LV/d;

    iput-object p2, p0, LC/m;->b:LC/n;

    const-wide/16 p1, 0x0

    iput-wide p1, p0, LC/m;->c:J

    return-void
.end method


# virtual methods
.method public final a(LP0/i;JLP0/k;J)J
    .locals 6

    iget-object p2, p0, LC/m;->b:LC/n;

    invoke-interface {p2}, LC/n;->a()J

    move-result-wide p2

    invoke-static {p2, p3}, La/a;->t0(J)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-wide p2, p0, LC/m;->c:J

    :goto_0
    iput-wide p2, p0, LC/m;->c:J

    iget-object v0, p0, LC/m;->a:LV/d;

    const-wide/16 v3, 0x0

    move-wide v1, p5

    move-object v5, p4

    invoke-interface/range {v0 .. v5}, LV/d;->a(JJLP0/k;)J

    move-result-wide p4

    iget p6, p1, LP0/i;->a:I

    iget p1, p1, LP0/i;->b:I

    invoke-static {p6, p1}, Landroid/support/v4/media/session/b;->d(II)J

    move-result-wide v0

    invoke-static {p2, p3}, Landroid/support/v4/media/session/b;->X(J)J

    move-result-wide p1

    invoke-static {v0, v1, p1, p2}, LP0/h;->c(JJ)J

    move-result-wide p1

    invoke-static {p1, p2, p4, p5}, LP0/h;->c(JJ)J

    move-result-wide p1

    return-wide p1
.end method
