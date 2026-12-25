.class public final Lp/C;
.super LV/p;
.source "SourceFile"

# interfaces
.implements Lu0/o;


# instance fields
.field public final q:Ls/i;

.field public r:Z

.field public s:Z

.field public t:Z


# direct methods
.method public constructor <init>(Ls/i;)V
    .locals 0

    invoke-direct {p0}, LV/p;-><init>()V

    iput-object p1, p0, Lp/C;->q:Ls/i;

    return-void
.end method


# virtual methods
.method public final A0()V
    .locals 4

    invoke-virtual {p0}, LV/p;->w0()LQ2/w;

    move-result-object v0

    new-instance v1, Lp/B;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lp/B;-><init>(Lp/C;Lu2/d;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, LQ2/y;->q(LQ2/w;Lu2/a;LQ2/x;LD2/e;I)LQ2/B;

    return-void
.end method

.method public final d(Lu0/F;)V
    .locals 12

    invoke-virtual {p1}, Lu0/F;->c()V

    iget-boolean v0, p0, Lp/C;->r:Z

    iget-object v1, p1, Lu0/F;->d:Le0/b;

    if-eqz v0, :cond_0

    sget-wide v2, Lc0/u;->b:J

    const v0, 0x3e99999a    # 0.3f

    invoke-static {v0, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v5

    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v9

    const/16 v11, 0x7a

    const-wide/16 v7, 0x0

    move-object v4, p1

    invoke-static/range {v4 .. v11}, Le0/d;->N(Le0/d;JJJI)V

    goto :goto_0

    :cond_0
    iget-boolean v0, p0, Lp/C;->s:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lp/C;->t:Z

    if-eqz v0, :cond_2

    :cond_1
    sget-wide v2, Lc0/u;->b:J

    const v0, 0x3dcccccd    # 0.1f

    invoke-static {v0, v2, v3}, Lc0/u;->c(FJ)J

    move-result-wide v5

    invoke-interface {v1}, Le0/d;->b()J

    move-result-wide v9

    const/16 v11, 0x7a

    const-wide/16 v7, 0x0

    move-object v4, p1

    invoke-static/range {v4 .. v11}, Le0/d;->N(Le0/d;JJJI)V

    :cond_2
    :goto_0
    return-void
.end method
