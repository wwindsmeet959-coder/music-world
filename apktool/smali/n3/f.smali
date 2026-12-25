.class public final Ln3/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu3/H;


# instance fields
.field public final d:Lu3/r;

.field public e:Z

.field public final synthetic f:Ll3/m;


# direct methods
.method public constructor <init>(Ll3/m;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln3/f;->f:Ll3/m;

    new-instance v0, Lu3/r;

    iget-object p1, p1, Ll3/m;->e:Ljava/lang/Object;

    check-cast p1, Lu3/C;

    iget-object p1, p1, Lu3/C;->d:Lu3/H;

    invoke-interface {p1}, Lu3/H;->a()Lu3/L;

    move-result-object p1

    invoke-direct {v0, p1}, Lu3/r;-><init>(Lu3/L;)V

    iput-object v0, p0, Ln3/f;->d:Lu3/r;

    return-void
.end method


# virtual methods
.method public final O(Lu3/h;J)V
    .locals 7

    const-string v0, "source"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, Ln3/f;->e:Z

    if-nez v0, :cond_0

    iget-wide v1, p1, Lu3/h;->e:J

    const-wide/16 v3, 0x0

    move-wide v5, p2

    invoke-static/range {v1 .. v6}, Li3/b;->c(JJJ)V

    iget-object v0, p0, Ln3/f;->f:Ll3/m;

    iget-object v0, v0, Ll3/m;->e:Ljava/lang/Object;

    check-cast v0, Lu3/C;

    invoke-virtual {v0, p1, p2, p3}, Lu3/C;->O(Lu3/h;J)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "closed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final a()Lu3/L;
    .locals 1

    iget-object v0, p0, Ln3/f;->d:Lu3/r;

    return-object v0
.end method

.method public final close()V
    .locals 4

    iget-boolean v0, p0, Ln3/f;->e:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Ln3/f;->e:Z

    iget-object v0, p0, Ln3/f;->f:Ll3/m;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p0, Ln3/f;->d:Lu3/r;

    iget-object v2, v1, Lu3/r;->e:Lu3/L;

    sget-object v3, Lu3/L;->d:Lu3/K;

    iput-object v3, v1, Lu3/r;->e:Lu3/L;

    invoke-virtual {v2}, Lu3/L;->a()Lu3/L;

    invoke-virtual {v2}, Lu3/L;->b()Lu3/L;

    const/4 v1, 0x3

    iput v1, v0, Ll3/m;->a:I

    return-void
.end method

.method public final flush()V
    .locals 1

    iget-boolean v0, p0, Ln3/f;->e:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Ln3/f;->f:Ll3/m;

    iget-object v0, v0, Ll3/m;->e:Ljava/lang/Object;

    check-cast v0, Lu3/C;

    invoke-virtual {v0}, Lu3/C;->flush()V

    return-void
.end method
